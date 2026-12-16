// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class XReadGroupParams implements IParams
{
    private Integer count;
    private Integer block;
    private boolean noack;
    
    public XReadGroupParams() {
        this.count = null;
        this.block = null;
        this.noack = false;
    }
    
    public static XReadGroupParams xReadGroupParams() {
        return new XReadGroupParams();
    }
    
    public XReadGroupParams count(final int count) {
        this.count = count;
        return this;
    }
    
    public XReadGroupParams block(final int block) {
        this.block = block;
        return this;
    }
    
    public XReadGroupParams noAck() {
        this.noack = true;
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
        if (this.noack) {
            args.add(Protocol.Keyword.NOACK);
        }
    }
}
