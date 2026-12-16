// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import java.util.Arrays;

public class FastBitSet
{
    private final int size;
    private final long[] bits;
    
    public FastBitSet(final int size) {
        this.size = size;
        this.bits = new long[size + 64 >> 6];
    }
    
    public FastBitSet(final long[] bits, final int size) {
        this.bits = bits;
        this.size = size;
    }
    
    public static long[] create(final int size) {
        return new long[size + 64 >> 6];
    }
    
    public static boolean get(final long[] bits, final int i) {
        return (bits[i >> 6] & 1L << (i & 0x3F)) != 0x0L;
    }
    
    public static void set(final long[] bits, final int i) {
        final int n = i >> 6;
        bits[n] |= 1L << (i & 0x3F);
    }
    
    public static void clear(final long[] bits, final int i) {
        final int n = i >> 6;
        bits[n] &= ~(1L << (i & 0x3F));
    }
    
    public static void set(final long[] bits, final int i, final boolean v) {
        if (v) {
            set(bits, i);
        }
        else {
            clear(bits, i);
        }
    }
    
    public static void setRange(final long[] bits, final int b, final int e) {
        final int bt = b >> 6;
        final int et = e >> 6;
        if (bt != et) {
            fill(bits, bt + 1, et, -1L);
            final int n = bt;
            bits[n] |= -1L << (b & 0x3F);
            final int n2 = et;
            bits[n2] |= ~(-1L << (e & 0x3F));
        }
        else {
            final int n3 = bt;
            bits[n3] |= (-1L << (b & 0x3F) & ~(-1L << (e & 0x3F)));
        }
    }
    
    public static void clearRange(final long[] bits, final int b, final int e) {
        final int bt = b >> 6;
        final int et = e >> 6;
        if (bt != et) {
            fill(bits, bt + 1, et, 0L);
            final int n = bt;
            bits[n] &= ~(-1L << (b & 0x3F));
            final int n2 = et;
            bits[n2] &= -1L << (e & 0x3F);
        }
        else {
            final int n3 = bt;
            bits[n3] &= (~(-1L << (b & 0x3F)) | -1L << (e & 0x3F));
        }
    }
    
    public static void setAll(final long[] bits) {
        Arrays.fill(bits, -1L);
    }
    
    public static void and(final long[] bits, final long[] other) {
        for (int end = Math.min(other.length, bits.length), i = 0; i < end; ++i) {
            final int n = i;
            bits[n] &= other[i];
        }
    }
    
    public static void or(final long[] bits, final long[] other) {
        for (int end = Math.min(other.length, bits.length), i = 0; i < end; ++i) {
            final int n = i;
            bits[n] |= other[i];
        }
    }
    
    private static void fill(final long[] a, final int b, final int e, final long l) {
        for (int i = b; i < e; ++i) {
            a[i] = l;
        }
    }
    
    public boolean get(final int i) {
        return (this.bits[i >> 6] & 1L << (i & 0x3F)) != 0x0L;
    }
    
    public void set(final int i) {
        final long[] bits = this.bits;
        final int n = i >> 6;
        bits[n] |= 1L << (i & 0x3F);
    }
    
    public void clear(final int i) {
        final long[] bits = this.bits;
        final int n = i >> 6;
        bits[n] &= ~(1L << (i & 0x3F));
    }
    
    public void set(final int i, final boolean v) {
        if (v) {
            this.set(i);
        }
        else {
            this.clear(i);
        }
    }
    
    public void setRange(final int b, final int e) {
        final int bt = b >> 6;
        final int et = e >> 6;
        if (bt != et) {
            fill(this.bits, bt + 1, et, -1L);
            final long[] bits = this.bits;
            final int n = bt;
            bits[n] |= -1L << (b & 0x3F);
            final long[] bits2 = this.bits;
            final int n2 = et;
            bits2[n2] |= ~(-1L << (e & 0x3F));
        }
        else {
            final long[] bits3 = this.bits;
            final int n3 = bt;
            bits3[n3] |= (-1L << (b & 0x3F) & ~(-1L << (e & 0x3F)));
        }
    }
    
    public void clearRange(final int b, final int e) {
        final int bt = b >> 6;
        final int et = e >> 6;
        if (bt != et) {
            fill(this.bits, bt + 1, et, 0L);
            final long[] bits = this.bits;
            final int n = bt;
            bits[n] &= ~(-1L << (b & 0x3F));
            final long[] bits2 = this.bits;
            final int n2 = et;
            bits2[n2] &= -1L << (e & 0x3F);
        }
        else {
            final long[] bits3 = this.bits;
            final int n3 = bt;
            bits3[n3] &= (~(-1L << (b & 0x3F)) | -1L << (e & 0x3F));
        }
    }
    
    public void and(final FastBitSet other) {
        for (int end = Math.min(other.bits.length, this.bits.length), i = 0; i < end; ++i) {
            final long[] bits = this.bits;
            final int n = i;
            bits[n] &= other.bits[i];
        }
    }
    
    public void or(final FastBitSet other) {
        for (int end = Math.min(other.bits.length, this.bits.length), i = 0; i < end; ++i) {
            final long[] bits = this.bits;
            final int n = i;
            bits[n] |= other.bits[i];
        }
    }
    
    public int cardinality() {
        if (this.size == 0) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < this.bits.length - 1; ++i) {
            count += Long.bitCount(this.bits[i]);
        }
        return count + Long.bitCount(this.bits[this.bits.length - 1] & ~(-1L << (this.size & 0x3F)));
    }
    
    public int size() {
        return this.size;
    }
    
    public IntIterator iterator() {
        return new IntIterator();
    }
    
    public class IntIterator
    {
        int index;
        long bitBuffer;
        int value;
        
        public IntIterator() {
            this.index = 0;
            this.bitBuffer = 0L;
            this.value = 0;
        }
        
        public boolean next() {
            while (this.bitBuffer == 0L) {
                if (this.index >= FastBitSet.this.bits.length) {
                    return false;
                }
                this.bitBuffer = FastBitSet.this.bits[this.index];
                ++this.index;
            }
            final long lowBit = Long.lowestOneBit(this.bitBuffer);
            final int bitIndex = Long.bitCount(lowBit - 1L);
            this.value = (this.index - 1 << 6) + bitIndex;
            this.bitBuffer ^= lowBit;
            return true;
        }
        
        public int getValue() {
            return this.value;
        }
    }
}
