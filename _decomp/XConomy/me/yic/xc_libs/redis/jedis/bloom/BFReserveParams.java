// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class BFReserveParams implements IParams
{
    private Integer expansion;
    private boolean nonScaling;
    
    public BFReserveParams() {
        this.nonScaling = false;
    }
    
    public static BFReserveParams reserveParams() {
        return new BFReserveParams();
    }
    
    public BFReserveParams expansion(final int expansion) {
        this.expansion = expansion;
        return this;
    }
    
    public BFReserveParams nonScaling() {
        this.nonScaling = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.expansion != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.EXPANSION).add(Protocol.toByteArray(this.expansion));
        }
        if (this.nonScaling) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.NONSCALING);
        }
    }
}
