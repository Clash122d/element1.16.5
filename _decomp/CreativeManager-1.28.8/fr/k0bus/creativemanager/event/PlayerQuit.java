// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import fr.k0bus.creativemanager.manager.InventoryManager;
import org.bukkit.event.player.PlayerQuitEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerQuit implements Listener
{
    private final CreativeManager plugin;
    
    public PlayerQuit(final CreativeManager instance) {
        this.plugin = instance;
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOWEST)
    public void onQuit(final PlayerQuitEvent e) {
        final Player p = e.getPlayer();
        final InventoryManager im = new InventoryManager(p, this.plugin);
        im.saveInventory(p.getGameMode());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOWEST)
    public void onKicked(final PlayerKickEvent e) {
        final Player p = e.getPlayer();
        final InventoryManager im = new InventoryManager(p, this.plugin);
        im.saveInventory(p.getGameMode());
    }
}
