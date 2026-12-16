// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.File;
import java.io.RandomAccessFile;

public final class FileSeekableStream extends SeekableInputStream
{
    final RandomAccessFile mRandomAccess;
    
    public FileSeekableStream(final File file) throws FileNotFoundException {
        this(new RandomAccessFile(file, "r"));
    }
    
    public FileSeekableStream(final RandomAccessFile mRandomAccess) {
        this.mRandomAccess = mRandomAccess;
    }
    
    @Override
    public boolean isCached() {
        return false;
    }
    
    @Override
    public boolean isCachedFile() {
        return false;
    }
    
    @Override
    public boolean isCachedMemory() {
        return false;
    }
    
    @Override
    public int available() throws IOException {
        final long n = this.mRandomAccess.length() - this.position;
        return (n > 2147483647L) ? Integer.MAX_VALUE : ((int)n);
    }
    
    public void closeImpl() throws IOException {
        this.mRandomAccess.close();
    }
    
    @Override
    public int read() throws IOException {
        this.checkOpen();
        final int read = this.mRandomAccess.read();
        if (read >= 0) {
            ++this.position;
        }
        return read;
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        this.checkOpen();
        final int read = this.mRandomAccess.read(b, off, len);
        if (read > 0) {
            this.position += read;
        }
        return read;
    }
    
    @Override
    protected void flushBeforeImpl(final long n) {
    }
    
    @Override
    protected void seekImpl(final long pos) throws IOException {
        this.mRandomAccess.seek(pos);
    }
}
