// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.exceptions;

import me.yic.xc_libs.redis.jedis.HostAndPort;

public class JedisRedirectionException extends JedisDataException
{
    private static final long serialVersionUID = 3878126572474819403L;
    private final HostAndPort targetNode;
    private final int slot;
    
    public JedisRedirectionException(final String message, final HostAndPort targetNode, final int slot) {
        super(message);
        this.targetNode = targetNode;
        this.slot = slot;
    }
    
    public JedisRedirectionException(final Throwable cause, final HostAndPort targetNode, final int slot) {
        super(cause);
        this.targetNode = targetNode;
        this.slot = slot;
    }
    
    public JedisRedirectionException(final String message, final Throwable cause, final HostAndPort targetNode, final int slot) {
        super(message, cause);
        this.targetNode = targetNode;
        this.slot = slot;
    }
    
    public final HostAndPort getTargetNode() {
        return this.targetNode;
    }
    
    public final int getSlot() {
        return this.slot;
    }
}
