// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class BFInsertParams implements IParams
{
    private Long capacity;
    private Double errorRate;
    private Integer expansion;
    private boolean noCreate;
    private boolean nonScaling;
    
    public BFInsertParams() {
        this.noCreate = false;
        this.nonScaling = false;
    }
    
    public static BFInsertParams insertParams() {
        return new BFInsertParams();
    }
    
    public BFInsertParams capacity(final long capacity) {
        this.capacity = capacity;
        return this;
    }
    
    public BFInsertParams error(final double errorRate) {
        this.errorRate = errorRate;
        return this;
    }
    
    public BFInsertParams expansion(final int expansion) {
        this.expansion = expansion;
        return this;
    }
    
    public BFInsertParams noCreate() {
        this.noCreate = true;
        return this;
    }
    
    public BFInsertParams nonScaling() {
        this.nonScaling = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.capacity != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.CAPACITY).add(Protocol.toByteArray(this.capacity));
        }
        if (this.errorRate != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.ERROR).add(Protocol.toByteArray(this.errorRate));
        }
        if (this.expansion != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.EXPANSION).add(Protocol.toByteArray(this.expansion));
        }
        if (this.noCreate) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.NOCREATE);
        }
        if (this.nonScaling) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.NONSCALING);
        }
    }
}
