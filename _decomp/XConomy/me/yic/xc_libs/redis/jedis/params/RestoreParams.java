// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class RestoreParams implements IParams
{
    private boolean replace;
    private boolean absTtl;
    private Long idleTime;
    private Long frequency;
    
    public static RestoreParams restoreParams() {
        return new RestoreParams();
    }
    
    public RestoreParams replace() {
        this.replace = true;
        return this;
    }
    
    public RestoreParams absTtl() {
        this.absTtl = true;
        return this;
    }
    
    public RestoreParams idleTime(final long idleTime) {
        this.idleTime = idleTime;
        return this;
    }
    
    public RestoreParams frequency(final long frequency) {
        this.frequency = frequency;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.replace) {
            args.add(Protocol.Keyword.REPLACE.getRaw());
        }
        if (this.absTtl) {
            args.add(Protocol.Keyword.ABSTTL.getRaw());
        }
        if (this.idleTime != null) {
            args.add(Protocol.Keyword.IDLETIME.getRaw());
            args.add(Protocol.toByteArray(this.idleTime));
        }
        if (this.frequency != null) {
            args.add(Protocol.Keyword.FREQ.getRaw());
            args.add(Protocol.toByteArray(this.frequency));
        }
    }
}
