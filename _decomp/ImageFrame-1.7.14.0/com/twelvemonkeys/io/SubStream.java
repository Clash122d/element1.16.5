// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import java.io.InputStream;
import java.io.FilterInputStream;

public final class SubStream extends FilterInputStream
{
    private long bytesLeft;
    private int markLimit;
    
    public SubStream(final InputStream inputStream, final long l) {
        super(Validate.notNull(inputStream, "stream"));
        this.bytesLeft = Validate.isTrue(l >= 0L, l, "length < 0: %s");
    }
    
    @Override
    public void close() throws IOException {
        while (this.bytesLeft > 0L && (this.skip(this.bytesLeft) > 0L || this.read() >= 0)) {}
    }
    
    @Override
    public int available() throws IOException {
        return (int)this.findMaxLen(super.available());
    }
    
    @Override
    public void mark(final int n) {
        super.mark(n);
        this.markLimit = n;
    }
    
    @Override
    public void reset() throws IOException {
        super.reset();
        this.bytesLeft += this.markLimit;
    }
    
    @Override
    public int read() throws IOException {
        if (this.bytesLeft-- <= 0L) {
            return -1;
        }
        return super.read();
    }
    
    @Override
    public int read(final byte[] array) throws IOException {
        return this.read(array, 0, array.length);
    }
    
    @Override
    public int read(final byte[] b, final int off, final int n) throws IOException {
        if (this.bytesLeft <= 0L) {
            return -1;
        }
        final int read = super.read(b, off, (int)this.findMaxLen(n));
        this.bytesLeft = ((read < 0) ? 0L : (this.bytesLeft - read));
        return read;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        final long skip = super.skip(this.findMaxLen(n));
        this.bytesLeft -= skip;
        return skip;
    }
    
    private long findMaxLen(final long n) {
        return (this.bytesLeft < n) ? Math.max(this.bytesLeft, 0L) : n;
    }
}
