// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;

public class XClaimParams implements IParams
{
    private Long idleTime;
    private Long idleUnixTime;
    private Integer retryCount;
    private boolean force;
    
    public static XClaimParams xClaimParams() {
        return new XClaimParams();
    }
    
    public XClaimParams idle(final long idleTime) {
        this.idleTime = idleTime;
        return this;
    }
    
    public XClaimParams time(final long idleUnixTime) {
        this.idleUnixTime = idleUnixTime;
        return this;
    }
    
    public XClaimParams retryCount(final int count) {
        this.retryCount = count;
        return this;
    }
    
    public XClaimParams force() {
        this.force = true;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.idleTime != null) {
            args.add(Protocol.Keyword.IDLE).add(this.idleTime);
        }
        if (this.idleUnixTime != null) {
            args.add(Protocol.Keyword.TIME).add(this.idleUnixTime);
        }
        if (this.retryCount != null) {
            args.add(Protocol.Keyword.RETRYCOUNT).add(this.retryCount);
        }
        if (this.force) {
            args.add(Protocol.Keyword.FORCE);
        }
    }
}
