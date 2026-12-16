// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;

public class ZstdDictDecompress extends SharedDictBase
{
    private long nativePtr;
    
    private native void init(final byte[] p0, final int p1, final int p2);
    
    private native void free();
    
    public ZstdDictDecompress(final byte[] array) {
        this(array, 0, array.length);
    }
    
    public ZstdDictDecompress(final byte[] array, final int n, final int n2) {
        this.nativePtr = 0L;
        this.init(array, n, n2);
        if (this.nativePtr == 0L) {
            throw new IllegalStateException("ZSTD_createDDict failed");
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
    
    static {
        Native.load();
    }
}
