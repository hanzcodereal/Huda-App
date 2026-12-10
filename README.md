<p align="center">
  <img src="docs/huda-logo.svg" alt="Huda App Logo" width="130" />
</p>

<h1 align="center">Huda App</h1>

<p align="center">
  Aplikasi Android untuk jadwal sholat, adzan tepat waktu, Al-Qur'an 30 juz, dan arah kiblat. Dibuat dengan Kotlin dan Jetpack Compose.
</p>

<p align="center">
  <a href="https://github.com/hanzcodereal/Huda-App/releases/latest">
    <img src="docs/btn_download_apk.png" alt="Download APK" width="240" />
  </a>
</p>

---

## Fitur

- **Jadwal sholat dan adzan**: perhitungan offline berbasis GPS, alarm adzan tepat waktu, opsi dering saat mode senyap.
- **Al-Qur'an offline**: teks Arab, transliterasi, terjemahan Indonesia dan Inggris, penanda terakhir dibaca, dan bookmark ayat.
- **Audio murattal**: unduh per surah dan dengarkan offline.
- **Arah kiblat**: kompas penunjuk Ka'bah memakai sensor perangkat.
- **Hadits dan doa**: hadits harian, doa hisnul muslim, jadwal imsakiyah Ramadhan, kalender Hijriyah.
- **Update dari dalam aplikasi**: cek rilis GitHub otomatis, unduh dan pasang langsung tanpa membuka browser.

## Developer

- Developer: Hanz Dev Official
- Telegram: https://t.me/hanzdevoffc
- Dukung: https://saweria.co/hanzreally

## Build APK Release lewat GitHub

1. Push proyek ini ke repositori GitHub.
2. Buka tab **Actions**, pilih **Build Release APK**, lalu tekan **Run workflow**.
3. Setelah selesai, APK ada di bagian **Artifacts** dan di halaman **Releases** (tag `v1.0.0`).

Build release memakai key di `keystore/huda-release.jks` dan `keystore.properties`. Pakai key yang sama di setiap rilis supaya update dari dalam aplikasi bisa dipasang di atas versi lama.

Update dalam aplikasi membaca rilis terbaru dari `hanzcodereal/Huda-App`. Ubah `UPDATE_RELEASES_URL` dan `UPDATE_RELEASES_PAGE_URL` di `app/src/main/java/app/huda/util/Constants.kt` jika nama repositori berbeda. Untuk rilis berikutnya, naikkan `appVersionCode` dan `appVersionName` di `app/build.gradle.kts`.

## Build lokal

Kebutuhan: JDK 17, Android SDK Platform 36, Build-Tools 36.0.0.

```bash
./gradlew assembleRelease
```

APK ada di `app/build/outputs/apk/release/`.
