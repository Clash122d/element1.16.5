// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player.hidder;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class HiderListener implements Listener
{
    private final PlayerHider playerHider;
    
    protected HiderListener(final PlayerHider playerHider) {
        this.playerHider = playerHider;
    }
    
    @EventHandler
    void onJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();
        this.playerHider.updateHidden(player);
        this.playerHider.updateViewer(player);
    }
}
