// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import java.io.InputStream;
import javax.imageio.stream.ImageInputStreamImpl;

public final class DirectImageInputStream extends ImageInputStreamImpl
{
    private final InputStream stream;
    private final long length;
    
    public DirectImageInputStream(final InputStream inputStream) {
        this(inputStream, -1L);
    }
    
    public DirectImageInputStream(final InputStream inputStream, final long l) {
        this.stream = Validate.notNull(inputStream, "stream");
        this.length = Validate.isTrue(l >= 0L || l == -1L, l, "negative length: %d");
    }
    
    @Override
    public int read() throws IOException {
        this.bitOffset = 0;
        ++this.streamPos;
        return this.stream.read();
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        this.bitOffset = 0;
        final int read = this.stream.read(b, off, len);
        if (read > 0) {
            this.streamPos += read;
        }
        return read;
    }
    
    @Override
    public void seek(final long n) throws IOException {
        this.checkClosed();
        if (n < this.streamPos) {
            throw new IndexOutOfBoundsException("pos < flushedPos");
        }
        this.bitOffset = 0;
        while (this.streamPos < n) {
            final long skip = this.stream.skip(n - this.streamPos);
            if (skip <= 0L) {
                break;
            }
            this.streamPos += skip;
        }
    }
    
    @Override
    public long getFlushedPosition() {
        return this.streamPos;
    }
    
    @Override
    public long length() {
        return this.length;
    }
    
    @Override
    public int readBit() throws IOException {
        throw new UnsupportedOperationException("Bit reading not supported");
    }
    
    @Override
    public long readBits(final int n) throws IOException {
        throw new UnsupportedOperationException("Bit reading not supported");
    }
    
    @Override
    public void close() throws IOException {
        this.stream.close();
        super.close();
    }
}
