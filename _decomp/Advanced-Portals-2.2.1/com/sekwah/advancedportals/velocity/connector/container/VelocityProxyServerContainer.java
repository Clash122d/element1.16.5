// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity.connector.container;

import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyServerContainer;

public class VelocityProxyServerContainer implements ProxyServerContainer
{
    private final RegisteredServer server;
    
    public VelocityProxyServerContainer(final RegisteredServer server) {
        this.server = server;
    }
    
    @Override
    public String getServerName() {
        return this.server.getServerInfo().getName();
    }
}
