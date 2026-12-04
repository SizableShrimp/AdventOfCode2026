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

import me.sizableshrimp.adventofcode2026.templates.SeparatedDay
import me.sizableshrimp.adventofcode2026.util.*
import java.util.PriorityQueue
import kotlin.math.min

class Day04 : SeparatedDay() {
    override fun part1() = this.lines.sumOf(this::solve)

    override fun part2() = solve(this.lines.joinToString(separator = ""))

    private fun solve(barcode: String): Int {
        var barcode = barcode

        // Simplify patterns that start or end with wildcards
        while (barcode.isNotEmpty() && barcode[0] == '?') {
            barcode = barcode.substring(1)
        }
        if (barcode.isEmpty()) return 1
        while (barcode.isNotEmpty() && barcode.last() == '?') {
            barcode = barcode.substring(0, barcode.length - 1)
        }
        if (barcode.isEmpty()) return 1

        val queue = PriorityQueue<Pair<String, Int>>(Comparator.comparingInt { (pattern, _) -> pattern.length })
        queue.add("" to 0)
        var minCost = Int.MAX_VALUE
        val addToQueue = { pair: Pair<String, Int> ->
            val (pattern, idx) = pair
            if (idx == barcode.length) {
                minCost = min(minCost, pattern.length)
            } else if (pattern.length < minCost) {
                queue.add(pair)
            }
        }

        while (queue.isNotEmpty()) {
            val (pattern, idx) = queue.remove()
            val c = barcode[idx]
            if (pattern.length >= minCost) continue

            // Extend the pattern with the current char if we are allowed to
            // Note that we intentionally allow adding the wildcard ? as part of the pattern and resolve it later as needed!
            if (idx <= pattern.length) {
                addToQueue((pattern + c) to (idx + 1))
            }

            if (pattern.isNotEmpty()) {
                val wrappedIdx = idx % pattern.length
                val patternChar = pattern[wrappedIdx]

                if (c != '?' && patternChar == '?') {
                    // We used up the wildcard
                    val newPattern = pattern.substring(0, wrappedIdx) + c + pattern.substring(wrappedIdx + 1)
                    addToQueue(newPattern to (idx + 1))
                } else if (c == '?' || c == patternChar) {
                    // Keep the current pattern, it works!
                    addToQueue(pattern to (idx + 1))
                }
            }
        }

        return minCost
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Day04().run()
        }

        // Dummy to ensure util package always stays imported
        @Suppress("UNUSED")
        private fun never() = 0.repeat(0)
    }
}