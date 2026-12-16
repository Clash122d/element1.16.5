// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class SetParams extends Params implements IParams
{
    private static final String XX = "xx";
    private static final String NX = "nx";
    private static final String PX = "px";
    private static final String EX = "ex";
    private static final String EXAT = "exat";
    private static final String PXAT = "pxat";
    private static final String KEEPTTL = "keepttl";
    private static final String GET = "get";
    
    public static SetParams setParams() {
        return new SetParams();
    }
    
    public SetParams ex(final long secondsToExpire) {
        this.addParam("ex", secondsToExpire);
        return this;
    }
    
    public SetParams px(final long millisecondsToExpire) {
        this.addParam("px", millisecondsToExpire);
        return this;
    }
    
    public SetParams nx() {
        this.addParam("nx");
        return this;
    }
    
    public SetParams xx() {
        this.addParam("xx");
        return this;
    }
    
    public SetParams exAt(final long seconds) {
        this.addParam("exat", seconds);
        return this;
    }
    
    public SetParams pxAt(final long milliseconds) {
        this.addParam("pxat", milliseconds);
        return this;
    }
    
    public SetParams keepttl() {
        this.addParam("keepttl");
        return this;
    }
    
    @Deprecated
    public SetParams get() {
        this.addParam("get");
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.contains("nx")) {
            args.add(Protocol.Keyword.NX);
        }
        if (this.contains("xx")) {
            args.add(Protocol.Keyword.XX);
        }
        if (this.contains("ex")) {
            args.add(Protocol.Keyword.EX);
            args.add(Protocol.toByteArray(this.getParam("ex")));
        }
        if (this.contains("px")) {
            args.add(Protocol.Keyword.PX);
            args.add(Protocol.toByteArray(this.getParam("px")));
        }
        if (this.contains("exat")) {
            args.add(Protocol.Keyword.EXAT);
            args.add(Protocol.toByteArray(this.getParam("exat")));
        }
        if (this.contains("pxat")) {
            args.add(Protocol.Keyword.PXAT);
            args.add(Protocol.toByteArray(this.getParam("pxat")));
        }
        if (this.contains("keepttl")) {
            args.add(Protocol.Keyword.KEEPTTL);
        }
        if (this.contains("get")) {
            args.add(Protocol.Keyword.GET);
        }
    }
}
