// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.bloom;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;

public class CFInsertParams implements IParams
{
    private Long capacity;
    private boolean noCreate;
    
    public CFInsertParams() {
        this.noCreate = false;
    }
    
    public static CFInsertParams insertParams() {
        return new CFInsertParams();
    }
    
    public CFInsertParams capacity(final long capacity) {
        this.capacity = capacity;
        return this;
    }
    
    public CFInsertParams noCreate() {
        this.noCreate = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.capacity != null) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.CAPACITY).add(Protocol.toByteArray(this.capacity));
        }
        if (this.noCreate) {
            args.add(RedisBloomProtocol.RedisBloomKeyword.NOCREATE);
        }
    }
}
