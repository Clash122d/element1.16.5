// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.CommandArguments;

public class ZAddParams extends Params implements IParams
{
    private static final String XX = "xx";
    private static final String NX = "nx";
    private static final String CH = "ch";
    private static final String LT = "lt";
    private static final String GT = "gt";
    
    public static ZAddParams zAddParams() {
        return new ZAddParams();
    }
    
    public ZAddParams nx() {
        this.addParam("nx");
        return this;
    }
    
    public ZAddParams xx() {
        this.addParam("xx");
        return this;
    }
    
    public ZAddParams ch() {
        this.addParam("ch");
        return this;
    }
    
    public ZAddParams gt() {
        this.addParam("gt");
        return this;
    }
    
    public ZAddParams lt() {
        this.addParam("lt");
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
        if (this.contains("ch")) {
            args.add("ch");
        }
        if (this.contains("lt")) {
            args.add("lt");
        }
        if (this.contains("gt")) {
            args.add("gt");
        }
    }
}
