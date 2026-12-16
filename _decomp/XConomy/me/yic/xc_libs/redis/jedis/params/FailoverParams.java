// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.HostAndPort;

public class FailoverParams implements IParams
{
    private HostAndPort to;
    private boolean force;
    private Long timeout;
    
    public static FailoverParams failoverParams() {
        return new FailoverParams();
    }
    
    public FailoverParams to(final String host, final int port) {
        return this.to(new HostAndPort(host, port));
    }
    
    public FailoverParams to(final HostAndPort to) {
        this.to = to;
        return this;
    }
    
    public FailoverParams force() {
        this.force = true;
        return this;
    }
    
    public FailoverParams timeout(final long timeout) {
        this.timeout = timeout;
        return this;
    }
    
    @Override
    public void addParams(final CommandArguments args) {
        if (this.to != null) {
            args.add(Protocol.Keyword.TO);
            args.add(this.to.getHost()).add(Protocol.toByteArray(this.to.getPort()));
        }
        if (this.force) {
            if (this.to == null || this.timeout == null) {
                throw new IllegalStateException("ERR FAILOVER with force option requires both a timeout and target HOST and IP.");
            }
            args.add(Protocol.Keyword.FORCE);
        }
        if (this.timeout != null) {
            args.add(Protocol.Keyword.TIMEOUT).add(Protocol.toByteArray(this.timeout));
        }
    }
}
