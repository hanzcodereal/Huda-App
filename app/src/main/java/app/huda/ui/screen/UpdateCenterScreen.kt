package app.huda.ui.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.huda.domain.model.UserSettings
import app.huda.ui.component.SanctuaryCard
import app.huda.ui.component.SectionHeader
import app.huda.ui.viewmodel.AppUpdateUiState
import app.huda.ui.viewmodel.AppUpdateViewModel
import app.huda.util.Constants

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun UpdateCenterScreen(
    settings: UserSettings,
    updateState: AppUpdateUiState,
    viewModel: AppUpdateViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    OverlayShell(
        title = "Pembaruan aplikasi",
        subtitle = "Terpasang v${updateState.currentVersionName}",
        onBack = onBack
    ) {
        SanctuaryCard {
            SectionHeader(
                eyebrow = "Status",
                title = if (updateState.hasUpdate) {
                    "Versi ${updateState.latestVersionName} tersedia"
                } else {
                    "Versi terbaru terpasang"
                }
            )
            Text(
                text = "Versi terpasang ${updateState.currentVersionName}",
                style = MaterialTheme.typography.bodyMedium
            )
            if (updateState.lastCheckedAt.isNotBlank()) {
                Text(
                    text = "Terakhir dicek ${updateState.lastCheckedAt}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            updateState.errorMessage?.let { message ->
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ChoiceChip(
                    label = if (updateState.isChecking) "Mengecek" else "Cek sekarang",
                    selected = false,
                    onClick = { if (!updateState.isChecking) viewModel.checkForUpdates() }
                )
                ChoiceChip(
                    label = if (settings.autoUpdateCheckEnabled) "Cek otomatis aktif" else "Cek otomatis mati",
                    selected = settings.autoUpdateCheckEnabled,
                    onClick = { viewModel.setAutoUpdateCheck(!settings.autoUpdateCheckEnabled) }
                )
            }
        }

        SanctuaryCard {
            SectionHeader(
                eyebrow = "Cara kerja",
                title = "Update dari GitHub Releases"
            )
            Text(
                text = "Huda App mengecek rilis terbaru di GitHub saat dibuka dan setiap 12 jam. Saat ada versi baru, kamu bisa mengunduh dan memasangnya langsung dari dalam aplikasi.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Android akan meminta izin pasang aplikasi dari Huda App satu kali. Data dan pengaturanmu tetap aman setelah update.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (updateState.hasUpdate) {
            SanctuaryCard {
                SectionHeader(
                    eyebrow = "Rilis terbaru",
                    title = updateState.releaseName.ifBlank { "Versi ${updateState.latestVersionName}" }
                )
                if (updateState.notes.isNotBlank()) {
                    Text(
                        text = updateState.notes.lineSequence().take(10).joinToString("\n"),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    Text(
                        text = "Ada rilis baru. Unduh sekarang untuk memasang build Huda App terbaru.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ChoiceChip(
                        label = if (updateState.isDownloading) "Mengunduh" else "Unduh update",
                        selected = true,
                        onClick = { if (!updateState.isDownloading) viewModel.downloadLatestUpdate() }
                    )
                    if (updateState.canInstallDownloadedUpdate) {
                        ChoiceChip(
                            label = "Pasang sekarang",
                            selected = true,
                            onClick = viewModel::installDownloadedUpdate
                        )
                    }
                    ChoiceChip(
                        label = "Buka rilis",
                        selected = false,
                        onClick = {
                            val releaseUrl = updateState.releasePageUrl.ifBlank { Constants.UPDATE_RELEASES_PAGE_URL }
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(releaseUrl)))
                        }
                    )
                }
            }
        } else {
            SanctuaryCard {
                SectionHeader(
                    eyebrow = "Saat ini",
                    title = "Belum ada pembaruan"
                )
                Text(
                    text = "Tekan Cek sekarang untuk mencari rilis terbaru kapan saja.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
