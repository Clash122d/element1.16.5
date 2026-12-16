// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.util.Arrays;
import java.nio.ByteBuffer;

public class ZstdCompressCtx extends AutoCloseBase
{
    private long nativePtr;
    private ZstdDictCompress compression_dict;
    
    private native void init();
    
    private native void free();
    
    public ZstdCompressCtx() {
        this.nativePtr = 0L;
        this.compression_dict = null;
        this.init();
        if (0L == this.nativePtr) {
            throw new IllegalStateException("ZSTD_createCompressCtx failed");
        }
        this.storeFence();
    }
    
    @Override
    void doClose() {
        if (this.nativePtr != 0L) {
            this.free();
            this.nativePtr = 0L;
        }
    }
    
    public ZstdCompressCtx setLevel(final int level0) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        this.setLevel0(level0);
        this.releaseSharedLock();
        return this;
    }
    
    private native void setLevel0(final int p0);
    
    public ZstdCompressCtx setChecksum(final boolean checksum0) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        this.setChecksum0(checksum0);
        this.releaseSharedLock();
        return this;
    }
    
    private native void setChecksum0(final boolean p0);
    
    public ZstdCompressCtx setContentSize(final boolean contentSize0) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        this.setContentSize0(contentSize0);
        this.releaseSharedLock();
        return this;
    }
    
    private native void setContentSize0(final boolean p0);
    
    public ZstdCompressCtx setDictID(final boolean dictID0) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        this.setDictID0(dictID0);
        this.releaseSharedLock();
        return this;
    }
    
    private native void setDictID0(final boolean p0);
    
    public ZstdCompressCtx loadDict(final ZstdDictCompress compression_dict) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        compression_dict.acquireSharedLock();
        try {
            final long loadCDictFast0 = this.loadCDictFast0(compression_dict);
            if (Zstd.isError(loadCDictFast0)) {
                throw new ZstdException(loadCDictFast0);
            }
            this.compression_dict = compression_dict;
        }
        finally {
            compression_dict.releaseSharedLock();
            this.releaseSharedLock();
        }
        return this;
    }
    
    private native long loadCDictFast0(final ZstdDictCompress p0);
    
    public ZstdCompressCtx loadDict(final byte[] array) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        try {
            final long loadCDict0 = this.loadCDict0(array);
            if (Zstd.isError(loadCDict0)) {
                throw new ZstdException(loadCDict0);
            }
            this.compression_dict = null;
        }
        finally {
            this.releaseSharedLock();
        }
        return this;
    }
    
    private native long loadCDict0(final byte[] p0);
    
    public int compressDirectByteBuffer(final ByteBuffer byteBuffer, final int n, final int n2, final ByteBuffer byteBuffer2, final int n3, final int n4) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        if (!byteBuffer2.isDirect()) {
            throw new IllegalArgumentException("srcBuff must be a direct buffer");
        }
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        this.acquireSharedLock();
        try {
            final long compressDirectByteBuffer0 = this.compressDirectByteBuffer0(byteBuffer, n, n2, byteBuffer2, n3, n4);
            if (Zstd.isError(compressDirectByteBuffer0)) {
                throw new ZstdException(compressDirectByteBuffer0);
            }
            if (compressDirectByteBuffer0 > 2147483647L) {
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            return (int)compressDirectByteBuffer0;
        }
        finally {
            this.releaseSharedLock();
        }
    }
    
    private native long compressDirectByteBuffer0(final ByteBuffer p0, final int p1, final int p2, final ByteBuffer p3, final int p4, final int p5);
    
    public int compressByteArray(final byte[] array, final int n, final int n2, final byte[] array2, final int n3, final int n4) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        try {
            final long compressByteArray0 = this.compressByteArray0(array, n, n2, array2, n3, n4);
            if (Zstd.isError(compressByteArray0)) {
                throw new ZstdException(compressByteArray0);
            }
            if (compressByteArray0 > 2147483647L) {
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            return (int)compressByteArray0;
        }
        finally {
            this.releaseSharedLock();
        }
    }
    
    private native long compressByteArray0(final byte[] p0, final int p1, final int p2, final byte[] p3, final int p4, final int p5);
    
    public int compress(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2) {
        final int compressDirectByteBuffer = this.compressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position());
        byteBuffer2.position();
        byteBuffer.position();
        return compressDirectByteBuffer;
    }
    
    public ByteBuffer compress(final ByteBuffer byteBuffer) throws ZstdException {
        final long compressBound = Zstd.compressBound(byteBuffer.limit() - byteBuffer.position());
        if (compressBound > 2147483647L) {
            throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
        }
        final ByteBuffer allocateDirect = ByteBuffer.allocateDirect((int)compressBound);
        final int compressDirectByteBuffer = this.compressDirectByteBuffer(allocateDirect, 0, (int)compressBound, byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
        byteBuffer.position();
        allocateDirect.limit();
        return allocateDirect;
    }
    
    public int compress(final byte[] array, final byte[] array2) {
        return this.compressByteArray(array, 0, array.length, array2, 0, array2.length);
    }
    
    public byte[] compress(final byte[] array) {
        final long compressBound = Zstd.compressBound(array.length);
        if (compressBound > 2147483647L) {
            throw new ZstdException(Zstd.errGeneric(), "Max output size is greater than MAX_INT");
        }
        final byte[] original = new byte[(int)compressBound];
        return Arrays.copyOfRange(original, 0, this.compressByteArray(original, 0, original.length, array, 0, array.length));
    }
    
    static {
        Native.load();
    }
}
