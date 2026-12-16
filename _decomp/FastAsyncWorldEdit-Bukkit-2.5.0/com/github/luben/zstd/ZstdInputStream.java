// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.io.FilterInputStream;

public class ZstdInputStream extends FilterInputStream
{
    private final long stream;
    private long dstPos;
    private long srcPos;
    private long srcSize;
    private boolean needRead;
    private boolean finalize;
    private final BufferPool bufferPool;
    private final ByteBuffer srcByteBuffer;
    private final byte[] src;
    private static final int srcBuffSize;
    private boolean isContinuous;
    private boolean frameFinished;
    private boolean isClosed;
    
    private static native long recommendedDInSize();
    
    private static native long recommendedDOutSize();
    
    private static native long createDStream();
    
    private static native int freeDStream(final long p0);
    
    private native int initDStream(final long p0);
    
    private native int decompressStream(final long p0, final byte[] p1, final int p2, final byte[] p3, final int p4);
    
    public ZstdInputStream(final InputStream inputStream) throws IOException {
        this(inputStream, NoPool.INSTANCE);
    }
    
    public ZstdInputStream(final InputStream in, final BufferPool bufferPool) throws IOException {
        super(in);
        this.dstPos = 0L;
        this.srcPos = 0L;
        this.srcSize = 0L;
        this.needRead = true;
        this.finalize = true;
        this.isContinuous = false;
        this.frameFinished = true;
        this.isClosed = false;
        this.bufferPool = bufferPool;
        this.srcByteBuffer = bufferPool.get(ZstdInputStream.srcBuffSize);
        if (this.srcByteBuffer == null) {
            throw new IOException("Cannot get ByteBuffer of size " + ZstdInputStream.srcBuffSize + " from the BufferPool");
        }
        this.src = Zstd.extractArray(this.srcByteBuffer);
        synchronized (this) {
            this.initDStream(this.stream = createDStream());
        }
    }
    
    public synchronized ZstdInputStream setContinuous(final boolean isContinuous) {
        this.isContinuous = isContinuous;
        return this;
    }
    
    public synchronized boolean getContinuous() {
        return this.isContinuous;
    }
    
    public void setFinalize(final boolean finalize) {
        this.finalize = finalize;
    }
    
    public synchronized ZstdInputStream setDict(final byte[] array) throws IOException {
        final int loadDictDecompress = Zstd.loadDictDecompress(this.stream, array, array.length);
        if (Zstd.isError(loadDictDecompress)) {
            throw new IOException("Decompression error: " + Zstd.getErrorName(loadDictDecompress));
        }
        return this;
    }
    
    public synchronized ZstdInputStream setDict(final ZstdDictDecompress zstdDictDecompress) throws IOException {
        zstdDictDecompress.acquireSharedLock();
        try {
            final int loadFastDictDecompress = Zstd.loadFastDictDecompress(this.stream, zstdDictDecompress);
            if (Zstd.isError(loadFastDictDecompress)) {
                throw new IOException("Decompression error: " + Zstd.getErrorName(loadFastDictDecompress));
            }
        }
        finally {
            zstdDictDecompress.releaseSharedLock();
        }
        return this;
    }
    
    @Override
    public synchronized int read(final byte[] array, final int i, final int j) throws IOException {
        if (i < 0 || j > array.length - i) {
            throw new IndexOutOfBoundsException("Requested lenght " + j + " from offset " + i + " in buffer of size " + array.length);
        }
        if (j == 0) {
            return 0;
        }
        int k;
        for (k = 0; k == 0; k = this.readInternal(array, i, j)) {}
        return k;
    }
    
    int readInternal(final byte[] array, final int i, final int j) throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (i < 0 || j > array.length - i) {
            throw new IndexOutOfBoundsException("Requested lenght " + j + " from offset " + i + " in buffer of size " + array.length);
        }
        final int n = i + j;
        this.dstPos = i;
        long dstPos = -1L;
        while (this.dstPos < n && dstPos < this.dstPos) {
            if (this.needRead && (this.in.available() > 0 || this.dstPos == i)) {
                this.srcSize = this.in.read(this.src, 0, this.src.length);
                this.srcPos = 0L;
                if (this.srcSize < 0L) {
                    this.srcSize = 0L;
                    if (this.frameFinished) {
                        return -1;
                    }
                    if (!this.isContinuous) {
                        throw new IOException("Read error or truncated source");
                    }
                    this.srcSize = (int)(this.dstPos - i);
                    if (this.srcSize > 0L) {
                        return (int)this.srcSize;
                    }
                    return -1;
                }
                else {
                    this.frameFinished = false;
                }
            }
            dstPos = this.dstPos;
            final int decompressStream = this.decompressStream(this.stream, array, n, this.src, (int)this.srcSize);
            if (Zstd.isError(decompressStream)) {
                throw new IOException("Decompression error: " + Zstd.getErrorName(decompressStream));
            }
            if (decompressStream == 0) {
                this.frameFinished = true;
                this.needRead = (this.srcPos == this.srcSize);
                return (int)(this.dstPos - i);
            }
            this.needRead = (this.dstPos < n);
        }
        return (int)(this.dstPos - i);
    }
    
    @Override
    public synchronized int read() throws IOException {
        byte[] array;
        int i;
        for (array = new byte[] { 0 }, i = 0; i == 0; i = this.readInternal(array, 0, 1)) {}
        if (i == 1) {
            return array[0] & 0xFF;
        }
        return -1;
    }
    
    @Override
    public synchronized int available() throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (!this.needRead) {
            return 1;
        }
        return this.in.available();
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public synchronized long skip(final long n) throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (n <= 0L) {
            return 0L;
        }
        long n2 = n;
        final int n3 = (int)Math.min(recommendedDOutSize(), n2);
        final byte[] array = new byte[n3];
        while (n2 > 0L) {
            final int read = this.read(array, 0, (int)Math.min(n3, n2));
            if (read < 0) {
                break;
            }
            n2 -= read;
        }
        return n - n2;
    }
    
    @Override
    public synchronized void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        this.bufferPool.release(this.srcByteBuffer);
        freeDStream(this.stream);
        this.in.close();
    }
    
    @Override
    protected void finalize() throws Throwable {
        if (this.finalize) {
            this.close();
        }
    }
    
    static {
        Native.load();
        srcBuffSize = (int)recommendedDInSize();
    }
}
