// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ChatEvent;
import me.neznamy.tab.api.TabPlayer;
import net.md_5.bungee.api.event.ServerSwitchEvent;
import net.md_5.bungee.event.EventHandler;
import me.neznamy.tab.shared.TAB;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Listener;

public class BungeeEventListener implements Listener
{
    @EventHandler(priority = -64)
    public void onQuit(final PlayerDisconnectEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getFeatureManager().onQuit(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()));
    }
    
    @EventHandler(priority = -32)
    public void onSwitch(final ServerSwitchEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        try {
            if (!TAB.getInstance().data.containsKey(e.getPlayer().getUniqueId())) {
                TAB.getInstance().getFeatureManager().onJoin(new BungeeTabPlayer(e.getPlayer()));
            }
            else {
                TAB.getInstance().getFeatureManager().onWorldChange(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()), e.getPlayer().getServer().getInfo().getName());
            }
        }
        catch (final Throwable ex) {
            TAB.getInstance().getErrorManager().criticalError("An error occurred when player joined/changed server", ex);
        }
    }
    
    @EventHandler
    public void onChat(final ChatEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        if (TAB.getInstance().getFeatureManager().onCommand(TAB.getInstance().getPlayer(((ProxiedPlayer)e.getSender()).getUniqueId()), e.getMessage())) {
            e.setCancelled(true);
        }
    }
}
