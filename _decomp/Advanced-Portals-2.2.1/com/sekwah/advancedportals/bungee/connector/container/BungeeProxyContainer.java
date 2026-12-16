// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.bungee.connector.container;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import com.sekwah.advancedportals.core.util.Lang;
import net.md_5.bungee.api.CommandSender;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyPlayerContainer;
import com.sekwah.advancedportals.bungee.AdvancedPortalsBungeePlugin;
import com.sekwah.advancedportals.proxycore.connector.container.ProxyContainer;

public class BungeeProxyContainer implements ProxyContainer
{
    private final AdvancedPortalsBungeePlugin plugin;
    
    public BungeeProxyContainer(final AdvancedPortalsBungeePlugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void invokeCommand(final ProxyPlayerContainer proxyPlayer, final String command) {
        if (proxyPlayer instanceof final BungeeProxyPlayerContainer playerContainer) {
            this.plugin.getProxy().getPluginManager().dispatchCommand((CommandSender)playerContainer.getPlayer(), command);
        }
    }
    
    @Override
    public void transferPlayer(final ProxyPlayerContainer proxyPlayer, final String serverName) {
        if (proxyPlayer instanceof final BungeeProxyPlayerContainer playerContainer) {
            final ServerInfo serverInfo = this.plugin.getProxy().getServerInfo(serverName);
            final ProxiedPlayer player = playerContainer.getPlayer();
            if (serverInfo == null) {
                player.sendMessage((BaseComponent)new TextComponent(Lang.convertColors("&cCould not find server: &e") + serverName));
                return;
            }
            player.connect(serverInfo);
        }
    }
}
