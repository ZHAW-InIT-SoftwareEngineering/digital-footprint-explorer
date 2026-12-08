/*
 * Copyright (C) 2026 Zurich University of Applied Sciences, Switzerland
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ch.zhaw.digitalfootprintexplorer.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ch.zhaw.digitalfootprintexplorer.R
import ch.zhaw.digitalfootprintexplorer.model.GardenState
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

/**
 * Explains the five garden states. The ranges come from the bounds in [GardenState], so the text
 * always matches the calculation. [current] is highlighted, null highlights nothing.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GardenLegendSheet(
    current: GardenState?,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = stringResource(R.string.garden_legend_title),
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.garden_legend_intro),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            GardenState.entries.forEach { state ->
                LegendRow(state = state, highlighted = state == current)
            }

            Spacer(modifier = Modifier.height(8.dp))
            TextButton(
                onClick = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion { onDismiss() }
                },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text(stringResource(R.string.garden_legend_close))
            }
        }
    }
}

@Composable
private fun LegendRow(state: GardenState, highlighted: Boolean) {
    val background = if (highlighted) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent
    val textColor = if (highlighted) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(background, MaterialTheme.shapes.medium)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            // Read each row as one item: name, range and "current" together.
            .semantics(mergeDescendants = true) {},
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Image(
            painter = painterResource(state.imageRes()),
            contentDescription = null,
            modifier = Modifier.size(56.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(state.labelRes()),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (highlighted) FontWeight.Bold else null,
                    color = textColor
                )
                if (highlighted) {
                    Text(
                        text = stringResource(R.string.garden_legend_current),
                        style = MaterialTheme.typography.labelMedium,
                        color = textColor
                    )
                }
            }
            Text(
                text = state.rangeText(),
                style = MaterialTheme.typography.bodyMedium,
                color = if (highlighted) textColor else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun Double.percent(): Int = (absoluteValue * 100).roundToInt()

@Composable
private fun GardenState.rangeText(): String = when (this) {
    GardenState.FLOURISHING -> stringResource(
        R.string.garden_legend_range_flourishing,
        GardenState.FLOURISHING_MAX.percent()
    )
    GardenState.GROWING -> stringResource(
        R.string.garden_legend_range_growing,
        GardenState.GROWING_MAX.percent(),
        GardenState.FLOURISHING_MAX.percent()
    )
    GardenState.STABLE -> stringResource(
        R.string.garden_legend_range_stable,
        GardenState.STABLE_BELOW.percent()
    )
    GardenState.WILTING -> stringResource(
        R.string.garden_legend_range_wilting,
        GardenState.STABLE_BELOW.percent(),
        GardenState.WILTING_MAX.percent()
    )
    GardenState.WITHERED -> stringResource(
        R.string.garden_legend_range_withered,
        GardenState.WILTING_MAX.percent()
    )
}
