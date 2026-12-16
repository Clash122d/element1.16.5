// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class StrAlgoLCSParams extends Params implements IParams
{
    private static final String IDX = "idx";
    private static final String LEN = "len";
    private static final String WITHMATCHLEN = "withmatchlen";
    private static final String MINMATCHLEN = "minmatchlen";
    
    public static StrAlgoLCSParams StrAlgoLCSParams() {
        return new StrAlgoLCSParams();
    }
    
    public StrAlgoLCSParams idx() {
        this.addParam("idx");
        return this;
    }
    
    public StrAlgoLCSParams len() {
        this.addParam("len");
        return this;
    }
    
    public StrAlgoLCSParams withMatchLen() {
        this.addParam("withmatchlen");
        return this;
    }
    
    public StrAlgoLCSParams minMatchLen(final long minMatchLen) {
        this.addParam("minmatchlen", minMatchLen);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.contains("idx")) {
            args.add("idx");
        }
        if (this.contains("len")) {
            args.add("len");
        }
        if (this.contains("withmatchlen")) {
            args.add("withmatchlen");
        }
        if (this.contains("minmatchlen")) {
            args.add("minmatchlen");
            args.add(Protocol.toByteArray(this.getParam("minmatchlen")));
        }
    }
}
