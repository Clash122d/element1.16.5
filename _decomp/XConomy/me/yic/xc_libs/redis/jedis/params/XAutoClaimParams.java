// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class XAutoClaimParams implements IParams
{
    private Integer count;
    
    public static XAutoClaimParams xAutoClaimParams() {
        return new XAutoClaimParams();
    }
    
    public XAutoClaimParams count(final int count) {
        this.count = count;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.count != null) {
            args.add(Protocol.Keyword.COUNT.getRaw()).add(this.count);
        }
    }
}
