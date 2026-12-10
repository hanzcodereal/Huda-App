package app.huda

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import androidx.media3.common.util.UnstableApi
import app.huda.data.local.PreferencesDataStore
import app.huda.util.AppLocaleManager
import app.huda.util.AppTranslations
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltAndroidApp
@UnstableApi
class HudaApplication : Application() {
    private val appScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate() {
        super.onCreate()
        AppTranslations.init(this)
        appScope.launch {
            runCatching {
                val language = PreferencesDataStore(this@HudaApplication).settingsFlow.first().appLanguage
                AppLocaleManager.apply(language)
            }
        }
    }
}

