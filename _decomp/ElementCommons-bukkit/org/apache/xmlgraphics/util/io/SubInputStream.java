// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.FilterInputStream;

public class SubInputStream extends FilterInputStream
{
    private long bytesToRead;
    private boolean closeUnderlying;
    
    public SubInputStream(final InputStream in, final long maxLen, final boolean closeUnderlying) {
        super(in);
        this.bytesToRead = maxLen;
        this.closeUnderlying = closeUnderlying;
    }
    
    public SubInputStream(final InputStream in, final long maxLen) {
        this(in, maxLen, false);
    }
    
    @Override
    public int read() throws IOException {
        if (this.bytesToRead <= 0L) {
            return -1;
        }
        final int result = super.read();
        if (result >= 0) {
            --this.bytesToRead;
            return result;
        }
        return -1;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        if (this.bytesToRead == 0L) {
            return -1;
        }
        final int effRead = (int)Math.min(this.bytesToRead, len);
        final int result = super.read(b, off, effRead);
        if (result >= 0) {
            this.bytesToRead -= result;
        }
        return result;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        final long effRead = Math.min(this.bytesToRead, n);
        final long result = super.skip(effRead);
        this.bytesToRead -= result;
        return result;
    }
    
    @Override
    public void close() throws IOException {
        this.bytesToRead = 0L;
        if (this.closeUnderlying) {
            super.close();
        }
    }
}
