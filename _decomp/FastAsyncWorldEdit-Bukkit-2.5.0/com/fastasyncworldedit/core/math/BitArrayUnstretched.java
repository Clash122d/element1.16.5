// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

import com.fastasyncworldedit.core.util.MathMan;

public final class BitArrayUnstretched
{
    private final long[] data;
    private final int bitsPerEntry;
    private final int maxSeqLocIndex;
    private final int emptyBitCount;
    private final long mask;
    private final int longLen;
    
    public BitArrayUnstretched(final int bitsPerEntry, final int arraySize, final long[] buffer) {
        this.bitsPerEntry = bitsPerEntry;
        this.mask = (1L << bitsPerEntry) - 1L;
        this.emptyBitCount = 64 % bitsPerEntry;
        this.maxSeqLocIndex = 64 - (bitsPerEntry + this.emptyBitCount);
        final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntry);
        this.longLen = MathMan.ceilZero(arraySize / (float)blocksPerLong);
        if (buffer.length < this.longLen) {
            this.data = new long[this.longLen];
        }
        else {
            this.data = buffer;
        }
    }
    
    public BitArrayUnstretched(final int bitsPerEntry, final int arraySize) {
        this.bitsPerEntry = bitsPerEntry;
        this.mask = (1L << bitsPerEntry) - 1L;
        this.emptyBitCount = 64 % bitsPerEntry;
        this.maxSeqLocIndex = 64 - bitsPerEntry;
        final int blocksPerLong = MathMan.floorZero(64.0 / bitsPerEntry);
        this.longLen = MathMan.ceilZero(arraySize / (float)blocksPerLong);
        this.data = new long[this.longLen];
    }
    
    public long[] getData() {
        return this.data;
    }
    
    public void set(final int index, final int value) {
        if (this.longLen == 0) {
            return;
        }
        final int bitIndexStart = index * this.bitsPerEntry + MathMan.floorZero(index / (double)this.longLen) * this.emptyBitCount;
        final int longIndexStart = bitIndexStart >> 6;
        final int localBitIndexStart = bitIndexStart & 0x3F;
        this.data[longIndexStart] = ((this.data[longIndexStart] & ~(this.mask << localBitIndexStart)) | (long)value << localBitIndexStart);
    }
    
    public int get(final int index) {
        if (this.longLen == 0) {
            return 0;
        }
        final int bitIndexStart = index * this.bitsPerEntry + MathMan.floorZero(index / (double)this.longLen) * this.emptyBitCount;
        final int longIndexStart = bitIndexStart >> 6;
        final int localBitIndexStart = bitIndexStart & 0x3F;
        return (int)(this.data[longIndexStart] >>> localBitIndexStart & this.mask);
    }
    
    public int getLength() {
        return this.longLen;
    }
    
    public void fromRaw(final int[] arr) {
        final long[] data = this.data;
        final int bitsPerEntry = this.bitsPerEntry;
        final int maxSeqLocIndex = this.maxSeqLocIndex;
        int localStart = 0;
        int arrI = 0;
        long l = 0L;
        for (int i = 0; i < this.longLen; ++i) {
            while (localStart <= maxSeqLocIndex && arrI < arr.length) {
                final int lastVal = arr[arrI++];
                l |= (long)lastVal << localStart;
                localStart += bitsPerEntry;
            }
            localStart = 0;
            data[i] = l;
            l = 0L;
        }
    }
    
    public int[] toRaw() {
        return this.toRaw(new int[4096]);
    }
    
    public int[] toRaw(final int[] buffer) {
        final long[] data = this.data;
        final int bitsPerEntry = this.bitsPerEntry;
        final int maxSeqLocIndex = this.maxSeqLocIndex;
        int localStart = 0;
        int arrI = 0;
        for (int i = 0; i < this.longLen; ++i) {
            final long l = data[i];
            while (localStart <= maxSeqLocIndex && arrI < buffer.length) {
                final char lastVal = (char)(l >>> localStart & this.mask);
                buffer[arrI++] = lastVal;
                localStart += bitsPerEntry;
            }
            localStart = 0;
        }
        return buffer;
    }
    
    public char[] toRaw(final char[] buffer) {
        final long[] data = this.data;
        final int bitsPerEntry = this.bitsPerEntry;
        final int maxSeqLocIndex = this.maxSeqLocIndex;
        int localStart = 0;
        int arrI = 0;
        for (int i = 0; i < this.longLen; ++i) {
            final long l = data[i];
            while (localStart <= maxSeqLocIndex && arrI < buffer.length) {
                final char lastVal = (char)(l >>> localStart & this.mask);
                buffer[arrI++] = lastVal;
                localStart += bitsPerEntry;
            }
            localStart = 0;
        }
        return buffer;
    }
}
