package app.huda.ui.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import app.huda.ui.viewmodel.AppUpdateUiState
import app.huda.ui.viewmodel.AppUpdateViewModel

@Composable
fun UpdatePromptDialog(
    updateState: AppUpdateUiState,
    viewModel: AppUpdateViewModel
) {
    var dismissedVersion by rememberSaveable { mutableStateOf("") }
    var installTriggeredFor by remember { mutableStateOf(0L) }

    LaunchedEffect(updateState.canInstallDownloadedUpdate, updateState.downloadId) {
        if (updateState.canInstallDownloadedUpdate &&
            updateState.downloadId > 0L &&
            installTriggeredFor != updateState.downloadId
        ) {
            installTriggeredFor = updateState.downloadId
            viewModel.installDownloadedUpdate()
        }
    }

    if (!updateState.hasUpdate || dismissedVersion == updateState.latestVersionName) return

    val busy = updateState.isDownloading
    AlertDialog(
        onDismissRequest = { if (!busy) dismissedVersion = updateState.latestVersionName },
        title = { Text("Pembaruan tersedia") },
        text = {
            Text(
                text = buildString {
                    append("Huda App ")
                    append(updateState.latestVersionName)
                    append(" sudah dirilis. Kamu memakai versi ")
                    append(updateState.currentVersionName)
                    append(".")
                    val notes = updateState.notes.lineSequence().take(6).joinToString("\n").trim()
                    if (notes.isNotBlank()) {
                        append("\n\n")
                        append(notes)
                    }
                    updateState.errorMessage?.let {
                        append("\n\n")
                        append(it)
                    }
                },
                style = MaterialTheme.typography.bodyMedium
            )
        },
        confirmButton = {
            TextButton(
                enabled = !busy,
                onClick = {
                    if (updateState.canInstallDownloadedUpdate) {
                        viewModel.installDownloadedUpdate()
                    } else {
                        viewModel.downloadLatestUpdate()
                    }
                }
            ) {
                Text(
                    when {
                        busy -> "Mengunduh"
                        updateState.canInstallDownloadedUpdate -> "Pasang sekarang"
                        else -> "Unduh dan pasang"
                    }
                )
            }
        },
        dismissButton = {
            TextButton(
                enabled = !busy,
                onClick = { dismissedVersion = updateState.latestVersionName }
            ) {
                Text("Nanti")
            }
        }
    )
}
