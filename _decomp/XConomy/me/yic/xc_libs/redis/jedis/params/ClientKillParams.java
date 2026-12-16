// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import me.yic.xc_libs.redis.jedis.args.ClientType;

public class ClientKillParams extends Params
{
    private static final String ID = "ID";
    private static final String TYPE = "TYPE";
    private static final String ADDR = "ADDR";
    private static final String SKIPME = "SKIPME";
    private static final String USER = "USER";
    private static final String LADDR = "LADDR";
    
    public static ClientKillParams clientKillParams() {
        return new ClientKillParams();
    }
    
    public ClientKillParams id(final String clientId) {
        this.addParam("ID", clientId);
        return this;
    }
    
    public ClientKillParams id(final byte[] clientId) {
        this.addParam("ID", clientId);
        return this;
    }
    
    public ClientKillParams type(final ClientType type) {
        this.addParam("TYPE", type);
        return this;
    }
    
    public ClientKillParams addr(final String ipPort) {
        this.addParam("ADDR", ipPort);
        return this;
    }
    
    public ClientKillParams addr(final byte[] ipPort) {
        this.addParam("ADDR", ipPort);
        return this;
    }
    
    public ClientKillParams addr(final String ip, final int port) {
        this.addParam("ADDR", ip + ':' + port);
        return this;
    }
    
    public ClientKillParams skipMe(final SkipMe skipMe) {
        this.addParam("SKIPME", skipMe);
        return this;
    }
    
    public ClientKillParams user(final String username) {
        this.addParam("USER", username);
        return this;
    }
    
    public ClientKillParams laddr(final String ipPort) {
        this.addParam("LADDR", ipPort);
        return this;
    }
    
    public ClientKillParams laddr(final String ip, final int port) {
        this.addParam("LADDR", ip + ':' + port);
        return this;
    }
    
    public enum SkipMe
    {
        YES, 
        NO;
    }
}
