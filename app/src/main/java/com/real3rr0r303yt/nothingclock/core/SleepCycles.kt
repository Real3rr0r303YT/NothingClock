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

/**
 * Bedtimes that let you wake at the end of a sleep cycle instead of in the middle of one.
 * Uses the common rule of thumb: cycles of about 90 minutes plus ~15 minutes to fall asleep.
 */
object SleepCycles {
    const val CYCLE_MINUTES = 90
    const val FALL_ASLEEP_MINUTES = 15

    /** For a wake time, the bedtimes (hour, minute) for each cycle count, longest sleep first. */
    fun bedtimes(wakeHour: Int, wakeMinute: Int, cycles: List<Int> = listOf(6, 5)): List<Pair<Int, Int>> {
        val wake = wakeHour * 60 + wakeMinute
        return cycles.map { n ->
            val t = Math.floorMod(wake - n * CYCLE_MINUTES - FALL_ASLEEP_MINUTES, 24 * 60)
            t / 60 to t % 60
        }
    }
}
