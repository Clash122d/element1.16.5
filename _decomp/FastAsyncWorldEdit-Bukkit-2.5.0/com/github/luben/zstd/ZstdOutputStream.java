// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.io.FilterOutputStream;

public class ZstdOutputStream extends FilterOutputStream
{
    private final long stream;
    private long srcPos;
    private long dstPos;
    private final BufferPool bufferPool;
    private final ByteBuffer dstByteBuffer;
    private final byte[] dst;
    private boolean isClosed;
    private boolean finalize;
    private static final int dstSize;
    private boolean closeFrameOnFlush;
    private boolean frameClosed;
    
    private static native long recommendedCOutSize();
    
    private static native long createCStream();
    
    private static native int freeCStream(final long p0);
    
    private native int resetCStream(final long p0);
    
    private native int compressStream(final long p0, final byte[] p1, final int p2, final byte[] p3, final int p4);
    
    private native int flushStream(final long p0, final byte[] p1, final int p2);
    
    private native int endStream(final long p0, final byte[] p1, final int p2);
    
    @Deprecated
    public ZstdOutputStream(final OutputStream outputStream, final int n, final boolean closeFrameOnFlush, final boolean b) throws IOException {
        this(outputStream);
        this.closeFrameOnFlush = closeFrameOnFlush;
        Zstd.setCompressionLevel(this.stream, n);
        Zstd.setCompressionChecksums(this.stream, b);
    }
    
    @Deprecated
    public ZstdOutputStream(final OutputStream outputStream, final int n, final boolean closeFrameOnFlush) throws IOException {
        this(outputStream);
        this.closeFrameOnFlush = closeFrameOnFlush;
        Zstd.setCompressionLevel(this.stream, n);
    }
    
    public ZstdOutputStream(final OutputStream outputStream, final int n) throws IOException {
        this(outputStream);
        this.closeFrameOnFlush = false;
        Zstd.setCompressionLevel(this.stream, n);
    }
    
    public ZstdOutputStream(final OutputStream outputStream) throws IOException {
        this(outputStream, NoPool.INSTANCE);
    }
    
    public ZstdOutputStream(final OutputStream out, final BufferPool bufferPool) throws IOException {
        super(out);
        this.srcPos = 0L;
        this.dstPos = 0L;
        this.isClosed = false;
        this.finalize = true;
        this.frameClosed = true;
        this.stream = createCStream();
        this.closeFrameOnFlush = false;
        this.bufferPool = bufferPool;
        this.dstByteBuffer = bufferPool.get(ZstdOutputStream.dstSize);
        if (this.dstByteBuffer == null) {
            throw new IOException("Cannot get ByteBuffer of size " + ZstdOutputStream.dstSize + " from the BufferPool");
        }
        this.dst = Zstd.extractArray(this.dstByteBuffer);
    }
    
    public synchronized ZstdOutputStream setChecksum(final boolean b) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        final int setCompressionChecksums = Zstd.setCompressionChecksums(this.stream, b);
        if (Zstd.isError(setCompressionChecksums)) {
            throw new IOException("Compression param: " + Zstd.getErrorName(setCompressionChecksums));
        }
        return this;
    }
    
    public synchronized ZstdOutputStream setLevel(final int n) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        final int setCompressionLevel = Zstd.setCompressionLevel(this.stream, n);
        if (Zstd.isError(setCompressionLevel)) {
            throw new IOException("Compression param: " + Zstd.getErrorName(setCompressionLevel));
        }
        return this;
    }
    
    public synchronized ZstdOutputStream setWorkers(final int n) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        final int setCompressionWorkers = Zstd.setCompressionWorkers(this.stream, n);
        if (Zstd.isError(setCompressionWorkers)) {
            throw new IOException("Compression param: " + Zstd.getErrorName(setCompressionWorkers));
        }
        return this;
    }
    
    public synchronized ZstdOutputStream setCloseFrameOnFlush(final boolean closeFrameOnFlush) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        this.closeFrameOnFlush = closeFrameOnFlush;
        return this;
    }
    
    public synchronized ZstdOutputStream setDict(final byte[] array) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        final int loadDictCompress = Zstd.loadDictCompress(this.stream, array, array.length);
        if (Zstd.isError(loadDictCompress)) {
            throw new IOException("Compression param: " + Zstd.getErrorName(loadDictCompress));
        }
        return this;
    }
    
    public synchronized ZstdOutputStream setDict(final ZstdDictCompress zstdDictCompress) throws IOException {
        if (!this.frameClosed) {
            throw new IOException("Change of parameter on initialized stream");
        }
        final int loadFastDictCompress = Zstd.loadFastDictCompress(this.stream, zstdDictCompress);
        if (Zstd.isError(loadFastDictCompress)) {
            throw new IOException("Compression param: " + Zstd.getErrorName(loadFastDictCompress));
        }
        return this;
    }
    
    public void setFinalize(final boolean finalize) {
        this.finalize = finalize;
    }
    
    @Override
    public synchronized void write(final byte[] array, final int n, final int n2) throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (this.frameClosed) {
            final int resetCStream = this.resetCStream(this.stream);
            if (Zstd.isError(resetCStream)) {
                throw new IOException("Compression error: cannot create header: " + Zstd.getErrorName(resetCStream));
            }
            this.frameClosed = false;
        }
        final int n3 = n + n2;
        this.srcPos = n;
        while (this.srcPos < n3) {
            final int compressStream = this.compressStream(this.stream, this.dst, this.dst.length, array, n3);
            if (Zstd.isError(compressStream)) {
                throw new IOException("Compression error: " + Zstd.getErrorName(compressStream));
            }
            if (this.dstPos <= 0L) {
                continue;
            }
            this.out.write(this.dst, 0, (int)this.dstPos);
        }
    }
    
    @Override
    public void write(final int n) throws IOException {
        this.write(new byte[] { (byte)n }, 0, 1);
    }
    
    @Override
    public synchronized void flush() throws IOException {
        if (this.isClosed) {
            throw new IOException("Stream closed");
        }
        if (!this.frameClosed) {
            if (this.closeFrameOnFlush) {
                int i;
                do {
                    i = this.endStream(this.stream, this.dst, this.dst.length);
                    if (Zstd.isError(i)) {
                        throw new IOException("Compression error: " + Zstd.getErrorName(i));
                    }
                    this.out.write(this.dst, 0, (int)this.dstPos);
                } while (i > 0);
                this.frameClosed = true;
            }
            else {
                int j;
                do {
                    j = this.flushStream(this.stream, this.dst, this.dst.length);
                    if (Zstd.isError(j)) {
                        throw new IOException("Compression error: " + Zstd.getErrorName(j));
                    }
                    this.out.write(this.dst, 0, (int)this.dstPos);
                } while (j > 0);
            }
            this.out.flush();
        }
    }
    
    @Override
    public synchronized void close() throws IOException {
        if (this.isClosed) {
            return;
        }
        try {
            if (!this.frameClosed) {
                int i;
                do {
                    i = this.endStream(this.stream, this.dst, this.dst.length);
                    if (Zstd.isError(i)) {
                        throw new IOException("Compression error: " + Zstd.getErrorName(i));
                    }
                    this.out.write(this.dst, 0, (int)this.dstPos);
                } while (i > 0);
            }
            this.out.close();
        }
        finally {
            this.isClosed = true;
            this.bufferPool.release(this.dstByteBuffer);
            freeCStream(this.stream);
        }
    }
    
    @Override
    protected void finalize() throws Throwable {
        if (this.finalize) {
            this.close();
        }
    }
    
    static {
        Native.load();
        dstSize = (int)recommendedCOutSize();
    }
}
