// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public enum ClusterFailoverOption implements Rawable
{
    FORCE, 
    TAKEOVER;
    
    private final byte[] raw;
    
    private ClusterFailoverOption() {
        this.raw = SafeEncoder.encode(this.name());
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
