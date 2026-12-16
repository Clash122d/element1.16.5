// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import me.jasperjh.animatedscoreboard.update.UpdateChecker;
import org.bukkit.event.Listener;

public class UpdateListener implements Listener
{
    private final UpdateChecker updateChecker;
    
    @EventHandler
    public void onJoin(final PlayerJoinEvent event) {
        this.updateChecker.notifyPlayer(event.getPlayer());
    }
    
    public UpdateListener(final UpdateChecker updateChecker) {
        this.updateChecker = updateChecker;
    }
}
