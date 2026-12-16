// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math;

public final class BitArray
{
    private final long[] data;
    private final int bitsPerEntry;
    private final int maxSeqLocIndex;
    private final long mask;
    private final int longLen;
    
    public BitArray(final int bitsPerEntry, final int arraySize, final long[] buffer) {
        this.bitsPerEntry = bitsPerEntry;
        this.maxSeqLocIndex = 64 - bitsPerEntry;
        this.mask = (1L << bitsPerEntry) - 1L;
        this.longLen = arraySize * bitsPerEntry >> 6;
        if (buffer.length < this.longLen) {
            this.data = new long[this.longLen];
        }
        else {
            this.data = buffer;
        }
    }
    
    public BitArray(final int bitsPerEntry, final int arraySize) {
        this.bitsPerEntry = bitsPerEntry;
        this.maxSeqLocIndex = 64 - bitsPerEntry;
        this.mask = (1L << bitsPerEntry) - 1L;
        this.longLen = arraySize * bitsPerEntry >> 6;
        this.data = new long[this.longLen];
    }
    
    public long[] getData() {
        return this.data;
    }
    
    public void set(final int index, final int value) {
        if (this.longLen == 0) {
            return;
        }
        final int bitIndexStart = index * this.bitsPerEntry;
        final int longIndexStart = bitIndexStart >> 6;
        final int localBitIndexStart = bitIndexStart & 0x3F;
        this.data[longIndexStart] = ((this.data[longIndexStart] & ~(this.mask << localBitIndexStart)) | (long)value << localBitIndexStart);
        if (localBitIndexStart > this.maxSeqLocIndex) {
            final int longIndexEnd = longIndexStart + 1;
            final int localShiftStart = 64 - localBitIndexStart;
            final int localShiftEnd = this.bitsPerEntry - localShiftStart;
            this.data[longIndexEnd] = (this.data[longIndexEnd] >>> localShiftEnd << localShiftEnd | (long)value >> localShiftStart);
        }
    }
    
    public final int get(final int index) {
        if (this.longLen == 0) {
            return 0;
        }
        final int bitIndexStart = index * this.bitsPerEntry;
        final int longIndexStart = bitIndexStart >> 6;
        final int localBitIndexStart = bitIndexStart & 0x3F;
        if (localBitIndexStart <= this.maxSeqLocIndex) {
            return (int)(this.data[longIndexStart] >>> localBitIndexStart & this.mask);
        }
        final int localShift = 64 - localBitIndexStart;
        return (int)((this.data[longIndexStart] >>> localBitIndexStart | this.data[longIndexStart + 1] << localShift) & this.mask);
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
            while (localStart <= maxSeqLocIndex) {
                final int lastVal = arr[arrI++];
                l |= (long)lastVal << localStart;
                localStart += bitsPerEntry;
            }
            if (localStart < 64) {
                if (i != this.longLen - 1) {
                    final int lastVal = arr[arrI++];
                    final int shift = 64 - localStart;
                    final long nextVal = lastVal >> shift;
                    l |= lastVal - (nextVal << shift) << localStart;
                    data[i] = l;
                    l = (data[i + 1] = nextVal);
                    localStart -= maxSeqLocIndex;
                }
            }
            else {
                localStart = 0;
                data[i] = l;
                l = 0L;
            }
        }
    }
    
    public int[] toRaw() {
        return this.toRaw(new int[4096]);
    }
    
    public int[] toRaw(final int[] buffer) {
        final long[] data = this.data;
        final int dataLength = this.longLen;
        final int bitsPerEntry = this.bitsPerEntry;
        final long maxEntryValue = this.mask;
        final int maxSeqLocIndex = this.maxSeqLocIndex;
        int localStart = 0;
        int arrI = 0;
        for (int i = 0; i < dataLength; ++i) {
            long l = data[i];
            while (localStart <= maxSeqLocIndex) {
                final char lastVal = (char)(l >>> localStart & maxEntryValue);
                buffer[arrI++] = lastVal;
                localStart += bitsPerEntry;
            }
            if (localStart < 64) {
                if (i != dataLength - 1) {
                    char lastVal = (char)(l >>> localStart);
                    localStart -= maxSeqLocIndex;
                    l = data[i + 1];
                    final int localShift = bitsPerEntry - localStart;
                    lastVal = (char)((long)lastVal | l << localShift);
                    lastVal = (char)((long)lastVal & maxEntryValue);
                    buffer[arrI++] = lastVal;
                }
            }
            else {
                localStart = 0;
            }
        }
        return buffer;
    }
    
    public char[] toRaw(final char[] buffer) {
        final long[] data = this.data;
        final int dataLength = this.longLen;
        final int bitsPerEntry = this.bitsPerEntry;
        final long maxEntryValue = this.mask;
        final int maxSeqLocIndex = this.maxSeqLocIndex;
        int localStart = 0;
        int arrI = 0;
        for (int i = 0; i < dataLength; ++i) {
            long l = data[i];
            while (localStart <= maxSeqLocIndex) {
                final char lastVal = (char)(l >>> localStart & maxEntryValue);
                buffer[arrI++] = lastVal;
                localStart += bitsPerEntry;
            }
            if (localStart < 64) {
                if (i != dataLength - 1) {
                    char lastVal = (char)(l >>> localStart);
                    localStart -= maxSeqLocIndex;
                    l = data[i + 1];
                    final int localShift = bitsPerEntry - localStart;
                    lastVal = (char)((long)lastVal | l << localShift);
                    lastVal = (char)((long)lastVal & maxEntryValue);
                    buffer[arrI++] = lastVal;
                }
            }
            else {
                localStart = 0;
            }
        }
        return buffer;
    }
}
