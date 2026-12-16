// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.args.Rawable;

public enum DuplicatePolicy implements Rawable
{
    BLOCK, 
    FIRST, 
    LAST, 
    MIN, 
    MAX, 
    SUM;
    
    private final byte[] raw;
    
    private DuplicatePolicy() {
        this.raw = SafeEncoder.encode(this.name());
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
