// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.stream;

import java.nio.ByteOrder;
import java.io.IOException;
import java.io.FileNotFoundException;
import com.twelvemonkeys.lang.Validate;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import javax.imageio.stream.ImageInputStreamImpl;

@Deprecated
public final class BufferedFileImageInputStream extends ImageInputStreamImpl
{
    static final int DEFAULT_BUFFER_SIZE = 8192;
    private byte[] buffer;
    private int bufferPos;
    private int bufferLimit;
    private final ByteBuffer integralCache;
    private final byte[] integralCacheArray;
    private RandomAccessFile raf;
    
    public BufferedFileImageInputStream(final File file) throws FileNotFoundException {
        this(new RandomAccessFile(Validate.notNull(file, "file"), "r"));
    }
    
    public BufferedFileImageInputStream(final RandomAccessFile randomAccessFile) {
        this.buffer = new byte[8192];
        this.integralCache = ByteBuffer.allocate(8);
        this.integralCacheArray = this.integralCache.array();
        this.raf = Validate.notNull(randomAccessFile, "raf");
    }
    
    private boolean fillBuffer() throws IOException {
        final int read = this.raf.read(this.buffer, 0, this.buffer.length);
        this.bufferPos = 0;
        this.bufferLimit = Math.max(read, 0);
        return this.bufferLimit > 0;
    }
    
    private boolean bufferEmpty() {
        return this.bufferPos >= this.bufferLimit;
    }
    
    @Override
    public void setByteOrder(final ByteOrder byteOrder) {
        super.setByteOrder(byteOrder);
        this.integralCache.order(byteOrder);
    }
    
    @Override
    public int read() throws IOException {
        this.checkClosed();
        if (this.bufferEmpty() && !this.fillBuffer()) {
            return -1;
        }
        this.bitOffset = 0;
        ++this.streamPos;
        return this.buffer[this.bufferPos++] & 0xFF;
    }
    
    @Override
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        this.checkClosed();
        this.bitOffset = 0;
        if (this.bufferEmpty()) {
            if (n2 >= this.buffer.length) {
                return this.readDirect(array, n, n2);
            }
            if (!this.fillBuffer()) {
                return -1;
            }
        }
        final int buffered = this.readBuffered(array, n, n2);
        if (n2 > buffered) {
            return buffered + Math.max(0, this.readDirect(array, n + buffered, n2 - buffered));
        }
        return buffered;
    }
    
    private int readDirect(final byte[] b, final int off, final int len) throws IOException {
        this.bufferLimit = 0;
        final int read = this.raf.read(b, off, len);
        if (read > 0) {
            this.streamPos += read;
        }
        return read;
    }
    
    private int readBuffered(final byte[] array, final int n, final int b) {
        final int min = Math.min(this.bufferLimit - this.bufferPos, b);
        if (min > 0) {
            System.arraycopy(this.buffer, this.bufferPos, array, n, min);
            this.bufferPos += min;
            this.streamPos += min;
        }
        return min;
    }
    
    @Override
    public long length() {
        try {
            this.checkClosed();
            return this.raf.length();
        }
        catch (final IOException ex) {
            return -1L;
        }
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        this.buffer = null;
        this.raf.close();
        this.raf = null;
    }
    
    @Override
    public short readShort() throws IOException {
        this.readFully(this.integralCacheArray, 0, 2);
        return this.integralCache.getShort(0);
    }
    
    @Override
    public int readInt() throws IOException {
        this.readFully(this.integralCacheArray, 0, 4);
        return this.integralCache.getInt(0);
    }
    
    @Override
    public long readLong() throws IOException {
        this.readFully(this.integralCacheArray, 0, 8);
        return this.integralCache.getLong(0);
    }
    
    @Override
    public void seek(final long n) throws IOException {
        this.checkClosed();
        if (n < this.flushedPos) {
            throw new IndexOutOfBoundsException("position < flushedPos!");
        }
        this.bitOffset = 0;
        if (this.streamPos == n) {
            return;
        }
        final long n2 = this.bufferPos + n - this.streamPos;
        if (n2 >= 0L && n2 < this.bufferLimit) {
            this.bufferPos = (int)n2;
        }
        else {
            this.bufferLimit = 0;
            this.raf.seek(n);
        }
        this.streamPos = n;
    }
}
