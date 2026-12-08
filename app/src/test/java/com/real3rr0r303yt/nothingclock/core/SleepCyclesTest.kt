/*
 * NothingClock – private clock, alarm, timer & stopwatch for Android
 * Copyright (C) 2026 Real3rr0r303YT
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package com.real3rr0r303yt.nothingclock.core

import org.junit.Assert.assertEquals
import org.junit.Test

class SleepCyclesTest {

    @Test fun bedtimesForSevenAm() {
        // 07:00 - 9h - 15m = 21:45; 07:00 - 7.5h - 15m = 23:15
        assertEquals(listOf(21 to 45, 23 to 15), SleepCycles.bedtimes(7, 0))
    }

    @Test fun bedtimesWrapAroundMidnight() {
        // 01:30 - 9h15 = 16:15 previous day
        assertEquals(listOf(16 to 15), SleepCycles.bedtimes(1, 30, listOf(6)))
    }

    @Test fun lateWakeTimeStaysSameDay() {
        assertEquals(listOf(6 to 45), SleepCycles.bedtimes(13, 0, listOf(4))) // 13:00 - 6h - 15m
    }
}
