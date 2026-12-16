// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.util.Stack;
import java.io.OutputStream;

public abstract class SeekableOutputStream extends OutputStream implements Seekable
{
    long position;
    long flushedPosition;
    boolean closed;
    protected Stack<Long> markedPositions;
    
    public SeekableOutputStream() {
        this.markedPositions = new Stack<Long>();
    }
    
    @Override
    public final void write(final byte[] b) throws IOException {
        this.write(b, 0, (b != null) ? b.length : 1);
    }
    
    @Override
    public final void seek(final long position) throws IOException {
        this.checkOpen();
        if (position < this.flushedPosition) {
            throw new IndexOutOfBoundsException("position < flushedPosition!");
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
                throw new IOException("Previous marked position has been discarded!");
            }
            this.seek(longValue);
        }
    }
    
    @Override
    public final void flushBefore(final long flushedPosition) throws IOException {
        if (flushedPosition < this.flushedPosition) {
            throw new IndexOutOfBoundsException("position < flushedPosition!");
        }
        if (flushedPosition > this.getStreamPosition()) {
            throw new IndexOutOfBoundsException("position > getStreamPosition()!");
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
}
