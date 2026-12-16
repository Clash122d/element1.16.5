// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.util;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import javax.imageio.stream.ImageInputStream;
import java.io.InputStream;

class IIOInputStreamAdapter extends InputStream
{
    private ImageInputStream input;
    private final boolean hasLength;
    private long left;
    private long markPosition;
    
    public IIOInputStreamAdapter(final ImageInputStream imageInputStream) {
        this(imageInputStream, -1L, false);
    }
    
    public IIOInputStreamAdapter(final ImageInputStream imageInputStream, final long n) {
        this(imageInputStream, n, true);
    }
    
    private IIOInputStreamAdapter(final ImageInputStream input, final long n, final boolean hasLength) {
        Validate.notNull(input, "stream");
        Validate.isTrue(!hasLength || n >= 0L, n, "length < 0: %d");
        this.input = input;
        this.left = n;
        this.hasLength = hasLength;
    }
    
    @Override
    public void close() throws IOException {
        if (this.hasLength) {
            this.input.seek(this.input.getStreamPosition() + this.left);
        }
        this.left = 0L;
        this.input = null;
    }
    
    @Override
    public int available() throws IOException {
        if (this.hasLength) {
            return (this.left > 0L) ? ((int)Math.min(2147483647L, this.left)) : 0;
        }
        return 0;
    }
    
    @Override
    public boolean markSupported() {
        return true;
    }
    
    @Override
    public void mark(final int n) {
        try {
            this.markPosition = this.input.getStreamPosition();
        }
        catch (final IOException cause) {
            throw new IllegalStateException("Could not read stream position: " + cause.getMessage(), cause);
        }
    }
    
    @Override
    public void reset() throws IOException {
        final long n = this.input.getStreamPosition() - this.markPosition;
        this.input.seek(this.markPosition);
        this.left += n;
    }
    
    @Override
    public int read() throws IOException {
        if (this.hasLength && this.left-- <= 0L) {
            this.left = 0L;
            return -1;
        }
        return this.input.read();
    }
    
    @Override
    public final int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        if (this.hasLength && this.left <= 0L) {
            return -1;
        }
        final int read = this.input.read(array, n, (int)this.findMaxLen(n2));
        if (this.hasLength) {
            this.left = ((read < 0) ? 0L : (this.left - read));
        }
        return read;
    }
    
    private long findMaxLen(final long a) {
        if (this.hasLength && this.left < a) {
            return Math.max(this.left, 0L);
        }
        return Math.max(a, 0L);
    }
    
    @Override
    public long skip(final long n) throws IOException {
        final long skipBytes = this.input.skipBytes(this.findMaxLen(n));
        this.left -= skipBytes;
        return skipBytes;
    }
}
