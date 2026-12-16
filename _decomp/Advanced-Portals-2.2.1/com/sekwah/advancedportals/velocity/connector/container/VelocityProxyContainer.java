// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity.connector.container;

import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.text.Component;
import com.velocitypowered.api.command.CommandSource;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;
import com.velocitypowered.api.proxy.ProxyServer;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyContainer;

public class VelocityProxyContainer implements ProxyContainer
{
    private final ProxyServer proxy;
    
    public VelocityProxyContainer(final ProxyServer proxy) {
        this.proxy = proxy;
    }
    
    @Override
    public void invokeCommand(final ProxyPlayerContainer proxyPlayer, final String command) {
        if (proxyPlayer instanceof final VelocityProxyPlayerContainer playerContainer) {
            this.proxy.getCommandManager().executeAsync((CommandSource)playerContainer.getPlayer(), command);
        }
    }
    
    @Override
    public void transferPlayer(final ProxyPlayerContainer proxyPlayer, final String serverName) {
        if (proxyPlayer instanceof final VelocityProxyPlayerContainer playerContainer) {
            this.proxy.getServer(serverName).ifPresentOrElse(server -> playerContainer.getPlayer().createConnectionRequest(server).fireAndForget(), () -> playerContainer.getPlayer().sendMessage((Component)Component.text("Could not find server: " + serverName)));
        }
    }
}
