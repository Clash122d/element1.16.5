// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.util.IOUtils;
import java.io.Reader;

public final class RangeReader extends Reader
{
    private final Reader r;
    private long limit;
    
    public RangeReader(final Reader r, final long n, final long limit) throws IOException {
        this.r = r;
        this.limit = limit;
        IOUtils.skipFully(r, n);
    }
    
    @Override
    public int read() throws IOException {
        if (this.limit <= 0L) {
            return -1;
        }
        final int read = this.r.read();
        if (read >= 0) {
            --this.limit;
        }
        return read;
    }
    
    @Override
    public int read(final char[] array, final int n, int n2) throws IOException {
        if (this.limit <= 0L) {
            return -1;
        }
        if (n2 > this.limit) {
            n2 = (int)this.limit;
        }
        final int read = this.r.read(array, n, n2);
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
        skip = this.r.skip(skip);
        this.limit -= skip;
        return skip;
    }
    
    @Override
    public boolean ready() throws IOException {
        return this.limit > 0L && this.r.ready();
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public void mark(final int n) throws IOException {
        throw new IOException("mark() not supported");
    }
    
    @Override
    public void reset() throws IOException {
        throw new IOException("reset() not supported");
    }
    
    @Override
    public void close() throws IOException {
        this.r.close();
    }
}
