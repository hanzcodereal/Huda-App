package app.huda.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.huda.R
import app.huda.domain.model.DailyDua
import app.huda.domain.model.HadithEntry
import app.huda.domain.model.UserSettings
import app.huda.ui.component.ArabicVerseText
import app.huda.ui.component.HudaTopAction
import app.huda.ui.component.SanctuaryCard
import app.huda.ui.theme.surfaceContainerLow
import app.huda.ui.viewmodel.SpiritualContentUiState

private const val COLLAPSED_HADITH_COUNT = 3

@Composable
fun HadithDuaScreen(
    settings: UserSettings,
    spiritualState: SpiritualContentUiState,
    initialTab: Int,
    onRefresh: () -> Unit,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit,
    onBack: (() -> Unit)? = null
) {
    var tab by rememberSaveable { mutableStateOf(initialTab) }
    var expandedCategories by rememberSaveable { mutableStateOf(setOf<String>()) }

    OverlayShell(
        title = stringResource(R.string.hadith_dua_title),
        subtitle = if (spiritualState.isRemote) {
            stringResource(R.string.online_spiritual_collections)
        } else {
            stringResource(R.string.offline_spiritual_collections)
        },
        onBack = onBack,
        trailing = {
            HudaTopAction(
                icon = Icons.Rounded.Refresh,
                label = stringResource(R.string.refresh_action),
                onClick = onRefresh
            )
        }
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ChoiceChip(
                label = stringResource(R.string.hadith_tab),
                selected = tab == 0,
                onClick = { tab = 0 }
            )
            ChoiceChip(
                label = stringResource(R.string.dua_tab),
                selected = tab == 1,
                onClick = { tab = 1 }
            )
        }

        if (spiritualState.errorMessage != null) {
            SanctuaryCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
                Text(
                    text = spiritualState.errorMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = stringResource(R.string.refresh_content),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clickable(onClick = onRefresh)
                        .padding(vertical = 6.dp)
                )
            }
        }

        if (spiritualState.isLoading && spiritualState.duas.isEmpty() && spiritualState.hadithOfDay == null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else if (tab == 0) {
            HadithContent(
                spiritualState = spiritualState,
                expandedCategories = expandedCategories,
                onToggleCategory = { category ->
                    expandedCategories = if (category in expandedCategories) {
                        expandedCategories - category
                    } else {
                        expandedCategories + category
                    }
                }
            )
        } else {
            DuaContent(
                spiritualState = spiritualState,
                bookmarkedIds = bookmarkedIds,
                onToggleBookmark = onToggleBookmark
            )
        }

        if (spiritualState.sourceLabel.isNotBlank()) {
            Text(
                text = stringResource(R.string.source) + ": " + spiritualState.sourceLabel,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun androidx.compose.foundation.layout.ColumnScope.HadithContent(
    spiritualState: SpiritualContentUiState,
    expandedCategories: Set<String>,
    onToggleCategory: (String) -> Unit
) {
    val hadithOfDay = spiritualState.hadithOfDay
    if (hadithOfDay == null && spiritualState.hadithCategories.isEmpty()) {
        EmptyStateCard(
            title = stringResource(R.string.hadith_empty_title),
            message = stringResource(R.string.hadith_empty_message)
        )
        return
    }

    hadithOfDay?.let { HadithCard(it) }

    spiritualState.hadithCategories.forEach { (category, items) ->
        val expanded = category in expandedCategories
        val visible = if (expanded) items else items.take(COLLAPSED_HADITH_COUNT)
        SanctuaryCard(containerColor = MaterialTheme.colorScheme.surfaceContainerLow) {
            Text(
                text = category,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            visible.forEach { hadith ->
                Text(
                    text = hadith.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                val meta = listOf(hadith.collection, hadith.reference, hadith.narrator)
                    .filter { it.isNotBlank() }
                    .joinToString(" - ")
                if (meta.isNotBlank()) {
                    Text(
                        text = meta,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (items.size > COLLAPSED_HADITH_COUNT) {
                Text(
                    text = if (expanded) {
                        stringResource(R.string.hadith_show_less)
                    } else {
                        stringResource(R.string.hadith_show_all, items.size)
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clickable { onToggleCategory(category) }
                        .padding(vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun androidx.compose.foundation.layout.ColumnScope.DuaContent(
    spiritualState: SpiritualContentUiState,
    bookmarkedIds: Set<String>,
    onToggleBookmark: (String) -> Unit
) {
    if (spiritualState.duas.isEmpty()) {
        EmptyStateCard(
            title = stringResource(R.string.dua_empty_title),
            message = stringResource(R.string.dua_empty_message)
        )
        return
    }
    spiritualState.duas
        .groupBy { it.category }
        .forEach { (category, duas) ->
            Text(
                text = category,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            duas.forEach { dua ->
                DuaCard(
                    dua = dua,
                    isBookmarked = bookmarkedIds.contains(dua.id),
                    onToggleBookmark = { onToggleBookmark(dua.id) }
                )
            }
        }
}

@Composable
private fun HadithCard(hadith: HadithEntry) {
    SanctuaryCard {
        Text(
            text = stringResource(R.string.hadith_of_the_day),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )
        if (hadith.title.isNotBlank()) {
            Text(
                text = hadith.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        if (hadith.arabicText.isNotBlank()) {
            ArabicVerseText(text = hadith.arabicText, fontSize = 22)
        }
        Text(
            text = hadith.text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        val meta = listOf(hadith.category, hadith.collection, hadith.reference, hadith.narrator)
            .filter { it.isNotBlank() }
            .joinToString(" - ")
        if (meta.isNotBlank()) {
            Text(
                text = meta,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun DuaCard(
    dua: DailyDua,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit
) {
    SanctuaryCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = dua.title,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = stringResource(R.string.bookmark_action),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
        ArabicVerseText(text = dua.arabic, fontSize = 24)
        Text(
            text = dua.transliteration,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = dua.translation,
            style = MaterialTheme.typography.bodyMedium
        )
        if (dua.sourceLabel.isNotBlank()) {
            Text(
                text = dua.sourceLabel,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
