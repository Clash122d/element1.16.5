// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.InputStream;
import java.io.FilterInputStream;

public final class RangeInputStream extends FilterInputStream
{
    private long limit;
    
    public RangeInputStream(final InputStream in, final long n, final long limit) throws IOException {
        super(in);
        this.limit = limit;
        IOUtils.skipFully(in, n);
    }
    
    @Override
    public int read() throws IOException {
        if (this.limit <= 0L) {
            return -1;
        }
        final int read = this.in.read();
        if (read >= 0) {
            --this.limit;
        }
        return read;
    }
    
    @Override
    public int read(final byte[] b, final int off, int len) throws IOException {
        if (this.limit <= 0L) {
            return -1;
        }
        if (len > this.limit) {
            len = (int)this.limit;
        }
        final int read = this.in.read(b, off, len);
        if (read > 0) {
            this.limit -= read;
        }
        return read;
    }
    
    @Override
    public long skip(long skip) throws IOException {
        if (skip > this.limit) {
            skip = (int)this.limit;
        }
        skip = this.in.skip(skip);
        this.limit -= skip;
        return skip;
    }
    
    @Override
    public int available() throws IOException {
        final int available = this.in.available();
        if (available > this.limit) {
            return (int)this.limit;
        }
        return available;
    }
    
    @Override
    public void close() throws IOException {
        this.in.close();
    }
    
    @Override
    public void mark(final int n) {
    }
    
    @Override
    public synchronized void reset() throws IOException {
        throw new IOException("mark/reset not supported");
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
}
