// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import ru.elementcraft.commons.__libraries__.h2.mvstore.type.DataType;
import java.util.concurrent.atomic.AtomicLong;

public final class MemoryEstimator
{
    private static final int SKIP_SUM_SHIFT = 8;
    private static final int COUNTER_MASK = 255;
    private static final int SKIP_SUM_MASK = 65535;
    private static final int INIT_BIT_SHIFT = 24;
    private static final int INIT_BIT = 16777216;
    private static final int WINDOW_SHIFT = 8;
    private static final int MAGNITUDE_LIMIT = 7;
    private static final int WINDOW_SIZE = 256;
    private static final int WINDOW_HALF_SIZE = 128;
    private static final int SUM_SHIFT = 32;
    
    private MemoryEstimator() {
    }
    
    public static <T> int estimateMemory(final AtomicLong atomicLong, final DataType<T> dataType, final T t) {
        final long value = atomicLong.get();
        int counter = getCounter(value);
        int skipSum = getSkipSum(value);
        long n = value & 0x1000000L;
        long n2 = value >>> 32;
        int n3 = 0;
        int n4 = 0;
        if (n == 0L || counter-- == 0) {
            n4 = 1;
            n3 = ((t == null) ? 0 : dataType.getMemory(t));
            final long n5 = ((long)n3 << 8) - n2;
            if (n == 0L) {
                if (++counter == 256) {
                    n = 16777216L;
                }
                n2 = (n2 * counter + n5 + (counter >> 1)) / counter;
            }
            else {
                final int calculateMagnitude = calculateMagnitude(n2, (n5 >= 0L) ? n5 : (-n5));
                n2 += (n5 >> 7 - calculateMagnitude) + 1L >> 1;
                counter = ((1 << calculateMagnitude) - 1 & 0xFF);
                skipSum += (int)((counter << 8) - skipSum + 128L >> 8);
            }
        }
        return getAverage(updateStatsData(atomicLong, value, counter, skipSum, n, n2, n4, n3));
    }
    
    public static <T> int estimateMemory(final AtomicLong atomicLong, final DataType<T> dataType, final T[] array, final int n) {
        final long value = atomicLong.get();
        int counter = getCounter(value);
        int skipSum = getSkipSum(value);
        long n2 = value & 0x1000000L;
        long n3 = value >>> 32;
        int n4 = 0;
        int n5 = 0;
        if (n2 != 0L && counter >= n) {
            counter -= n;
        }
        else {
            int n6 = n;
            while (n6-- > 0) {
                final T t = array[n4++];
                final int n7 = (t == null) ? 0 : dataType.getMemory(t);
                n5 += n7;
                final long n8 = ((long)n7 << 8) - n3;
                if (n2 == 0L) {
                    if (++counter == 256) {
                        n2 = 16777216L;
                    }
                    n3 = (n3 * counter + n8 + (counter >> 1)) / counter;
                }
                else {
                    n6 -= counter;
                    final int calculateMagnitude = calculateMagnitude(n3, (n8 >= 0L) ? n8 : (-n8));
                    n3 += (n8 >> 7 - calculateMagnitude) + 1L >> 1;
                    counter += ((1 << calculateMagnitude) - 1 & 0xFF);
                    skipSum += (int)(((long)counter << 8) - skipSum + 128L >> 8);
                }
            }
        }
        return (getAverage(updateStatsData(atomicLong, value, counter, skipSum, n2, n3, n4, n5)) + 8) * n;
    }
    
    public static int samplingPct(final AtomicLong atomicLong) {
        final long value = atomicLong.get();
        final int n = ((value & 0x1000000L) == 0x0L) ? getCounter(value) : 256;
        final int n2 = getSkipSum(value) + n;
        return (n * 100 + (n2 >> 1)) / n2;
    }
    
    private static int calculateMagnitude(final long n, long n2) {
        int n3;
        for (n3 = 0; n2 < n && n3 < 7; ++n3, n2 <<= 1) {}
        return n3;
    }
    
    private static long updateStatsData(final AtomicLong atomicLong, final long n, final int n2, final int n3, final long n4, final long n5, final int n6, final int n7) {
        return updateStatsData(atomicLong, n, constructStatsData(n5, n4, n3, n2), n6, n7);
    }
    
    private static long constructStatsData(final long n, final long n2, final int n3, final int n4) {
        return n << 32 | n2 | (long)n3 << 8 | (long)n4;
    }
    
    private static long updateStatsData(final AtomicLong atomicLong, long value, long newValue, final int n, final int n2) {
        while (!atomicLong.compareAndSet(value, newValue)) {
            value = atomicLong.get();
            long n3 = value >>> 32;
            if (n > 0) {
                n3 += n2 - (n3 * n + 128L >> 8);
            }
            newValue = (n3 << 32 | (value & 0x100FFFFL));
        }
        return newValue;
    }
    
    private static int getCounter(final long n) {
        return (int)(n & 0xFFL);
    }
    
    private static int getSkipSum(final long n) {
        return (int)(n >> 8 & 0xFFFFL);
    }
    
    private static int getAverage(final long n) {
        return (int)(n >>> 40);
    }
}
