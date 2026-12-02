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

import me.sizableshrimp.adventofcode2026.templates.Day
import me.sizableshrimp.adventofcode2026.util.repeat

class Day02 : Day() {
    override fun evaluate(): Result {
        // The general strategy for part 2 is to group the colors together and take all of a color at once.
        // This gets you 6 steps per occurrence of that color and is the most optimal you can hope to achieve.
        //
        // Then, the challenge only becomes sequencing the order in which you take the color groups.
        // The most optimal order is actually the reverse order of ROYGBV, since this maximizes the distance
        // to be 5 between each color when taking R -> V -> B -> G -> Y -> O, for a total of 25 steps
        // between the colors.
        //
        // This is assuming all 6 colors show up; every missing color (besides red) subtracts 6 steps from this count.
        // (5 steps are subtracted for the missing color and 1 more step is subtracted for the less optimal step count.)
        // For example, when blue is missing, going from V to G is 4 steps instead of 5, and you miss the 5 steps between V and B.
        //
        // One more note is that you must take away one occurrence of every color that isn't red to account for the instruction
        // needed to go to that color group. Since you start on red, you can use every red instruction to contribute 6 steps,
        // unlike the other colors.

        var part1 = 0
        var part2 = 0
        var pos = 0
        val seen = BooleanArray(6) { false }

        for (c in this.lines[0]) {
            val target = POSITIONS.getValue(c)

            part1 += if (target == pos) 6 else (target - pos).mod(6)
            if (target == 0 || seen[target]) {
                part2 += 6
            } else {
                seen[target] = true
            }

            pos = target
        }

        part2 += 25
        for (i in 1..<6) {
            if (!seen[i]) {
                part2 -= 6
            }
        }

        return Result.of(part1, part2)
    }

    companion object {
        val POSITIONS = "roygbv".withIndex().associate { (i, c) -> c to i }

        @JvmStatic
        fun main(args: Array<String>) {
            Day02().run()
        }

        // Dummy to ensure util package always stays imported
        @Suppress("UNUSED")
        private fun never() = 0.repeat(0)
    }
}