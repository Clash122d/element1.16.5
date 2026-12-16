// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee;

import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyServerContainer;
import com.sekwah.advancedportals.bungee.connector.container.BungeeProxyServerContainer;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.event.EventHandler;
import net.md_5.bungee.api.connection.Connection;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;
import com.sekwah.advancedportals.bungee.connector.container.BungeeProxyPlayerContainer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PluginMessageEvent;
import com.sekwah.advancedportals.proxycore.AdvancedPortalsProxyCore;
import net.md_5.bungee.api.plugin.Listener;

public class EventListener implements Listener
{
    private final AdvancedPortalsBungeePlugin plugin;
    private final AdvancedPortalsProxyCore proxyCore;
    
    public EventListener(final AdvancedPortalsBungeePlugin plugin, final AdvancedPortalsProxyCore proxyCore) {
        this.plugin = plugin;
        this.proxyCore = proxyCore;
    }
    
    @EventHandler
    public void onMessageReceived(final PluginMessageEvent event) {
        if (!event.getTag().equalsIgnoreCase("advancedportals:message")) {
            return;
        }
        event.setCancelled(true);
        if (!(event.getSender() instanceof Server)) {
            return;
        }
        final Connection receiver = event.getReceiver();
        if (receiver instanceof final ProxiedPlayer player) {
            this.proxyCore.incomingMessage(new BungeeProxyPlayerContainer(player), event.getData());
        }
    }
    
    @EventHandler
    public void onServerConnected(final ServerSwitchEvent event) {
        this.proxyCore.onServerConnect(new BungeeProxyServerContainer(event.getPlayer().getServer()), new BungeeProxyPlayerContainer(event.getPlayer()));
    }
    
    @EventHandler
    public void onDisconnect(final PlayerDisconnectEvent event) {
        this.proxyCore.onPlayerDisconnect(new BungeeProxyPlayerContainer(event.getPlayer()));
    }
}
