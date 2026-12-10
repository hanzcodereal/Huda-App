package app.huda.di

import android.content.Context
import app.huda.data.local.HudaDatabase
import app.huda.data.local.SurahDao
import app.huda.data.local.AyatDao
import app.huda.data.local.BookmarkDao
import app.huda.data.local.LastReadDao
import app.huda.data.local.PrayerTimeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HudaDatabase {
        return HudaDatabase.getDatabase(context)
    }

    @Provides
    fun provideSurahDao(database: HudaDatabase): SurahDao = database.surahDao()

    @Provides
    fun provideAyatDao(database: HudaDatabase): AyatDao = database.ayatDao()

    @Provides
    fun provideBookmarkDao(database: HudaDatabase): BookmarkDao = database.bookmarkDao()

    @Provides
    fun provideLastReadDao(database: HudaDatabase): LastReadDao = database.lastReadDao()

    @Provides
    fun providePrayerTimeDao(database: HudaDatabase): PrayerTimeDao = database.prayerTimeDao()
}
