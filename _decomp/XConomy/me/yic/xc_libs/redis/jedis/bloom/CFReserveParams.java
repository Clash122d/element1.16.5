// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class CFReserveParams implements IParams
{
    private Long bucketSize;
    private Integer maxIterations;
    private Integer expansion;
    
    public static CFReserveParams reserveParams() {
        return new CFReserveParams();
    }
    
    public CFReserveParams bucketSize(final long bucketSize) {
        this.bucketSize = bucketSize;
        return this;
    }
    
    public CFReserveParams maxIterations(final int maxIterations) {
        this.maxIterations = maxIterations;
        return this;
    }
    
    public CFReserveParams expansion(final int expansion) {
        this.expansion = expansion;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.bucketSize != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.BUCKETSIZE).add(Protocol.toByteArray(this.bucketSize));
        }
        if (this.maxIterations != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.MAXITERATIONS).add(Protocol.toByteArray(this.maxIterations));
        }
        if (this.expansion != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.EXPANSION).add(Protocol.toByteArray(this.expansion));
        }
    }
}
