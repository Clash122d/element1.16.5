// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.io.Serializable;

public class HostAndPort implements Serializable
{
    private static final long serialVersionUID = -519876229978427751L;
    private final String host;
    private final int port;
    
    public HostAndPort(final String host, final int port) {
        this.host = host;
        this.port = port;
    }
    
    public String getHost() {
        return this.host;
    }
    
    public int getPort() {
        return this.port;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HostAndPort)) {
            return false;
        }
        final HostAndPort other = (HostAndPort)obj;
        return this.port == other.port && this.host.equals(other.host);
    }
    
    @Override
    public int hashCode() {
        return 31 * this.host.hashCode() + this.port;
    }
    
    @Override
    public String toString() {
        return this.host + ":" + this.port;
    }
    
    public static HostAndPort from(final String string) {
        final int lastColon = string.lastIndexOf(":");
        final String host = string.substring(0, lastColon);
        final int port = Integer.parseInt(string.substring(lastColon + 1));
        return new HostAndPort(host, port);
    }
}
