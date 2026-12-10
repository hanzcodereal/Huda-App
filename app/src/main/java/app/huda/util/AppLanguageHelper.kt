package app.huda.util

import app.huda.domain.model.AppLanguage
import app.huda.domain.model.AsrMadhhab
import app.huda.domain.model.PrayerCalculationMethod
import app.huda.domain.model.PrayerName
import app.huda.domain.model.QuranReadingMode

fun AppLanguage.isEnglish(): Boolean = this != AppLanguage.INDONESIAN

fun AppLanguage.displayName(): String {
    return when (this) {
        AppLanguage.INDONESIAN -> "Indonesia"
        AppLanguage.ENGLISH -> "English"
        AppLanguage.ARABIC -> "Arabic"
        AppLanguage.SPANISH -> "Spanish"
        AppLanguage.GERMAN -> "German"
        AppLanguage.PORTUGUESE -> "Portuguese"
        AppLanguage.CHINESE -> "Chinese"
        AppLanguage.JAPANESE -> "Japanese"
        AppLanguage.KOREAN -> "Korean"
        AppLanguage.ITALIAN -> "Italian"
        AppLanguage.POLISH -> "Polish"
        AppLanguage.UKRAINIAN -> "Ukrainian"
        AppLanguage.SWAHILI -> "Swahili"
        AppLanguage.TAGALOG -> "Tagalog"
        AppLanguage.TURKISH -> "Turkish"
        AppLanguage.URDU -> "Urdu"
        AppLanguage.FRENCH -> "French"
        AppLanguage.MALAY -> "Malay"
        AppLanguage.HINDI -> "Hindi"
    }
}

fun AppLanguage.displayNameRes(): Int {
    return when (this) {
        AppLanguage.INDONESIAN -> app.huda.R.string.language_indonesian
        AppLanguage.ENGLISH -> app.huda.R.string.language_english
        AppLanguage.ARABIC -> app.huda.R.string.language_arabic
        AppLanguage.SPANISH -> app.huda.R.string.language_spanish
        AppLanguage.GERMAN -> app.huda.R.string.language_german
        AppLanguage.PORTUGUESE -> app.huda.R.string.language_portuguese
        AppLanguage.CHINESE -> app.huda.R.string.language_chinese
        AppLanguage.JAPANESE -> app.huda.R.string.language_japanese
        AppLanguage.KOREAN -> app.huda.R.string.language_korean
        AppLanguage.ITALIAN -> app.huda.R.string.language_italian
        AppLanguage.POLISH -> app.huda.R.string.language_polish
        AppLanguage.UKRAINIAN -> app.huda.R.string.language_ukrainian
        AppLanguage.SWAHILI -> app.huda.R.string.language_swahili
        AppLanguage.TAGALOG -> app.huda.R.string.language_tagalog
        AppLanguage.TURKISH -> app.huda.R.string.language_turkish
        AppLanguage.URDU -> app.huda.R.string.language_urdu
        AppLanguage.FRENCH -> app.huda.R.string.language_french
        AppLanguage.MALAY -> app.huda.R.string.language_malay
        AppLanguage.HINDI -> app.huda.R.string.language_hindi
    }
}

fun PrayerName.displayNameRes(): Int {
    return when (this) {
        PrayerName.FAJR -> app.huda.R.string.fajr
        PrayerName.DHUHR -> app.huda.R.string.dhuhr
        PrayerName.ASR -> app.huda.R.string.asr_2
        PrayerName.MAGHRIB -> app.huda.R.string.maghrib
        PrayerName.ISHA -> app.huda.R.string.isha
    }
}

fun localizedPrayerNameRes(label: String): Int? {
    return when (label.trim().lowercase()) {
        "subuh", "fajr" -> PrayerName.FAJR.displayNameRes()
        "dzuhur", "dhuhr" -> PrayerName.DHUHR.displayNameRes()
        "ashar", "asr" -> PrayerName.ASR.displayNameRes()
        "maghrib" -> PrayerName.MAGHRIB.displayNameRes()
        "isya", "isha" -> PrayerName.ISHA.displayNameRes()
        else -> null
    }
}

fun QuranReadingMode.displayLabelRes(): Int {
    return when (this) {
        QuranReadingMode.ARABIC_ONLY -> app.huda.R.string.arabic_only
        QuranReadingMode.ARABIC_INDONESIAN -> app.huda.R.string.arabic_indonesian
        QuranReadingMode.ARABIC_ENGLISH -> app.huda.R.string.arabic_english
        QuranReadingMode.ALL -> app.huda.R.string.all
    }
}

fun PrayerCalculationMethod.localizedDescriptionRes(): Int {
    return when (this) {
        PrayerCalculationMethod.KEMENAG -> app.huda.R.string.indonesian_profile_with_an_earlier_fajr
        PrayerCalculationMethod.MUSLIM_WORLD_LEAGUE -> app.huda.R.string.a_global_method_commonly_used_by_modern
        PrayerCalculationMethod.UMM_AL_QURA -> app.huda.R.string.fajr_uses_an_angle_while_isha_is_calcula
        PrayerCalculationMethod.ISNA -> app.huda.R.string.a_lighter_method_using_15_degree_angles
    }
}

fun AsrMadhhab.localizedDescriptionRes(): Int {
    return when (this) {
        AsrMadhhab.SHAFII -> app.huda.R.string.shadow_length_equals_1x_the_object_s_hei
        AsrMadhhab.HANAFI -> app.huda.R.string.shadow_length_equals_2x_the_object_s_hei
    }
}
