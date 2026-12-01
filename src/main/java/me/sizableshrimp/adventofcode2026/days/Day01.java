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

import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import me.sizableshrimp.adventofcode2026.helper.ListConvert;
import me.sizableshrimp.adventofcode2026.helper.OccurrenceHelper;
import me.sizableshrimp.adventofcode2026.templates.Day;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Day01 extends Day {
    static void main() {
        new Day01().run();
    }

    @Override
    protected Result evaluate() {
        IntList ids = ListConvert.ints(this.lines);
        Object2LongOpenHashMap<Integer> idToOccurrence = OccurrenceHelper.getOccurrences(ids);
        List<Object2LongMap.Entry<Integer>> entryList = new ArrayList<>(idToOccurrence.object2LongEntrySet());
        entryList.sort(Comparator.comparingLong(Object2LongMap.Entry::getLongValue));
        int[] sortedIds = entryList.stream().mapToInt(Object2LongMap.Entry::getKey).toArray();

        return Result.of(sortedIds[sortedIds.length - 1] * sortedIds[sortedIds.length - 2] * sortedIds[sortedIds.length - 3], sortedIds[0] * sortedIds[1] * sortedIds[2]);
    }
}
