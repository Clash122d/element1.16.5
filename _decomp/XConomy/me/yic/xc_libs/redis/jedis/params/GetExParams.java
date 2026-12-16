// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class GetExParams extends Params implements IParams
{
    private static final String PX = "px";
    private static final String EX = "ex";
    private static final String EXAT = "exat";
    private static final String PXAT = "pxat";
    private static final String PERSIST = "persist";
    
    public static GetExParams getExParams() {
        return new GetExParams();
    }
    
    public GetExParams ex(final long secondsToExpire) {
        this.addParam("ex", secondsToExpire);
        return this;
    }
    
    public GetExParams px(final long millisecondsToExpire) {
        this.addParam("px", millisecondsToExpire);
        return this;
    }
    
    public GetExParams exAt(final long seconds) {
        this.addParam("exat", seconds);
        return this;
    }
    
    public GetExParams pxAt(final long milliseconds) {
        this.addParam("pxat", milliseconds);
        return this;
    }
    
    public GetExParams persist() {
        this.addParam("persist");
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.contains("ex")) {
            args.add(SafeEncoder.encode("ex"));
            args.add(Protocol.toByteArray(this.getParam("ex")));
        }
        else if (this.contains("px")) {
            args.add(SafeEncoder.encode("px"));
            args.add(Protocol.toByteArray(this.getParam("px")));
        }
        else if (this.contains("exat")) {
            args.add(SafeEncoder.encode("exat"));
            args.add(Protocol.toByteArray(this.getParam("exat")));
        }
        else if (this.contains("pxat")) {
            args.add(SafeEncoder.encode("pxat"));
            args.add(Protocol.toByteArray(this.getParam("pxat")));
        }
        else if (this.contains("persist")) {
            args.add(SafeEncoder.encode("persist"));
        }
    }
}
