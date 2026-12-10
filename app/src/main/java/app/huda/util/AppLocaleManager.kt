package app.huda.util

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import app.huda.domain.model.AppLanguage

object AppLocaleManager {
    fun apply(language: AppLanguage) {
        runCatching {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(language.languageTag)
            )
        }.onFailure { error ->
            Log.e("AppLocaleManager", "Failed to apply locale ${language.languageTag}", error)
        }
    }
}
