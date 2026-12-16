// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee.connector.container;

import net.md_5.bungee.api.connection.Server;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyServerContainer;

public class BungeeProxyServerContainer implements ProxyServerContainer
{
    private final Server server;
    
    public BungeeProxyServerContainer(final Server server) {
        this.server = server;
    }
    
    @Override
    public String getServerName() {
        return this.server.getInfo().getName();
    }
}
