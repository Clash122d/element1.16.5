// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.args;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.Protocol;

public final class RawableFactory
{
    public static Rawable from(final int i) {
        return from(Protocol.toByteArray(i));
    }
    
    public static Rawable from(final double d) {
        return from(Protocol.toByteArray(d));
    }
    
    public static Rawable from(final byte[] binary) {
        return new Raw(binary);
    }
    
    public static Rawable from(final String string) {
        return new RawString(string);
    }
    
    private RawableFactory() {
        throw new InstantiationError();
    }
    
    public static class Raw implements Rawable
    {
        private final byte[] raw;
        
        public Raw(final byte[] raw) {
            this.raw = raw;
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
    
    public static class RawString extends Raw
    {
        public RawString(final String str) {
            super(SafeEncoder.encode(str));
        }
    }
}
