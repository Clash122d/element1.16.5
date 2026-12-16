// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.internal.shaded.fdp.v2_18_2;

import java.util.Iterator;
import java.util.TreeMap;
import java.util.Map;
import java.util.NavigableMap;
import java.math.BigInteger;

class FastIntegerMath
{
    public static final BigInteger FIVE;
    static final BigInteger TEN_POW_16;
    static final BigInteger FIVE_POW_16;
    private static final BigInteger[] SMALL_POWERS_OF_TEN;
    
    private FastIntegerMath() {
    }
    
    static BigInteger computePowerOfTen(final NavigableMap<Integer, BigInteger> powersOfTen, final int n) {
        if (n < FastIntegerMath.SMALL_POWERS_OF_TEN.length) {
            return FastIntegerMath.SMALL_POWERS_OF_TEN[n];
        }
        if (powersOfTen == null) {
            return FastIntegerMath.FIVE.pow(n).shiftLeft(n);
        }
        final Map.Entry<Integer, BigInteger> floorEntry = powersOfTen.floorEntry(n);
        final Integer floorN = floorEntry.getKey();
        if (floorN == n) {
            return floorEntry.getValue();
        }
        return FftMultiplier.multiply(floorEntry.getValue(), computePowerOfTen(powersOfTen, n - floorN));
    }
    
    static BigInteger computeTenRaisedByNFloor16Recursive(final NavigableMap<Integer, BigInteger> powersOfTen, int n) {
        n &= 0xFFFFFFF0;
        final Map.Entry<Integer, BigInteger> floorEntry = powersOfTen.floorEntry(n);
        final int floorPower = floorEntry.getKey();
        final BigInteger floorValue = floorEntry.getValue();
        if (floorPower == n) {
            return floorValue;
        }
        final int diff = n - floorPower;
        BigInteger diffValue = powersOfTen.get(diff);
        if (diffValue == null) {
            diffValue = computeTenRaisedByNFloor16Recursive(powersOfTen, diff);
            powersOfTen.put(diff, diffValue);
        }
        return FftMultiplier.multiply(floorValue, diffValue);
    }
    
    static NavigableMap<Integer, BigInteger> createPowersOfTenFloor16Map() {
        final NavigableMap<Integer, BigInteger> powersOfTen = new TreeMap<Integer, BigInteger>();
        powersOfTen.put(0, BigInteger.ONE);
        powersOfTen.put(16, FastIntegerMath.TEN_POW_16);
        return powersOfTen;
    }
    
    public static long estimateNumBits(final long numDecimalDigits) {
        return (numDecimalDigits * 3402L >>> 10) + 1L;
    }
    
    static NavigableMap<Integer, BigInteger> fillPowersOf10Floor16(final int from, final int to) {
        final NavigableMap<Integer, BigInteger> powers = new TreeMap<Integer, BigInteger>();
        powers.put(0, BigInteger.valueOf(5L));
        powers.put(16, FastIntegerMath.FIVE_POW_16);
        fillPowersOfNFloor16Recursive(powers, from, to);
        for (final Map.Entry<Integer, BigInteger> e : powers.entrySet()) {
            e.setValue(e.getValue().shiftLeft(e.getKey()));
        }
        return powers;
    }
    
    static void fillPowersOfNFloor16Recursive(final NavigableMap<Integer, BigInteger> powersOfTen, final int from, final int to) {
        final int numDigits = to - from;
        if (numDigits <= 18) {
            return;
        }
        final int mid = splitFloor16(from, to);
        final int n = to - mid;
        if (!powersOfTen.containsKey(n)) {
            fillPowersOfNFloor16Recursive(powersOfTen, from, mid);
            fillPowersOfNFloor16Recursive(powersOfTen, mid, to);
            powersOfTen.put(n, computeTenRaisedByNFloor16Recursive(powersOfTen, n));
        }
    }
    
    static long unsignedMultiplyHigh(final long x, final long y) {
        final long x2 = x & 0xFFFFFFFFL;
        final long x3 = x >>> 32;
        final long y2 = y & 0xFFFFFFFFL;
        final long y3 = y >>> 32;
        final long p11 = x3 * y3;
        final long p12 = x2 * y3;
        final long p13 = x3 * y2;
        final long p14 = x2 * y2;
        final long middle = p13 + (p14 >>> 32) + (p12 & 0xFFFFFFFFL);
        return p11 + (middle >>> 32) + (p12 >>> 32);
    }
    
    static int splitFloor16(final int from, final int to) {
        final int range = to - from + 31 >>> 5 << 4;
        return to - range;
    }
    
    static {
        FIVE = BigInteger.valueOf(5L);
        TEN_POW_16 = BigInteger.valueOf(10000000000000000L);
        FIVE_POW_16 = BigInteger.valueOf(152587890625L);
        SMALL_POWERS_OF_TEN = new BigInteger[] { BigInteger.ONE, BigInteger.TEN, BigInteger.valueOf(100L), BigInteger.valueOf(1000L), BigInteger.valueOf(10000L), BigInteger.valueOf(100000L), BigInteger.valueOf(1000000L), BigInteger.valueOf(10000000L), BigInteger.valueOf(100000000L), BigInteger.valueOf(1000000000L), BigInteger.valueOf(10000000000L), BigInteger.valueOf(100000000000L), BigInteger.valueOf(1000000000000L), BigInteger.valueOf(10000000000000L), BigInteger.valueOf(100000000000000L), BigInteger.valueOf(1000000000000000L) };
    }
}
