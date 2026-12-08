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

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ch.zhaw.digitalfootprintexplorer.R
import ch.zhaw.digitalfootprintexplorer.model.GardenState

@DrawableRes
internal fun GardenState.imageRes(): Int = when (this) {
    GardenState.FLOURISHING -> R.drawable.garden_state_1_flourishing
    GardenState.GROWING -> R.drawable.garden_state_2_growing
    GardenState.STABLE -> R.drawable.garden_state_3_stable
    GardenState.WILTING -> R.drawable.garden_state_4_wilting
    GardenState.WITHERED -> R.drawable.garden_state_5_withered
}

@StringRes
internal fun GardenState.labelRes(): Int = when (this) {
    GardenState.FLOURISHING -> R.string.garden_state_flourishing
    GardenState.GROWING -> R.string.garden_state_growing
    GardenState.STABLE -> R.string.garden_state_stable
    GardenState.WILTING -> R.string.garden_state_wilting
    GardenState.WITHERED -> R.string.garden_state_withered
}

/**
 * @param showLegend shows the info button that opens [GardenLegendSheet].
 */
@Composable
fun GardenStateCard(state: GardenState?, showLegend: Boolean = true) {
    val imageRes = state?.imageRes() ?: R.drawable.garden_state_3_stable
    val statusText = stringResource(state?.labelRes() ?: R.string.garden_state_unknown)
    var legendOpen by rememberSaveable { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .padding(bottom = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(imageRes),
                        contentDescription = statusText,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit,
                        alpha = if (state == null) 0.3f else 1.0f
                    )
                }

                Text(
                    text = statusText,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (state != null) {
                    Text(
                        text = stringResource(R.string.your_digital_garden),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.outline,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            if (showLegend) {
                IconButton(
                    onClick = { legendOpen = true },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = stringResource(R.string.garden_legend_open),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    if (showLegend && legendOpen) {
        GardenLegendSheet(
            current = state,
            onDismiss = { legendOpen = false }
        )
    }
}