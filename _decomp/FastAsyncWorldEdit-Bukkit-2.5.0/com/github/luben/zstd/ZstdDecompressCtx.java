// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;
import java.util.Arrays;
import java.nio.ByteBuffer;

public class ZstdDecompressCtx extends AutoCloseBase
{
    private long nativePtr;
    private ZstdDictDecompress decompression_dict;
    
    private native void init();
    
    private native void free();
    
    public ZstdDecompressCtx() {
        this.nativePtr = 0L;
        this.decompression_dict = null;
        this.init();
        if (0L == this.nativePtr) {
            throw new IllegalStateException("ZSTD_createDeCompressCtx failed");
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
    
    public ZstdDecompressCtx loadDict(final ZstdDictDecompress decompression_dict) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Decompression context is closed");
        }
        this.acquireSharedLock();
        decompression_dict.acquireSharedLock();
        try {
            final long loadDDictFast0 = this.loadDDictFast0(decompression_dict);
            if (Zstd.isError(loadDDictFast0)) {
                throw new ZstdException(loadDDictFast0);
            }
            this.decompression_dict = decompression_dict;
        }
        finally {
            decompression_dict.releaseSharedLock();
            this.releaseSharedLock();
        }
        return this;
    }
    
    private native long loadDDictFast0(final ZstdDictDecompress p0);
    
    public ZstdDecompressCtx loadDict(final byte[] array) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Compression context is closed");
        }
        this.acquireSharedLock();
        try {
            final long loadDDict0 = this.loadDDict0(array);
            if (Zstd.isError(loadDDict0)) {
                throw new ZstdException(loadDDict0);
            }
            this.decompression_dict = null;
        }
        finally {
            this.releaseSharedLock();
        }
        return this;
    }
    
    private native long loadDDict0(final byte[] p0);
    
    public int decompressDirectByteBuffer(final ByteBuffer byteBuffer, final int n, final int n2, final ByteBuffer byteBuffer2, final int n3, final int n4) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Decompression context is closed");
        }
        if (!byteBuffer2.isDirect()) {
            throw new IllegalArgumentException("srcBuff must be a direct buffer");
        }
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("dstBuff must be a direct buffer");
        }
        this.acquireSharedLock();
        try {
            final long decompressDirectByteBuffer0 = this.decompressDirectByteBuffer0(byteBuffer, n, n2, byteBuffer2, n3, n4);
            if (Zstd.isError(decompressDirectByteBuffer0)) {
                throw new ZstdException(decompressDirectByteBuffer0);
            }
            if (decompressDirectByteBuffer0 > 2147483647L) {
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            return (int)decompressDirectByteBuffer0;
        }
        finally {
            this.releaseSharedLock();
        }
    }
    
    private native long decompressDirectByteBuffer0(final ByteBuffer p0, final int p1, final int p2, final ByteBuffer p3, final int p4, final int p5);
    
    public int decompressByteArray(final byte[] array, final int n, final int n2, final byte[] array2, final int n3, final int n4) {
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("Decompression context is closed");
        }
        this.acquireSharedLock();
        try {
            final long decompressByteArray0 = this.decompressByteArray0(array, n, n2, array2, n3, n4);
            if (Zstd.isError(decompressByteArray0)) {
                throw new ZstdException(decompressByteArray0);
            }
            if (decompressByteArray0 > 2147483647L) {
                throw new ZstdException(Zstd.errGeneric(), "Output size is greater than MAX_INT");
            }
            return (int)decompressByteArray0;
        }
        finally {
            this.releaseSharedLock();
        }
    }
    
    private native long decompressByteArray0(final byte[] p0, final int p1, final int p2, final byte[] p3, final int p4, final int p5);
    
    public int decompress(final ByteBuffer byteBuffer, final ByteBuffer byteBuffer2) throws ZstdException {
        final int decompressDirectByteBuffer = this.decompressDirectByteBuffer(byteBuffer, byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), byteBuffer2, byteBuffer2.position(), byteBuffer2.limit() - byteBuffer2.position());
        byteBuffer2.position();
        byteBuffer.position();
        return decompressDirectByteBuffer;
    }
    
    public ByteBuffer decompress(final ByteBuffer byteBuffer, final int capacity) throws ZstdException {
        final ByteBuffer allocateDirect = ByteBuffer.allocateDirect(capacity);
        this.decompressDirectByteBuffer(allocateDirect, 0, capacity, byteBuffer, byteBuffer.position(), byteBuffer.limit());
        byteBuffer.position();
        return allocateDirect;
    }
    
    public int decompress(final byte[] array, final byte[] array2) {
        return this.decompressByteArray(array, 0, array.length, array2, 0, array2.length);
    }
    
    public byte[] decompress(final byte[] array, final int n) throws ZstdException {
        final byte[] original = new byte[n];
        final int decompress = this.decompress(original, array);
        if (decompress != n) {
            return Arrays.copyOfRange(original, 0, decompress);
        }
        return original;
    }
    
    static {
        Native.load();
    }
}
