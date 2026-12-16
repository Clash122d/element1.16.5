// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.util;

import java.io.IOException;
import java.io.InputStream;

public class ForwardSeekableStream extends SeekableStream
{
    private InputStream src;
    long pointer;
    
    public ForwardSeekableStream(final InputStream src) {
        this.pointer = 0L;
        this.src = src;
    }
    
    @Override
    public final int read() throws IOException {
        final int result = this.src.read();
        if (result != -1) {
            ++this.pointer;
        }
        return result;
    }
    
    @Override
    public final int read(final byte[] b, final int off, final int len) throws IOException {
        final int result = this.src.read(b, off, len);
        if (result != -1) {
            this.pointer += result;
        }
        return result;
    }
    
    @Override
    public final long skip(final long n) throws IOException {
        final long skipped = this.src.skip(n);
        this.pointer += skipped;
        return skipped;
    }
    
    @Override
    public final int available() throws IOException {
        return this.src.available();
    }
    
    @Override
    public final void close() throws IOException {
        this.src.close();
    }
    
    @Override
    public final synchronized void mark(final int readLimit) {
        this.markPos = this.pointer;
        this.src.mark(readLimit);
    }
    
    @Override
    public final synchronized void reset() throws IOException {
        if (this.markPos != -1L) {
            this.pointer = this.markPos;
        }
        this.src.reset();
    }
    
    @Override
    public boolean markSupported() {
        return this.src.markSupported();
    }
    
    @Override
    public final boolean canSeekBackwards() {
        return false;
    }
    
    @Override
    public final long getFilePointer() {
        return this.pointer;
    }
    
    @Override
    public final void seek(final long pos) throws IOException {
        while (pos - this.pointer > 0L) {
            this.pointer += this.src.skip(pos - this.pointer);
        }
    }
}
