// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.Protocol;
import java.util.ArrayList;
import java.util.List;

public class ZParams implements IParams
{
    private final List<Object> params;
    
    public ZParams() {
        this.params = new ArrayList<Object>();
    }
    
    public ZParams weights(final double... weights) {
        this.params.add(Protocol.Keyword.WEIGHTS);
        for (final double weight : weights) {
            this.params.add(weight);
        }
        return this;
    }
    
    public ZParams aggregate(final Aggregate aggregate) {
        this.params.add(Protocol.Keyword.AGGREGATE);
        this.params.add(aggregate);
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        this.params.forEach(param -> args.add(param));
    }
    
    public enum Aggregate implements Rawable
    {
        SUM, 
        MIN, 
        MAX;
        
        private final byte[] raw;
        
        private Aggregate() {
            this.raw = SafeEncoder.encode(this.name());
        }
        
        @Override
        public byte[] getRaw() {
            return this.raw;
        }
    }
}
