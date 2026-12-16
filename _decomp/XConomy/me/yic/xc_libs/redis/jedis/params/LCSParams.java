// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class LCSParams implements IParams
{
    private boolean len;
    private boolean idx;
    private Long minMatchLen;
    private boolean withMatchLen;
    
    public LCSParams() {
        this.len = false;
        this.idx = false;
        this.withMatchLen = false;
    }
    
    public static LCSParams LCSParams() {
        return new LCSParams();
    }
    
    public LCSParams len() {
        this.len = true;
        return this;
    }
    
    public LCSParams idx() {
        this.idx = true;
        return this;
    }
    
    public LCSParams minMatchLen(final long minMatchLen) {
        this.minMatchLen = minMatchLen;
        return this;
    }
    
    public LCSParams withMatchLen() {
        this.withMatchLen = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.len) {
            args.add(Protocol.Keyword.LEN);
        }
        if (this.idx) {
            args.add(Protocol.Keyword.IDX);
        }
        if (this.minMatchLen != null) {
            args.add(Protocol.Keyword.MINMATCHLEN).add(this.minMatchLen);
        }
        if (this.withMatchLen) {
            args.add(Protocol.Keyword.WITHMATCHLEN);
        }
    }
}
