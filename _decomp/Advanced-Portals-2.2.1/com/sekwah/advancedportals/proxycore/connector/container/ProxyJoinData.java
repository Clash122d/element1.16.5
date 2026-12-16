// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.proxycore.connector.container;

public class ProxyJoinData
{
    public final String destination;
    public final String serverName;
    public final long joinTime;
    
    public ProxyJoinData(final String destination, final String serverName) {
        this.destination = destination;
        this.serverName = serverName;
        this.joinTime = System.currentTimeMillis();
    }
    
    public boolean isExpired() {
        return System.currentTimeMillis() - this.joinTime > 15000L;
    }
}
