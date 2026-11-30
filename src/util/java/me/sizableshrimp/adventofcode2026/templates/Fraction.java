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

package me.sizableshrimp.adventofcode2026.templates;

import me.sizableshrimp.adventofcode2026.helper.MathUtil;
import org.jspecify.annotations.NonNull;

public record Fraction(int numerator, int denominator) {
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction ONE = new Fraction(1, 1);

    public Fraction reciprocal() {
        return new Fraction(this.denominator, this.numerator);
    }

    public boolean isZero() {
        return this.numerator == 0;
    }

    /**
     * Computes the product of the given fraction with this fraction.
     * The returned fraction will be simplified.
     */
    public Fraction plus(Fraction other) {
        int lcm = MathUtil.lcm(this.denominator, other.denominator);

        return simplify(this.numerator * (lcm / this.denominator) + other.numerator * (lcm / other.denominator), lcm);
    }

    /**
     * Subtracts the given fraction from this fraction.
     * The returned fraction will be simplified.
     */
    public Fraction minus(Fraction other) {
        int lcm = MathUtil.lcm(this.denominator, other.denominator);

        return simplify(this.numerator * (lcm / this.denominator) - other.numerator * (lcm / other.denominator), lcm);
    }

    public Fraction times(Fraction other) {
        return simplify(this.numerator * other.numerator, this.denominator * other.denominator);
    }

    /**
     * Takes this fraction as the dividend and the other fraction as the divisor.
     * The returned fraction will be simplified.
     */
    public Fraction divide(Fraction other) {
        return simplify(this.numerator * other.denominator, this.denominator * other.numerator);
    }

    private static Fraction simplify(int numerator, int denominator) {
        if (denominator == -1) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int gcd = MathUtil.gcd(numerator, denominator);

        return new Fraction(numerator / gcd, denominator / gcd);
    }

    public double toDouble() {
        return ((double) this.numerator) / this.denominator;
    }

    public int component1() {
        return this.numerator;
    }

    public int component2() {
        return this.denominator;
    }

    @Override
    public @NonNull String toString() {
        return this.numerator + "/" + this.denominator;
    }
}
