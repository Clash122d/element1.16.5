// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee.connector.container;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;

public class BungeeProxyPlayerContainer implements ProxyPlayerContainer
{
    private final ProxiedPlayer player;
    
    public BungeeProxyPlayerContainer(final ProxiedPlayer player) {
        this.player = player;
    }
    
    public ProxiedPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public String getUUID() {
        return this.player.getUniqueId().toString();
    }
    
    @Override
    public String getName() {
        return this.player.getName();
    }
    
    @Override
    public void sendServerPluginMessage(final byte[] data) {
        this.player.getServer().sendData("advancedportals:message", data);
    }
}
