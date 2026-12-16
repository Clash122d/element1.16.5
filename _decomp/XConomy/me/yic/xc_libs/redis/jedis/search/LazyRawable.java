// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import me.yic.xc_libs.redis.jedis.args.Rawable;

class LazyRawable implements Rawable
{
    private byte[] raw;
    
    LazyRawable() {
        this.raw = null;
    }
    
    public void setRaw(final byte[] raw) {
        this.raw = raw;
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
