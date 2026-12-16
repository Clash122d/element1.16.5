// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import com.twelvemonkeys.lang.Validate;
import java.io.InputStream;

abstract class AbstractCachedSeekableStream extends SeekableInputStream
{
    protected final InputStream stream;
    protected long streamPosition;
    private StreamCache cache;
    
    protected AbstractCachedSeekableStream(final InputStream stream, final StreamCache cache) {
        Validate.notNull(stream, "stream");
        Validate.notNull(cache, "cache");
        this.stream = stream;
        this.cache = cache;
    }
    
    protected final StreamCache getCache() {
        return this.cache;
    }
    
    @Override
    public int available() throws IOException {
        final long n = this.streamPosition - this.position + this.stream.available();
        return (n > 2147483647L) ? Integer.MAX_VALUE : ((int)n);
    }
    
    @Override
    public int read() throws IOException {
        this.checkOpen();
        int n;
        if (this.position == this.streamPosition) {
            n = this.stream.read();
            if (n >= 0) {
                ++this.streamPosition;
                this.cache.write(n);
            }
        }
        else {
            this.syncPosition();
            n = this.cache.read();
        }
        if (n != -1) {
            ++this.position;
        }
        return n;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        this.checkOpen();
        int n;
        if (this.position == this.streamPosition) {
            n = this.stream.read(b, off, len);
            if (n > 0) {
                this.streamPosition += n;
                this.cache.write(b, off, n);
            }
        }
        else {
            this.syncPosition();
            n = this.cache.read(b, off, len);
        }
        if (n > 0) {
            this.position += n;
        }
        return n;
    }
    
    protected final void syncPosition() throws IOException {
        if (this.cache.getPosition() != this.position) {
            this.cache.seek(this.position);
        }
    }
    
    @Override
    public final boolean isCached() {
        return true;
    }
    
    @Override
    public abstract boolean isCachedMemory();
    
    @Override
    public abstract boolean isCachedFile();
    
    @Override
    protected void seekImpl(final long n) throws IOException {
        if (this.streamPosition < n) {
            if (this.cache.getPosition() != this.streamPosition) {
                this.cache.seek(this.streamPosition);
            }
            long n2 = n - this.streamPosition;
            final byte[] b = new byte[(n2 > 1024L) ? 1024 : ((int)n2)];
            while (n2 > 0L) {
                final int read = this.stream.read(b, 0, (b.length < n2) ? b.length : ((int)n2));
                if (read > 0) {
                    this.cache.write(b, 0, read);
                    this.streamPosition += read;
                    n2 -= read;
                }
                else {
                    if (read < 0) {
                        break;
                    }
                    continue;
                }
            }
        }
        else {
            this.cache.seek(n);
        }
    }
    
    @Override
    protected void flushBeforeImpl(final long n) {
        this.cache.flush(n);
    }
    
    @Override
    protected void closeImpl() throws IOException {
        this.cache.close();
        this.cache = null;
        this.stream.close();
    }
    
    abstract static class StreamCache
    {
        abstract void write(final int p0) throws IOException;
        
        void write(final byte[] array, final int n, final int n2) throws IOException {
            for (int i = 0; i < n2; ++i) {
                this.write(array[n + i]);
            }
        }
        
        abstract int read() throws IOException;
        
        int read(final byte[] array, final int n, final int n2) throws IOException {
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                final int read = this.read();
                if (read < 0) {
                    break;
                }
                array[n + i] = (byte)read;
                ++n3;
            }
            return n3;
        }
        
        abstract void seek(final long p0) throws IOException;
        
        void flush(final long n) {
        }
        
        abstract long getPosition() throws IOException;
        
        abstract void close() throws IOException;
    }
}
