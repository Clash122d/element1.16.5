// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity;

import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyServerContainer;
import com.sekwah.advancedportals.velocity.connector.container.VelocityProxyServerContainer;
import com.velocitypowered.api.event.player.ServerPostConnectEvent;
import com.velocitypowered.api.proxy.messages.ChannelMessageSource;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;
import com.sekwah.advancedportals.velocity.connector.container.VelocityProxyPlayerContainer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.google.inject.Inject;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyContainer;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.velocity.connector.container.VelocityProxyContainer;
import com.velocitypowered.api.proxy.messages.LegacyChannelIdentifier;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;
import com.sekwah.advancedportals.proxycore.AdvancedPortalsProxyCore;
import com.velocitypowered.api.plugin.Plugin;

@Plugin(authors = { "sekwah41" }, id = "advancedportals", name = "Advanced Portals", url = "https://www.spigotmc.org/resources/advanced-portals.14356/", version = "2.2.1")
public class AdvancedPortalsVelocityPlugin
{
    private AdvancedPortalsProxyCore proxyCore;
    private final Logger logger;
    private final ProxyServer proxy;
    private LegacyChannelIdentifier AP_CHANNEL;
    
    @Inject
    public AdvancedPortalsVelocityPlugin(final ProxyServer proxy, final Logger logger) {
        this.proxy = proxy;
        this.logger = logger;
        (this.proxyCore = new AdvancedPortalsProxyCore(new VelocityInfoLogger(this.logger, this.proxy), new VelocityProxyContainer(this.proxy))).onEnable();
    }
    
    @Subscribe
    public void onProxyInitialize(final ProxyInitializeEvent event) {
        this.AP_CHANNEL = new LegacyChannelIdentifier("advancedportals:message");
        this.proxy.getChannelRegistrar().register(new ChannelIdentifier[] { (ChannelIdentifier)this.AP_CHANNEL });
    }
    
    @Subscribe
    public void onPluginMessage(final PluginMessageEvent event) {
        if (event.getIdentifier().equals(this.AP_CHANNEL)) {
            final ChannelMessageSource source = event.getSource();
            if (source instanceof final ServerConnection serverConnection) {
                this.proxyCore.incomingMessage(new VelocityProxyPlayerContainer(serverConnection.getPlayer(), this.AP_CHANNEL), event.getData());
            }
            event.setResult(PluginMessageEvent.ForwardResult.handled());
        }
    }
    
    @Subscribe
    public void postJoinEvent(final ServerPostConnectEvent event) {
        event.getPlayer().getCurrentServer().ifPresent(serverConnection -> this.proxyCore.onServerConnect(new VelocityProxyServerContainer(serverConnection.getServer()), new VelocityProxyPlayerContainer(event.getPlayer(), this.AP_CHANNEL)));
    }
    
    @Subscribe
    public void onDisconnect(final DisconnectEvent event) {
        this.proxyCore.onPlayerDisconnect(new VelocityProxyPlayerContainer(event.getPlayer(), this.AP_CHANNEL));
    }
}
