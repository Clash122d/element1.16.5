// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import com.velocitypowered.api.event.player.PlayerChatEvent;
import com.velocitypowered.api.proxy.ServerConnection;
import me.neznamy.tab.api.TabPlayer;
import com.velocitypowered.api.event.player.ServerPostConnectEvent;
import com.velocitypowered.api.event.Subscribe;
import me.neznamy.tab.shared.TAB;
import com.velocitypowered.api.event.connection.DisconnectEvent;

public class VelocityEventListener
{
    @Subscribe
    public void onQuit(final DisconnectEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        TAB.getInstance().getFeatureManager().onQuit(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()));
    }
    
    @Subscribe
    public void onConnect(final ServerPostConnectEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        try {
            if (!TAB.getInstance().data.containsKey(e.getPlayer().getUniqueId())) {
                TAB.getInstance().getFeatureManager().onJoin(new VelocityTabPlayer(e.getPlayer()));
            }
            else {
                TAB.getInstance().getFeatureManager().onWorldChange(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()), e.getPlayer().getCurrentServer().get().getServerInfo().getName());
            }
        }
        catch (final Throwable ex) {
            TAB.getInstance().getErrorManager().criticalError("An error occurred when player joined/changed server", ex);
        }
    }
    
    @Subscribe
    public void onChat(final PlayerChatEvent e) {
        if (TAB.getInstance() == null) {
            return;
        }
        if (TAB.getInstance().getFeatureManager().onCommand(TAB.getInstance().getPlayer(e.getPlayer().getUniqueId()), e.getMessage())) {
            e.setResult(PlayerChatEvent.ChatResult.denied());
        }
    }
}
