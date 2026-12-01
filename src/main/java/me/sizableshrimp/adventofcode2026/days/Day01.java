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

package me.sizableshrimp.adventofcode2026.days;

import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import it.unimi.dsi.fastutil.ints.IntList;
import me.sizableshrimp.adventofcode2026.helper.ListConvert;
import me.sizableshrimp.adventofcode2026.helper.OccurrenceHelper;
import me.sizableshrimp.adventofcode2026.templates.Day;

import java.util.Comparator;
import java.util.Map;

public class Day01 extends Day {
    static void main() {
        new Day01().run();
    }

    @Override
    protected Result evaluate() {
        IntList ids = ListConvert.ints(this.lines);
        Map<Integer, Long> idToOccurrence = OccurrenceHelper.getOccurrences(ids);

        return Result.of(this.solve(false, idToOccurrence), this.solve(true, idToOccurrence));
    }

    private Long solve(boolean lowestIds, Map<Integer, Long> idToOccurrence) {
        Multimap<Long, Long> map = MultimapBuilder.treeKeys(lowestIds ? Comparator.naturalOrder() : Comparator.<Long>reverseOrder()).arrayListValues().build();
        idToOccurrence.forEach((k, v) -> map.put(v, Long.valueOf(k)));

        return map.entries().stream().limit(3).map(Map.Entry::getValue).reduce(1L, (a, b) -> a * b);
    }
}
