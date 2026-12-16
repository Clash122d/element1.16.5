// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.util.Stack;
import java.io.InputStream;

public abstract class SeekableInputStream extends InputStream implements Seekable
{
    long position;
    long flushedPosition;
    boolean closed;
    protected Stack<Long> markedPositions;
    
    public SeekableInputStream() {
        this.markedPositions = new Stack<Long>();
    }
    
    @Override
    public final int read(final byte[] b) throws IOException {
        return this.read(b, 0, (b != null) ? b.length : 1);
    }
    
    @Override
    public final long skip(final long a) throws IOException {
        final long position = this.position;
        final long a2 = position + a;
        if (a2 < this.flushedPosition) {
            throw new IOException("position < flushedPosition");
        }
        final int available = this.available();
        if (available > 0) {
            this.seek(Math.min(a2, position + available));
        }
        else {
            for (int n = (int)Math.max(Math.min(a, 512L), -512L); n > 0 && this.read() >= 0; --n) {}
        }
        return this.position - position;
    }
    
    @Override
    public final void mark(final int n) {
        this.mark();
        try {
            this.flushBefore(Math.max(this.position - n, this.flushedPosition));
        }
        catch (final IOException ex) {}
    }
    
    @Override
    public final boolean markSupported() {
        return true;
    }
    
    @Override
    public final void seek(final long position) throws IOException {
        this.checkOpen();
        if (position < this.flushedPosition) {
            throw new IndexOutOfBoundsException("position < flushedPosition");
        }
        this.seekImpl(position);
        this.position = position;
    }
    
    protected abstract void seekImpl(final long p0) throws IOException;
    
    @Override
    public final void mark() {
        this.markedPositions.push(this.position);
    }
    
    @Override
    public final void reset() throws IOException {
        this.checkOpen();
        if (!this.markedPositions.isEmpty()) {
            final long longValue = this.markedPositions.pop();
            if (longValue < this.flushedPosition) {
                throw new IOException("Previous marked position has been discarded");
            }
            this.seek(longValue);
        }
        else {
            this.seek(0L);
        }
    }
    
    @Override
    public final void flushBefore(final long flushedPosition) throws IOException {
        if (flushedPosition < this.flushedPosition) {
            throw new IndexOutOfBoundsException("position < flushedPosition");
        }
        if (flushedPosition > this.getStreamPosition()) {
            throw new IndexOutOfBoundsException("position > stream position");
        }
        this.checkOpen();
        this.flushBeforeImpl(flushedPosition);
        this.flushedPosition = flushedPosition;
    }
    
    protected abstract void flushBeforeImpl(final long p0) throws IOException;
    
    @Override
    public final void flush() throws IOException {
        this.flushBefore(this.flushedPosition);
    }
    
    @Override
    public final long getFlushedPosition() throws IOException {
        this.checkOpen();
        return this.flushedPosition;
    }
    
    @Override
    public final long getStreamPosition() throws IOException {
        this.checkOpen();
        return this.position;
    }
    
    protected final void checkOpen() throws IOException {
        if (this.closed) {
            throw new IOException("closed");
        }
    }
    
    @Override
    public final void close() throws IOException {
        this.checkOpen();
        this.closed = true;
        this.closeImpl();
    }
    
    protected abstract void closeImpl() throws IOException;
    
    @Override
    protected void finalize() throws Throwable {
        if (!this.closed) {
            try {
                this.close();
            }
            catch (final IOException ex) {}
        }
        super.finalize();
    }
}
