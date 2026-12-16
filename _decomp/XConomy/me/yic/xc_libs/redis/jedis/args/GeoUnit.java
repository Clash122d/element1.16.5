// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.Locale;

public enum GeoUnit implements Rawable
{
    M, 
    KM, 
    MI, 
    FT;
    
    private final byte[] raw;
    
    private GeoUnit() {
        this.raw = SafeEncoder.encode(this.name().toLowerCase(Locale.ENGLISH));
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
}
