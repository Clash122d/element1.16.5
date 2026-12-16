// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity.connector.container;

import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.LegacyChannelIdentifier;
import com.velocitypowered.api.proxy.Player;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;

public class VelocityProxyPlayerContainer implements ProxyPlayerContainer
{
    private final Player player;
    private final LegacyChannelIdentifier channel;
    
    public VelocityProxyPlayerContainer(final Player player, final LegacyChannelIdentifier channel) {
        this.player = player;
        this.channel = channel;
    }
    
    @Override
    public String getUUID() {
        return this.player.getUniqueId().toString();
    }
    
    @Override
    public String getName() {
        return this.player.getUsername();
    }
    
    @Override
    public void sendServerPluginMessage(final byte[] data) {
        this.player.getCurrentServer().ifPresent(serverConnection -> serverConnection.sendPluginMessage((ChannelIdentifier)this.channel, data));
    }
    
    public Player getPlayer() {
        return this.player;
    }
}
