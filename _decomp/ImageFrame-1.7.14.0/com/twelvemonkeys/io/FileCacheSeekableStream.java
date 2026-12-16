// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.RandomAccessFile;
import java.io.FileNotFoundException;
import com.twelvemonkeys.lang.Validate;
import java.io.IOException;
import java.io.File;
import java.io.InputStream;

public final class FileCacheSeekableStream extends AbstractCachedSeekableStream
{
    private byte[] buffer;
    
    public FileCacheSeekableStream(final InputStream inputStream) throws IOException {
        this(inputStream, "iocache", null);
    }
    
    public FileCacheSeekableStream(final InputStream inputStream, final String s) throws IOException {
        this(inputStream, s, null);
    }
    
    public FileCacheSeekableStream(final InputStream inputStream, final String s, final File file) throws IOException {
        this(Validate.notNull(inputStream, "stream"), createTempFile(s, file));
    }
    
    static File createTempFile(final String prefix, final File directory) throws IOException {
        Validate.notNull(prefix, "tempBaseName");
        final File tempFile = File.createTempFile(prefix, null, directory);
        tempFile.deleteOnExit();
        return tempFile;
    }
    
    FileCacheSeekableStream(final InputStream inputStream, final File file) throws FileNotFoundException {
        super(inputStream, new FileCache(file));
        this.buffer = new byte[1024];
    }
    
    @Override
    public final boolean isCachedMemory() {
        return false;
    }
    
    @Override
    public final boolean isCachedFile() {
        return true;
    }
    
    @Override
    protected void closeImpl() throws IOException {
        super.closeImpl();
        this.buffer = null;
    }
    
    @Override
    public int read() throws IOException {
        this.checkOpen();
        int n;
        if (this.position == this.streamPosition) {
            n = this.readAhead(this.buffer, 0, this.buffer.length);
            if (n >= 0) {
                n = (this.buffer[0] & 0xFF);
            }
        }
        else {
            this.syncPosition();
            n = this.getCache().read();
        }
        if (n != -1) {
            ++this.position;
        }
        return n;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        this.checkOpen();
        int n3;
        if (this.position == this.streamPosition) {
            n3 = this.readAhead(array, n, n2);
        }
        else {
            this.syncPosition();
            n3 = this.getCache().read(array, n, (int)Math.min(n2, this.streamPosition - this.position));
        }
        if (n3 > 0) {
            this.position += n3;
        }
        return n3;
    }
    
    private int readAhead(final byte[] b, final int off, final int len) throws IOException {
        final int read = this.stream.read(b, off, len);
        if (read > 0) {
            this.streamPosition += read;
            this.getCache().write(b, off, read);
        }
        return read;
    }
    
    static final class FileCache extends StreamCache
    {
        private RandomAccessFile cacheFile;
        
        public FileCache(final File file) throws FileNotFoundException {
            Validate.notNull(file, "file");
            this.cacheFile = new RandomAccessFile(file, "rw");
        }
        
        public void write(final int b) throws IOException {
            this.cacheFile.write(b);
        }
        
        public void write(final byte[] b, final int off, final int len) throws IOException {
            this.cacheFile.write(b, off, len);
        }
        
        public int read() throws IOException {
            return this.cacheFile.read();
        }
        
        public int read(final byte[] b, final int off, final int len) throws IOException {
            return this.cacheFile.read(b, off, len);
        }
        
        public void seek(final long pos) throws IOException {
            this.cacheFile.seek(pos);
        }
        
        public long getPosition() throws IOException {
            return this.cacheFile.getFilePointer();
        }
        
        @Override
        void close() throws IOException {
            this.cacheFile.close();
        }
    }
}
