// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.util.Arrays;
import java.io.IOException;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.CharBuffer;

public class CharMappedBigList extends AbstractCharBigList
{
    public static int LOG2_BYTES;
    @Deprecated
    public static int LOG2_BITS;
    private static int CHUNK_SHIFT;
    public static final long CHUNK_SIZE;
    private static final long CHUNK_MASK;
    private final CharBuffer[] buffer;
    private final boolean[] readyToUse;
    private final int n;
    private final long size;
    
    protected CharMappedBigList(final CharBuffer[] buffer, final long size, final boolean[] readyToUse) {
        this.buffer = buffer;
        this.n = buffer.length;
        this.size = size;
        this.readyToUse = readyToUse;
        for (int i = 0; i < this.n; ++i) {
            if (i < this.n - 1 && buffer[i].capacity() != CharMappedBigList.CHUNK_SIZE) {
                throw new IllegalArgumentException();
            }
        }
    }
    
    public static CharMappedBigList map(final FileChannel fileChannel) throws IOException {
        return map(fileChannel, ByteOrder.BIG_ENDIAN);
    }
    
    public static CharMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder) throws IOException {
        return map(fileChannel, byteOrder, FileChannel.MapMode.READ_ONLY);
    }
    
    public static CharMappedBigList map(final FileChannel fileChannel, final ByteOrder byteOrder, final FileChannel.MapMode mapMode) throws IOException {
        final long size = fileChannel.size() / 2L;
        final int chunks = (int)((size + (CharMappedBigList.CHUNK_SIZE - 1L)) / CharMappedBigList.CHUNK_SIZE);
        final CharBuffer[] buffer = new CharBuffer[chunks];
        for (int i = 0; i < chunks; ++i) {
            buffer[i] = fileChannel.map(mapMode, i * CharMappedBigList.CHUNK_SIZE * 2L, Math.min(CharMappedBigList.CHUNK_SIZE, size - i * CharMappedBigList.CHUNK_SIZE) * 2L).order(byteOrder).asCharBuffer();
        }
        final boolean[] readyToUse = new boolean[chunks];
        Arrays.fill(readyToUse, true);
        return new CharMappedBigList(buffer, size, readyToUse);
    }
    
    private CharBuffer CharBuffer(final int n) {
        if (this.readyToUse[n]) {
            return this.buffer[n];
        }
        this.readyToUse[n] = true;
        return this.buffer[n] = this.buffer[n].duplicate();
    }
    
    public CharMappedBigList copy() {
        return new CharMappedBigList(this.buffer.clone(), this.size, new boolean[this.n]);
    }
    
    @Override
    public char getChar(final long index) {
        return this.CharBuffer((int)(index >>> CharMappedBigList.CHUNK_SHIFT)).get((int)(index & CharMappedBigList.CHUNK_MASK));
    }
    
    @Override
    public void getElements(final long from, final char[] a, int offset, int length) {
        int chunk = (int)(from >>> CharMappedBigList.CHUNK_SHIFT);
        int displ = (int)(from & CharMappedBigList.CHUNK_MASK);
        while (length > 0) {
            final CharBuffer b = this.CharBuffer(chunk);
            final int l = Math.min(b.capacity() - displ, length);
            if (l == 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
            b.position();
            b.get(a, offset, l);
            if ((displ += l) == CharMappedBigList.CHUNK_SIZE) {
                displ = 0;
                ++chunk;
            }
            offset += l;
            length -= l;
        }
    }
    
    @Override
    public char set(final long index, final char value) {
        final CharBuffer b = this.CharBuffer((int)(index >>> CharMappedBigList.CHUNK_SHIFT));
        final int i = (int)(index & CharMappedBigList.CHUNK_MASK);
        final char previousValue = b.get(i);
        b.put(i, value);
        return previousValue;
    }
    
    @Override
    public long size64() {
        return this.size;
    }
    
    static {
        CharMappedBigList.LOG2_BYTES = 63 - Long.numberOfLeadingZeros(2L);
        CharMappedBigList.LOG2_BITS = 63 - Long.numberOfLeadingZeros(2L);
        CharMappedBigList.CHUNK_SHIFT = 30 - CharMappedBigList.LOG2_BYTES;
        CHUNK_SIZE = 1L << CharMappedBigList.CHUNK_SHIFT;
        CHUNK_MASK = CharMappedBigList.CHUNK_SIZE - 1L;
    }
}
