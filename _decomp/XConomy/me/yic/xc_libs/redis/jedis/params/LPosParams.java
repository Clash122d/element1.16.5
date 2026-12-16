// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class LPosParams extends Params implements IParams
{
    private static final String RANK = "RANK";
    private static final String MAXLEN = "MAXLEN";
    
    public static LPosParams lPosParams() {
        return new LPosParams();
    }
    
    public LPosParams rank(final int rank) {
        this.addParam("RANK", rank);
        return this;
    }
    
    public LPosParams maxlen(final int maxLen) {
        this.addParam("MAXLEN", maxLen);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.contains("RANK")) {
            args.add("RANK");
            args.add(Protocol.toByteArray(this.getParam("RANK")));
        }
        if (this.contains("MAXLEN")) {
            args.add("MAXLEN");
            args.add(Protocol.toByteArray(this.getParam("MAXLEN")));
        }
    }
}
