// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class XReadParams implements IParams
{
    private Integer count;
    private Integer block;
    
    public XReadParams() {
        this.count = null;
        this.block = null;
    }
    
    public static XReadParams xReadParams() {
        return new XReadParams();
    }
    
    public XReadParams count(final int count) {
        this.count = count;
        return this;
    }
    
    public XReadParams block(final int block) {
        this.block = block;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.count != null) {
            args.add(Protocol.Keyword.COUNT);
            args.add(Protocol.toByteArray(this.count));
        }
        if (this.block != null) {
            args.add(Protocol.Keyword.BLOCK);
            args.add(Protocol.toByteArray(this.block));
            args.blocking();
        }
    }
}
