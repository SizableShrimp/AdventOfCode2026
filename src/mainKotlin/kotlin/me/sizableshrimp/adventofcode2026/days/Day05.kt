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
import me.sizableshrimp.adventofcode2026.util.*

class Day05 : Day() {
    override fun evaluate(): Result {
        val buttons = this.lines[0].split(" ").map(Button::parseButton)
        val part1 = mutableSetOf<Int>()
        val part2 = mutableSetOf<Int>()
        val queue = ArrayDeque<Pair<Int, Int>>()

        queue.add(0 to 0)
        val addNum = { pressed: Int, num: Int ->
            if (num / 10_000 == 0 && part2.add(num)) {
                if (pressed < 3) part1.add(num)
                queue.add((pressed + 1) to num)
            }
        }

        while (queue.isNotEmpty()) {
            val (pressed, num) = queue.removeFirst()

            for (button in buttons) {
                addNum(pressed, button.compute(num))
            }
        }

        return Result.of(part1.sum(), part2.sum())
    }

    private class Button(val type: ButtonType, val first: Int = 0, val second: Int = 0) {
        fun compute(num: Int) = when (this.type) {
            ButtonType.ADD_DIGIT -> num * 10 + this.first
            ButtonType.MULTIPLY -> num * this.first
            ButtonType.DIVIDE -> num / this.first
            ButtonType.REPLACE -> replace(num, this.first, this.second)
            ButtonType.OCTAL -> toOctal(num)
            ButtonType.BACKSPACE -> num / 10
        }

        companion object {
            fun parseButton(button: String): Button {
                val button = button.substring(1, button.length - 1)
                val c = button[0]

                return if (c == '*') {
                    Button(ButtonType.MULTIPLY, button[1].digitToInt())
                } else if (c == '/') {
                    Button(ButtonType.DIVIDE, button[1].digitToInt())
                } else if (c == 'o') {
                    Button(ButtonType.OCTAL)
                } else if (c == 'b') {
                    Button(ButtonType.BACKSPACE)
                } else if (button.length > 1 && button[1] == '-') {
                    Button(ButtonType.REPLACE, c.digitToInt(), button.last().digitToInt())
                } else {
                    Button(ButtonType.ADD_DIGIT, c.digitToInt())
                }
            }

            fun toOctal(num: Int): Int {
                var num = num
                var octal = 0
                var place = 1

                while (num != 0) {
                    octal += (num % 8) * place
                    num /= 8
                    place *= 10
                }

                return octal
            }

            fun replace(num: Int, from: Int, to: Int): Int {
                if (num == 0) return if (from == 0) to else 0
                var num = num
                var res = 0
                var place = 1

                while (num != 0) {
                    var ones = num % 10
                    if (ones == from) ones = to

                    res += ones * place
                    num /= 10
                    place *= 10
                }

                return res
            }
        }
    }

    private enum class ButtonType {
        ADD_DIGIT,
        MULTIPLY,
        DIVIDE,
        REPLACE,
        OCTAL,
        BACKSPACE
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            Day05().run()
        }

        // Dummy to ensure util package always stays imported
        @Suppress("UNUSED")
        private fun never() = 0.repeat(0)
    }
}