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

package ch.zhaw.digitalfootprintexplorer.model

enum class GardenState {
    FLOURISHING,
    GROWING,
    STABLE,
    WILTING,
    WITHERED;

    companion object {
        // Bounds on the deviation (today - baseline) / baseline, used by the calculator and the legend.
        /** FLOURISHING at or below this. */
        const val FLOURISHING_MAX = -0.30
        /** GROWING at or below this. */
        const val GROWING_MAX = -0.10
        /** STABLE below this. */
        const val STABLE_BELOW = 0.10
        /** WILTING at or below this, WITHERED above. */
        const val WILTING_MAX = 0.40
    }
}