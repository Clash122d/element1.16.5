// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public enum FunctionRestorePolicy implements Rawable
{
    FLUSH, 
    APPEND, 
    REPLACE;
    
    private final byte[] raw;
    
    private FunctionRestorePolicy() {
        this.raw = SafeEncoder.encode(this.name());
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
