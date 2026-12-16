// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.timeseries;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.args.Rawable;

public enum AggregationType implements Rawable
{
    AVG, 
    SUM, 
    MIN, 
    MAX, 
    RANGE, 
    COUNT, 
    FIRST, 
    LAST, 
    STD_P("STD.P"), 
    STD_S("STD.S"), 
    VAR_P("VAR.P"), 
    VAR_S("VAR.S"), 
    TWA;
    
    private final byte[] raw;
    
    private AggregationType() {
        this.raw = SafeEncoder.encode(this.name());
    }
    
    private AggregationType(final String alt) {
        this.raw = SafeEncoder.encode(alt);
    }
    
    @Override
    public byte[] getRaw() {
        return this.raw;
    }
    
    public static AggregationType safeValueOf(final String str) {
        try {
            return valueOf(str.replace('.', '_'));
        }
        catch (final IllegalArgumentException iae) {
            return null;
        }
    }
}
