// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

import com.github.luben.zstd.util.Native;

public class ZstdDictCompress extends SharedDictBase
{
    private long nativePtr;
    private int level;
    
    private native void init(final byte[] p0, final int p1, final int p2, final int p3);
    
    private native void free();
    
    public ZstdDictCompress(final byte[] array, final int n) {
        this(array, 0, array.length, n);
    }
    
    public ZstdDictCompress(final byte[] array, final int n, final int n2, final int level) {
        this.nativePtr = 0L;
        this.level = 3;
        this.level = level;
        if (array.length - n < 0) {
            throw new IllegalArgumentException("Dictionary buffer is to short");
        }
        this.init(array, n, n2, level);
        if (0L == this.nativePtr) {
            throw new IllegalStateException("ZSTD_createCDict failed");
        }
        this.storeFence();
    }
    
    int level() {
        return this.level;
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
