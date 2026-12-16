// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import net.md_5.bungee.event.EventHandler;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import com.google.common.io.ByteStreams;
import me.neznamy.tab.shared.TAB;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PluginMessageEvent;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Plugin;
import me.neznamy.tab.shared.features.PluginMessageHandler;
import net.md_5.bungee.api.plugin.Listener;

public class BungeePluginMessageHandler implements Listener, PluginMessageHandler
{
    public BungeePluginMessageHandler(final Plugin plugin) {
        ProxyServer.getInstance().registerChannel("tab:placeholders");
        ProxyServer.getInstance().getPluginManager().registerListener(plugin, (Listener)this);
    }
    
    @EventHandler
    public void on(final PluginMessageEvent event) {
        if (!event.getTag().equalsIgnoreCase("tab:placeholders")) {
            return;
        }
        if (event.getReceiver() instanceof ProxiedPlayer) {
            final long time = System.nanoTime();
            final TabPlayer receiver = TAB.getInstance().getPlayer(((ProxiedPlayer)event.getReceiver()).getUniqueId());
            if (receiver == null) {
                return;
            }
            if (this.onPluginMessage(receiver, ByteStreams.newDataInput(event.getData()))) {
                event.setCancelled(true);
            }
            TAB.getInstance().getCPUManager().addTime(TabFeature.PLUGIN_MESSAGE_HANDLING, UsageType.PLUGIN_MESSAGE_EVENT, System.nanoTime() - time);
        }
    }
    
    public void sendPluginMessage(final TabPlayer player, final byte[] message) {
        if (((ProxiedPlayer)player.getPlayer()).getServer() == null) {
            return;
        }
        ((ProxiedPlayer)player.getPlayer()).getServer().sendData("tab:placeholders", message);
    }
}
