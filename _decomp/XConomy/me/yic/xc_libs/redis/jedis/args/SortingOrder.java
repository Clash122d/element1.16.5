// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public enum SortingOrder implements Rawable
{
    ASC, 
    DESC;
    
    private final byte[] raw;
    
    private SortingOrder() {
        this.raw = SafeEncoder.encode(this.name());
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
