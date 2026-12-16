// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public enum ClientType implements Rawable
{
    NORMAL, 
    MASTER, 
    SLAVE, 
    REPLICA, 
    PUBSUB;
    
    private final byte[] raw;
    
    private ClientType() {
        this.raw = SafeEncoder.encode(this.name().toLowerCase());
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
