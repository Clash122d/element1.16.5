// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.util.Arrays;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.ByteBuffer;

public class ByteMappedBigList extends AbstractByteBigList
{
    public static int LOG2_BYTES;
    @Deprecated
    public static int LOG2_BITS;
    private static int CHUNK_SHIFT;
    public static final long CHUNK_SIZE;
    private static final long CHUNK_MASK;
    private final ByteBuffer[] buffer;
    private final boolean[] readyToUse;
    private final int n;
    private final long size;
    
    protected ByteMappedBigList(final ByteBuffer[] buffer, final long size, final boolean[] readyToUse) {
        this.buffer = buffer;
        this.n = buffer.length;
        this.size = size;
        this.readyToUse = readyToUse;
        for (int i = 0; i < this.n; ++i) {
            if (i < this.n - 1 && buffer[i].capacity() != ByteMappedBigList.CHUNK_SIZE) {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public static ByteMappedBigList map(final FileChannel fileChannel) throws IOException {
        return map(fileChannel, ByteOrder.BIG_ENDIAN);
    }
    
    public static ByteMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder) throws IOException {
        return map(fileChannel, byteOrder, FileChannel.MapMode.READ_ONLY);
    }
    
    public static ByteMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder, final FileChannel.MapMode mapMode) throws IOException {
        final long size = fileChannel.size() / 1L;
        final int chunks = (int)((size + (ByteMappedBigList.CHUNK_SIZE - 1L)) / ByteMappedBigList.CHUNK_SIZE);
        final ByteBuffer[] buffer = new ByteBuffer[chunks];
        for (int i = 0; i < chunks; ++i) {
            buffer[i] = fileChannel.map(mapMode, i * ByteMappedBigList.CHUNK_SIZE * 1L, Math.min(ByteMappedBigList.CHUNK_SIZE, size - i * ByteMappedBigList.CHUNK_SIZE) * 1L);
        }
        final boolean[] readyToUse = new boolean[chunks];
        Arrays.fill(readyToUse, true);
        return new ByteMappedBigList(buffer, size, readyToUse);
    }
    
    private ByteBuffer ByteBuffer(final int n) {
        if (this.readyToUse[n]) {
            return this.buffer[n];
        }
        this.readyToUse[n] = true;
        return this.buffer[n] = this.buffer[n].duplicate();
    }
    
    public ByteMappedBigList copy() {
        return new ByteMappedBigList(this.buffer.clone(), this.size, new boolean[this.n]);
    }
    
    @Override
    public byte getByte(final long index) {
        return this.ByteBuffer((int)(index >>> ByteMappedBigList.CHUNK_SHIFT)).get((int)(index & ByteMappedBigList.CHUNK_MASK));
    }
    
    @Override
    public void getElements(final long from, final byte[] a, int offset, int length) {
        int chunk = (int)(from >>> ByteMappedBigList.CHUNK_SHIFT);
        int displ = (int)(from & ByteMappedBigList.CHUNK_MASK);
        while (length > 0) {
            final ByteBuffer b = this.ByteBuffer(chunk);
            final int l = Math.min(b.capacity() - displ, length);
            if (l == 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
            b.position();
            b.get(a, offset, l);
            if ((displ += l) == ByteMappedBigList.CHUNK_SIZE) {
                displ = 0;
                ++chunk;
            }
            offset += l;
            length -= l;
        }
    }
    
    @Override
    public byte set(final long index, final byte value) {
        final ByteBuffer b = this.ByteBuffer((int)(index >>> ByteMappedBigList.CHUNK_SHIFT));
        final int i = (int)(index & ByteMappedBigList.CHUNK_MASK);
        final byte previousValue = b.get(i);
        b.put(i, value);
        return previousValue;
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    static {
        ByteMappedBigList.LOG2_BYTES = 63 - Long.numberOfLeadingZeros(1L);
        ByteMappedBigList.LOG2_BITS = 63 - Long.numberOfLeadingZeros(1L);
        ByteMappedBigList.CHUNK_SHIFT = 30 - ByteMappedBigList.LOG2_BYTES;
        CHUNK_SIZE = 1L << ByteMappedBigList.CHUNK_SHIFT;
        CHUNK_MASK = ByteMappedBigList.CHUNK_SIZE - 1L;
    }
}
