/*
 * AdventOfCode2026
 * Copyright (C) 2026 SizableShrimp
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package me.sizableshrimp.adventofcode2026.days

import me.sizableshrimp.adventofcode2026.templates.Coordinate
import me.sizableshrimp.adventofcode2026.templates.Day
import me.sizableshrimp.adventofcode2026.util.*

class Day03 : Day() {
    override fun evaluate(): Result {
        val grid = this.lines.toBooleanGrid { it == '#' }
        val size = grid.size
        var part1 = 0
        var part2 = 0

        grid.forEach2D { x, y, isTree ->
            if (!isTree) return@forEach2D
            for (dx in 1..<(size - x)) {
                for (dy in 0..<(size - y)) {
                    val offset = Coordinate(dx, dy)
                    val offsetRotated = offset.rotate90(90)
                    val offsetRotated2 = offsetRotated.rotate90(90)

                    val b = offset.resolve(x, y)
                    val c = b + offsetRotated
                    val d = c + offsetRotated2

                    if (grid.getOrNull(b) == true && grid.getOrNull(c) == true && grid.getOrNull(d) == true) {
                        if (dy == 0) part1++
                        part2++
                    }
                }
            }
        }

        return Result.of(part1, part2)
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Day03().run()
        }

        // Dummy to ensure util package always stays imported
        @Suppress("UNUSED")
        private fun never() = 0.repeat(0)
    }
}