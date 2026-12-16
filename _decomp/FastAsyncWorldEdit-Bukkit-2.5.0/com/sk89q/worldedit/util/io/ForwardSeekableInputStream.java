// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io;

import java.io.IOException;
import java.io.InputStream;

public class ForwardSeekableInputStream extends InputStream
{
    protected InputStream parent;
    protected long position;
    
    public ForwardSeekableInputStream(final InputStream parent) {
        this.position = 0L;
        this.parent = parent;
    }
    
    @Override
    public int read() throws IOException {
        final int ret = this.parent.read();
        ++this.position;
        return ret;
    }
    
    @Override
    public int available() throws IOException {
        return this.parent.available();
    }
    
    @Override
    public void close() throws IOException {
        this.parent.close();
    }
    
    @Override
    public synchronized void mark(final int readlimit) {
        this.parent.mark(readlimit);
    }
    
    @Override
    public boolean markSupported() {
        return this.parent.markSupported();
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        final int read = super.read(b, off, len);
        this.position += read;
        return read;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        final int read = this.parent.read(b);
        this.position += read;
        return read;
    }
    
    @Override
    public synchronized void reset() throws IOException {
        this.parent.reset();
    }
    
    @Override
    public long skip(final long n) throws IOException {
        final long skipped = this.parent.skip(n);
        this.position += skipped;
        return skipped;
    }
    
    public void seek(final long n) throws IOException {
        final long diff = n - this.position;
        if (diff < 0L) {
            throw new IOException("Can't seek backwards");
        }
        if (diff == 0L) {
            return;
        }
        if (this.skip(diff) < diff) {
            throw new IOException("Failed to seek " + diff + " bytes");
        }
    }
}
