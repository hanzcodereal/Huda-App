package app.huda.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.huda.R
import app.huda.domain.model.AppLanguage
import app.huda.ui.component.SanctuaryCard
import app.huda.ui.component.SectionHeader
import app.huda.ui.theme.surfaceContainerLowest
import app.huda.util.HijriCalendarCell
import app.huda.util.HijriCalendarPage
import app.huda.util.buildHijriCalendarCells
import app.huda.util.currentGregorianSummary
import app.huda.util.currentHijriPage
import app.huda.util.currentHijriSummary
import app.huda.util.daysUntil
import app.huda.util.gregorianMonthLabel
import app.huda.util.hijriRangeLabel
import app.huda.util.hijriWeekdayHeaders
import app.huda.util.ramadanProgress
import app.huda.util.shiftHijriPage
import app.huda.util.upcomingIslamicEvents
import java.time.LocalDate
import java.time.YearMonth

@Composable
fun CalendarScreen(
    appLanguage: AppLanguage,
    onBack: () -> Unit
) {
    val today = remember { LocalDate.now() }
    val initialPage = remember { currentHijriPage(today) }
    var pageYear by rememberSaveable { mutableStateOf(initialPage.year) }
    var pageMonth by rememberSaveable { mutableStateOf(initialPage.monthValue) }
    val page = HijriCalendarPage(pageYear, pageMonth)
    val cells = remember(pageYear, pageMonth) { buildHijriCalendarCells(page, today) }
    val weekdayHeaders = remember(appLanguage) { hijriWeekdayHeaders(appLanguage) }
    val events = remember(appLanguage) { upcomingIslamicEvents(appLanguage, today) }
    val ramadan = remember { ramadanProgress(today) }

    fun moveTo(target: HijriCalendarPage) {
        pageYear = target.year
        pageMonth = target.monthValue
    }

    OverlayShell(
        title = stringResource(R.string.calendar_title),
        subtitle = "${currentHijriSummary(appLanguage, today)} - ${currentGregorianSummary(appLanguage, today)}",
        onBack = onBack
    ) {
        SanctuaryCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = { moveTo(shiftHijriPage(page, -1)) }) {
                    Icon(
                        imageVector = Icons.Rounded.ChevronLeft,
                        contentDescription = stringResource(R.string.calendar_previous_month),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = hijriRangeLabel(appLanguage, page),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    cells.firstOrNull { it.isCurrentMonth }?.let { first ->
                        Text(
                            text = gregorianMonthLabel(appLanguage, YearMonth.from(first.date)),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = { moveTo(shiftHijriPage(page, 1)) }) {
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = stringResource(R.string.calendar_next_month),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                weekdayHeaders.forEach { label ->
                    Text(
                        text = label,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.sp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Clip
                    )
                }
            }

            cells.chunked(7).forEach { week ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    week.forEach { cell ->
                        CalendarDayCell(cell = cell, modifier = Modifier.weight(1f))
                    }
                }
            }

            Text(
                text = stringResource(R.string.calendar_legend),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (page != initialPage) {
                Text(
                    text = stringResource(R.string.calendar_today),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickableNoRipple { moveTo(initialPage) }
                        .padding(horizontal = 4.dp, vertical = 6.dp)
                )
            }
        }

        if (ramadan != null) {
            SanctuaryCard(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
                Text(
                    text = stringResource(R.string.calendar_ramadan_day, ramadan.first, ramadan.second),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
        }

        SanctuaryCard {
            SectionHeader(
                eyebrow = stringResource(R.string.calendar_title),
                title = stringResource(R.string.calendar_events)
            )
            events.forEach { event ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = event.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${event.hijriLabel} - ${currentGregorianSummary(appLanguage, event.gregorianDate)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = if (daysUntil(event.gregorianDate, today) == 0L) {
                            stringResource(R.string.calendar_today)
                        } else {
                            stringResource(R.string.calendar_days_left, daysUntil(event.gregorianDate, today).toInt())
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CalendarDayCell(cell: HijriCalendarCell, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val background = when {
        cell.isToday -> colors.primary
        cell.isRamadan && cell.isCurrentMonth -> colors.secondaryContainer
        else -> colors.surfaceContainerLowest.copy(alpha = if (cell.isCurrentMonth) 0.9f else 0f)
    }
    val primaryText = when {
        cell.isToday -> colors.onPrimary
        cell.isCurrentMonth -> colors.onSurface
        else -> colors.onSurfaceVariant.copy(alpha = 0.4f)
    }
    val secondaryText = if (cell.isToday) colors.onPrimary.copy(alpha = 0.85f) else primaryText.copy(alpha = 0.65f)

    Box(
        modifier = modifier
            .aspectRatio(0.88f)
            .clip(RoundedCornerShape(12.dp))
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = cell.hijriDay.toString(),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (cell.isToday) FontWeight.ExtraBold else FontWeight.Bold,
                color = primaryText,
                maxLines = 1
            )
            Text(
                text = cell.gregorianDay.toString(),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.sp),
                color = secondaryText,
                maxLines = 1
            )
        }
    }
}

private fun Modifier.clickableNoRipple(onClick: () -> Unit): Modifier =
    this.then(Modifier.clickable(onClick = onClick))
