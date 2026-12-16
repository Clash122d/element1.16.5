// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.longs;

import java.util.Arrays;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.LongBuffer;

public class LongMappedBigList extends AbstractLongBigList
{
    public static int LOG2_BYTES;
    @Deprecated
    public static int LOG2_BITS;
    private static int CHUNK_SHIFT;
    public static final long CHUNK_SIZE;
    private static final long CHUNK_MASK;
    private final LongBuffer[] buffer;
    private final boolean[] readyToUse;
    private final int n;
    private final long size;
    
    protected LongMappedBigList(final LongBuffer[] buffer, final long size, final boolean[] readyToUse) {
        this.buffer = buffer;
        this.n = buffer.length;
        this.size = size;
        this.readyToUse = readyToUse;
        for (int i = 0; i < this.n; ++i) {
            if (i < this.n - 1 && buffer[i].capacity() != LongMappedBigList.CHUNK_SIZE) {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public static LongMappedBigList map(final FileChannel fileChannel) throws IOException {
        return map(fileChannel, ByteOrder.BIG_ENDIAN);
    }
    
    public static LongMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder) throws IOException {
        return map(fileChannel, byteOrder, FileChannel.MapMode.READ_ONLY);
    }
    
    public static LongMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder, final FileChannel.MapMode mapMode) throws IOException {
        final long size = fileChannel.size() / 8L;
        final int chunks = (int)((size + (LongMappedBigList.CHUNK_SIZE - 1L)) / LongMappedBigList.CHUNK_SIZE);
        final LongBuffer[] buffer = new LongBuffer[chunks];
        for (int i = 0; i < chunks; ++i) {
            buffer[i] = fileChannel.map(mapMode, i * LongMappedBigList.CHUNK_SIZE * 8L, Math.min(LongMappedBigList.CHUNK_SIZE, size - i * LongMappedBigList.CHUNK_SIZE) * 8L).order(byteOrder).asLongBuffer();
        }
        final boolean[] readyToUse = new boolean[chunks];
        Arrays.fill(readyToUse, true);
        return new LongMappedBigList(buffer, size, readyToUse);
    }
    
    private LongBuffer LongBuffer(final int n) {
        if (this.readyToUse[n]) {
            return this.buffer[n];
        }
        this.readyToUse[n] = true;
        return this.buffer[n] = this.buffer[n].duplicate();
    }
    
    public LongMappedBigList copy() {
        return new LongMappedBigList(this.buffer.clone(), this.size, new boolean[this.n]);
    }
    
    @Override
    public long getLong(final long index) {
        return this.LongBuffer((int)(index >>> LongMappedBigList.CHUNK_SHIFT)).get((int)(index & LongMappedBigList.CHUNK_MASK));
    }
    
    @Override
    public void getElements(final long from, final long[] a, int offset, int length) {
        int chunk = (int)(from >>> LongMappedBigList.CHUNK_SHIFT);
        int displ = (int)(from & LongMappedBigList.CHUNK_MASK);
        while (length > 0) {
            final LongBuffer b = this.LongBuffer(chunk);
            final int l = Math.min(b.capacity() - displ, length);
            if (l == 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
            b.position();
            b.get(a, offset, l);
            if ((displ += l) == LongMappedBigList.CHUNK_SIZE) {
                displ = 0;
                ++chunk;
            }
            offset += l;
            length -= l;
        }
    }
    
    @Override
    public long set(final long index, final long value) {
        final LongBuffer b = this.LongBuffer((int)(index >>> LongMappedBigList.CHUNK_SHIFT));
        final int i = (int)(index & LongMappedBigList.CHUNK_MASK);
        final long previousValue = b.get(i);
        b.put(i, value);
        return previousValue;
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    static {
        LongMappedBigList.LOG2_BYTES = 63 - Long.numberOfLeadingZeros(8L);
        LongMappedBigList.LOG2_BITS = 63 - Long.numberOfLeadingZeros(8L);
        LongMappedBigList.CHUNK_SHIFT = 30 - LongMappedBigList.LOG2_BYTES;
        CHUNK_SIZE = 1L << LongMappedBigList.CHUNK_SHIFT;
        CHUNK_MASK = LongMappedBigList.CHUNK_SIZE - 1L;
    }
}
