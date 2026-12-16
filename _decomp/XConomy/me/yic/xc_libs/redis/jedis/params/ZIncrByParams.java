// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.CommandArguments;

public class ZIncrByParams extends Params implements IParams
{
    private static final String XX = "xx";
    private static final String NX = "nx";
    private static final String INCR = "incr";
    
    public static ZIncrByParams zIncrByParams() {
        return new ZIncrByParams();
    }
    
    public ZIncrByParams nx() {
        this.addParam("nx");
        return this;
    }
    
    public ZIncrByParams xx() {
        this.addParam("xx");
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.contains("nx")) {
            args.add("nx");
        }
        if (this.contains("xx")) {
            args.add("xx");
        }
        args.add("incr");
    }
}
