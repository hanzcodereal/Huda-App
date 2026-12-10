package app.huda.util

import android.content.Context
import android.util.Log
import androidx.work.WorkManager
import app.huda.data.local.PreferencesDataStore
import app.huda.data.repository.PrayerTimeRepository
import app.huda.data.repository.QuranRepository
import app.huda.service.AdzanManager
import app.huda.service.AdzanScheduler
import app.huda.service.AppUpdateWorker
import app.huda.service.LocationWorker
import app.huda.service.PrayerScheduleWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppStartupInitializer @Inject constructor(
    @ApplicationContext private val context: Context,
    private val quranRepository: QuranRepository,
    private val prayerTimeRepository: PrayerTimeRepository,
    private val preferencesDataStore: PreferencesDataStore,
    private val adzanScheduler: AdzanScheduler
) {

    suspend fun initialize() {
        scheduleAutomaticUpdateChecks()
        LocationWorker.enqueuePeriodic(context)

        runCatching {
            quranRepository.seedIfNeeded(context)
            runCatching {
                AdzanManager(context).checkAndUpdateLocation()
            }.onFailure { error ->
                Log.e("AppStartupInitializer", "Gagal auto update lokasi adzan", error)
            }

            val refreshedSettings = preferencesDataStore.settingsFlow.first()
            val prayerTimes = prayerTimeRepository.getNextDaysPrayerTimes(30)
                .ifEmpty { prayerTimeRepository.refreshPrayerTimes(refreshedSettings) }
            adzanScheduler.reschedule(prayerTimes, refreshedSettings)
            
            PrayerScheduleWorker.enqueueImmediate(context)
            PrayerScheduleWorker.ensurePeriodic(context)
        }.onFailure { error ->
            Log.e("AppStartupInitializer", "Startup initialization failed", error)
        }
    }

    private suspend fun scheduleAutomaticUpdateChecks() {
        runCatching {
            val enabled = preferencesDataStore.settingsFlow.first().autoUpdateCheckEnabled
            if (enabled) {
                AppUpdateWorker.ensurePeriodic(context)
            } else {
                val workManager = WorkManager.getInstance(context)
                workManager.cancelUniqueWork(Constants.APP_UPDATE_WORK_NAME)
                workManager.cancelUniqueWork("${Constants.APP_UPDATE_WORK_NAME}_immediate")
            }
        }.onFailure { error ->
            Log.e("AppStartupInitializer", "Gagal mengatur cek update otomatis", error)
        }
    }
}
