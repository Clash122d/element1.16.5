// 
// Decompiled by Procyon v0.6.0
// 

package com.github.luben.zstd;

public class ZstdException extends RuntimeException
{
    private long code;
    
    public ZstdException(final long n) {
        this(Zstd.getErrorCode(n), Zstd.getErrorName(n));
    }
    
    public ZstdException(final long code, final String message) {
        super(message);
        this.code = code;
    }
    
    public long getErrorCode() {
        return this.code;
    }
}
