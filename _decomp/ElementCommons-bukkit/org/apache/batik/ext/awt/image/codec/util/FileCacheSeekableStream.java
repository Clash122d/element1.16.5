// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.ext.awt.image.codec.util;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.File;
import java.io.InputStream;

public final class FileCacheSeekableStream extends SeekableStream
{
    private InputStream stream;
    private File cacheFile;
    private RandomAccessFile cache;
    private int bufLen;
    private byte[] buf;
    private long length;
    private long pointer;
    private boolean foundEOF;
    
    public FileCacheSeekableStream(final InputStream stream) throws IOException {
        this.bufLen = 1024;
        this.buf = new byte[this.bufLen];
        this.length = 0L;
        this.pointer = 0L;
        this.foundEOF = false;
        this.stream = stream;
        (this.cacheFile = File.createTempFile("jai-FCSS-", ".tmp")).deleteOnExit();
        this.cache = new RandomAccessFile(this.cacheFile, "rw");
    }
    
    private long readUntil(final long pos) throws IOException {
        if (pos < this.length) {
            return pos;
        }
        if (this.foundEOF) {
            return this.length;
        }
        long len = pos - this.length;
        this.cache.seek(this.length);
        while (len > 0L) {
            final int nbytes = this.stream.read(this.buf, 0, (int)Math.min(len, this.bufLen));
            if (nbytes == -1) {
                this.foundEOF = true;
                return this.length;
            }
            this.cache.setLength(this.cache.length() + nbytes);
            this.cache.write(this.buf, 0, nbytes);
            len -= nbytes;
            this.length += nbytes;
        }
        return pos;
    }
    
    @Override
    public boolean canSeekBackwards() {
        return true;
    }
    
    @Override
    public long getFilePointer() {
        return this.pointer;
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        if (pos < 0L) {
            throw new IOException(PropertyUtil.getString("FileCacheSeekableStream0"));
        }
        this.pointer = pos;
    }
    
    @Override
    public int read() throws IOException {
        final long next = this.pointer + 1L;
        final long pos = this.readUntil(next);
        if (pos >= next) {
            this.cache.seek(this.pointer++);
            return this.cache.read();
        }
        return -1;
    }
    
    @Override
    public int read(final byte[] b, final int off, int len) throws IOException {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || len < 0 || off + len > b.length) {
            throw new IndexOutOfBoundsException();
        }
        if (len == 0) {
            return 0;
        }
        final long pos = this.readUntil(this.pointer + len);
        len = (int)Math.min(len, pos - this.pointer);
        if (len > 0) {
            this.cache.seek(this.pointer);
            this.cache.readFully(b, off, len);
            this.pointer += len;
            return len;
        }
        return -1;
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        this.cache.close();
        this.cacheFile.delete();
    }
}
