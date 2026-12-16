// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import me.jet315.antiafkpro.database.DataController;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.event.Listener;

public class LeaveJoinListeners implements Listener
{
    private JetsAntiAFKPro instance;
    private DataController dataController;
    
    public LeaveJoinListeners(final JetsAntiAFKPro instance, final DataController dataController) {
        this.instance = instance;
        this.dataController = dataController;
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOW)
    public void onPlayerJoin(final PlayerJoinEvent playerJoinEvent) {
        this.dataController.asyncAddAFKPlayer(playerJoinEvent.getPlayer());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOW)
    public void onPlayerQuit(final PlayerQuitEvent playerQuitEvent) {
        this.dataController.removeAFKPlayer(playerQuitEvent.getPlayer(), true);
    }
}
