// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.doubles;

import java.util.Arrays;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.DoubleBuffer;

public class DoubleMappedBigList extends AbstractDoubleBigList
{
    public static int LOG2_BYTES;
    @Deprecated
    public static int LOG2_BITS;
    private static int CHUNK_SHIFT;
    public static final long CHUNK_SIZE;
    private static final long CHUNK_MASK;
    private final DoubleBuffer[] buffer;
    private final boolean[] readyToUse;
    private final int n;
    private final long size;
    
    protected DoubleMappedBigList(final DoubleBuffer[] buffer, final long size, final boolean[] readyToUse) {
        this.buffer = buffer;
        this.n = buffer.length;
        this.size = size;
        this.readyToUse = readyToUse;
        for (int i = 0; i < this.n; ++i) {
            if (i < this.n - 1 && buffer[i].capacity() != DoubleMappedBigList.CHUNK_SIZE) {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public static DoubleMappedBigList map(final FileChannel fileChannel) throws IOException {
        return map(fileChannel, ByteOrder.BIG_ENDIAN);
    }
    
    public static DoubleMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder) throws IOException {
        return map(fileChannel, byteOrder, FileChannel.MapMode.READ_ONLY);
    }
    
    public static DoubleMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder, final FileChannel.MapMode mapMode) throws IOException {
        final long size = fileChannel.size() / 8L;
        final int chunks = (int)((size + (DoubleMappedBigList.CHUNK_SIZE - 1L)) / DoubleMappedBigList.CHUNK_SIZE);
        final DoubleBuffer[] buffer = new DoubleBuffer[chunks];
        for (int i = 0; i < chunks; ++i) {
            buffer[i] = fileChannel.map(mapMode, i * DoubleMappedBigList.CHUNK_SIZE * 8L, Math.min(DoubleMappedBigList.CHUNK_SIZE, size - i * DoubleMappedBigList.CHUNK_SIZE) * 8L).order(byteOrder).asDoubleBuffer();
        }
        final boolean[] readyToUse = new boolean[chunks];
        Arrays.fill(readyToUse, true);
        return new DoubleMappedBigList(buffer, size, readyToUse);
    }
    
    private DoubleBuffer DoubleBuffer(final int n) {
        if (this.readyToUse[n]) {
            return this.buffer[n];
        }
        this.readyToUse[n] = true;
        return this.buffer[n] = this.buffer[n].duplicate();
    }
    
    public DoubleMappedBigList copy() {
        return new DoubleMappedBigList(this.buffer.clone(), this.size, new boolean[this.n]);
    }
    
    @Override
    public double getDouble(final long index) {
        return this.DoubleBuffer((int)(index >>> DoubleMappedBigList.CHUNK_SHIFT)).get((int)(index & DoubleMappedBigList.CHUNK_MASK));
    }
    
    @Override
    public void getElements(final long from, final double[] a, int offset, int length) {
        int chunk = (int)(from >>> DoubleMappedBigList.CHUNK_SHIFT);
        int displ = (int)(from & DoubleMappedBigList.CHUNK_MASK);
        while (length > 0) {
            final DoubleBuffer b = this.DoubleBuffer(chunk);
            final int l = Math.min(b.capacity() - displ, length);
            if (l == 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
            b.position();
            b.get(a, offset, l);
            if ((displ += l) == DoubleMappedBigList.CHUNK_SIZE) {
                displ = 0;
                ++chunk;
            }
            offset += l;
            length -= l;
        }
    }
    
    @Override
    public double set(final long index, final double value) {
        final DoubleBuffer b = this.DoubleBuffer((int)(index >>> DoubleMappedBigList.CHUNK_SHIFT));
        final int i = (int)(index & DoubleMappedBigList.CHUNK_MASK);
        final double previousValue = b.get(i);
        b.put(i, value);
        return previousValue;
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    static {
        DoubleMappedBigList.LOG2_BYTES = 63 - Long.numberOfLeadingZeros(8L);
        DoubleMappedBigList.LOG2_BITS = 63 - Long.numberOfLeadingZeros(8L);
        DoubleMappedBigList.CHUNK_SHIFT = 30 - DoubleMappedBigList.LOG2_BYTES;
        CHUNK_SIZE = 1L << DoubleMappedBigList.CHUNK_SHIFT;
        CHUNK_MASK = DoubleMappedBigList.CHUNK_SIZE - 1L;
    }
}
