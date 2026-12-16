// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io.enc;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.io.FilterInputStream;

public final class DecoderStream extends FilterInputStream
{
    private final ByteBuffer buffer;
    private final Decoder decoder;
    
    public DecoderStream(final InputStream inputStream, final Decoder decoder) {
        this(inputStream, decoder, 1024);
    }
    
    public DecoderStream(final InputStream in, final Decoder decoder, final int capacity) {
        super(in);
        this.decoder = decoder;
        (this.buffer = ByteBuffer.allocate(capacity)).flip();
    }
    
    @Override
    public int available() throws IOException {
        return this.buffer.remaining();
    }
    
    @Override
    public int read() throws IOException {
        if (!this.buffer.hasRemaining() && this.fill() < 0) {
            return -1;
        }
        return this.buffer.get() & 0xFF;
    }
    
    @Override
    public int read(final byte[] dst, final int i, final int j) throws IOException {
        if (dst == null) {
            throw new NullPointerException();
        }
        if (i < 0 || i > dst.length || j < 0 || i + j > dst.length || i + j < 0) {
            throw new IndexOutOfBoundsException("bytes.length=" + dst.length + " offset=" + i + " length=" + j);
        }
        if (j == 0) {
            return 0;
        }
        if (!this.buffer.hasRemaining() && this.fill() < 0) {
            return -1;
        }
        int n = 0;
        int offset = i;
        while (j > n && (this.buffer.hasRemaining() || this.fill() >= 0)) {
            final int min = Math.min(j - n, this.buffer.remaining());
            this.buffer.get(dst, offset, min);
            offset += min;
            n += min;
        }
        return n;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        if (!this.buffer.hasRemaining() && this.fill() < 0) {
            return 0L;
        }
        long n2;
        int n3;
        for (n2 = 0L; n2 < n && (this.buffer.hasRemaining() || this.fill() >= 0); n2 += n3) {
            n3 = (int)Math.min(n - n2, this.buffer.remaining());
            this.buffer.position();
        }
        return n2;
    }
    
    private int fill() throws IOException {
        this.buffer.clear();
        final int decode = this.decoder.decode(this.in, this.buffer);
        if (decode > this.buffer.capacity()) {
            throw new AssertionError((Object)String.format("Decode beyond buffer (%d): %d (using %s decoder)", this.buffer.capacity(), decode, this.decoder.getClass().getName()));
        }
        this.buffer.flip();
        if (decode == 0) {
            return -1;
        }
        return decode;
    }
}
