// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class BufferRecycler implements RecyclerPool.WithPool<BufferRecycler>
{
    public static final int BYTE_READ_IO_BUFFER = 0;
    public static final int BYTE_WRITE_ENCODING_BUFFER = 1;
    public static final int BYTE_WRITE_CONCAT_BUFFER = 2;
    public static final int BYTE_BASE64_CODEC_BUFFER = 3;
    public static final int CHAR_TOKEN_BUFFER = 0;
    public static final int CHAR_CONCAT_BUFFER = 1;
    public static final int CHAR_TEXT_BUFFER = 2;
    public static final int CHAR_NAME_COPY_BUFFER = 3;
    private static final int[] BYTE_BUFFER_LENGTHS;
    private static final int[] CHAR_BUFFER_LENGTHS;
    protected final AtomicReferenceArray<byte[]> _byteBuffers;
    protected final AtomicReferenceArray<char[]> _charBuffers;
    private RecyclerPool<BufferRecycler> _pool;
    
    public BufferRecycler() {
        this(4, 4);
    }
    
    protected BufferRecycler(final int bbCount, final int cbCount) {
        this._byteBuffers = new AtomicReferenceArray<byte[]>(bbCount);
        this._charBuffers = new AtomicReferenceArray<char[]>(cbCount);
    }
    
    public boolean isLinkedWithPool() {
        return this._pool != null;
    }
    
    public final byte[] allocByteBuffer(final int ix) {
        return this.allocByteBuffer(ix, 0);
    }
    
    public byte[] allocByteBuffer(final int ix, int minSize) {
        final int DEF_SIZE = this.byteBufferLength(ix);
        if (minSize < DEF_SIZE) {
            minSize = DEF_SIZE;
        }
        byte[] buffer = this._byteBuffers.getAndSet(ix, null);
        if (buffer == null || buffer.length < minSize) {
            buffer = this.balloc(minSize);
        }
        return buffer;
    }
    
    public void releaseByteBuffer(final int ix, final byte[] buffer) {
        final byte[] oldBuffer = this._byteBuffers.get(ix);
        if (oldBuffer == null || buffer.length > oldBuffer.length) {
            this._byteBuffers.set(ix, buffer);
        }
    }
    
    public final char[] allocCharBuffer(final int ix) {
        return this.allocCharBuffer(ix, 0);
    }
    
    public char[] allocCharBuffer(final int ix, int minSize) {
        final int DEF_SIZE = this.charBufferLength(ix);
        if (minSize < DEF_SIZE) {
            minSize = DEF_SIZE;
        }
        char[] buffer = this._charBuffers.getAndSet(ix, null);
        if (buffer == null || buffer.length < minSize) {
            buffer = this.calloc(minSize);
        }
        return buffer;
    }
    
    public void releaseCharBuffer(final int ix, final char[] buffer) {
        final char[] oldBuffer = this._charBuffers.get(ix);
        if (oldBuffer == null || buffer.length > oldBuffer.length) {
            this._charBuffers.set(ix, buffer);
        }
    }
    
    protected int byteBufferLength(final int ix) {
        return BufferRecycler.BYTE_BUFFER_LENGTHS[ix];
    }
    
    protected int charBufferLength(final int ix) {
        return BufferRecycler.CHAR_BUFFER_LENGTHS[ix];
    }
    
    protected byte[] balloc(final int size) {
        return new byte[size];
    }
    
    protected char[] calloc(final int size) {
        return new char[size];
    }
    
    @Override
    public BufferRecycler withPool(final RecyclerPool<BufferRecycler> pool) {
        if (this._pool != null) {
            throw new IllegalStateException("BufferRecycler already linked to pool: " + pool);
        }
        this._pool = Objects.requireNonNull(pool);
        return this;
    }
    
    @Override
    public void releaseToPool() {
        if (this._pool != null) {
            final RecyclerPool<BufferRecycler> tmpPool = this._pool;
            this._pool = null;
            tmpPool.releasePooled(this);
        }
    }
    
    static {
        BYTE_BUFFER_LENGTHS = new int[] { 8000, 8000, 2000, 2000 };
        CHAR_BUFFER_LENGTHS = new int[] { 4000, 4000, 200, 200 };
    }
    
    public interface Gettable
    {
        BufferRecycler bufferRecycler();
    }
}
