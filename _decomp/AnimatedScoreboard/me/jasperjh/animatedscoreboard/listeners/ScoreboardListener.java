// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.listeners;

import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;
import org.bukkit.event.Listener;

public class ScoreboardListener implements Listener
{
    private final PlayerScoreboardHandler scoreboardHandler;
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onJoin(final PlayerJoinEvent event) {
        this.scoreboardHandler.registerPlayer(event.getPlayer());
    }
    
    @EventHandler
    public void onQuit(final PlayerQuitEvent event) {
        this.scoreboardHandler.removePlayer(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onKick(final PlayerKickEvent event) {
        this.scoreboardHandler.removePlayer(event.getPlayer());
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onWorldChange(final PlayerChangedWorldEvent event) {
        this.scoreboardHandler.updatePlayer(event.getPlayer());
    }
    
    public ScoreboardListener(final PlayerScoreboardHandler scoreboardHandler) {
        this.scoreboardHandler = scoreboardHandler;
    }
}
