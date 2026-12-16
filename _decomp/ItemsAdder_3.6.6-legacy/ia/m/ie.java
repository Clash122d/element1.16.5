// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import java.util.List;
import org.bukkit.event.Listener;

public class iE implements Listener
{
    static List<UUID> DN;
    
    public void register(final Plugin plugin) {
        if (!Bukkit.getPluginManager().isPluginEnabled("Essentials")) {
            return;
        }
        iE.DN = new ArrayList<UUID>();
        sf.a((Listener)this, plugin);
    }
    
    public static boolean aF(final Player player) {
        return iE.DN != null && iE.DN.contains(player.getUniqueId());
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        final String message = playerCommandPreprocessEvent.getMessage();
        if (message.startsWith("/essentials:recipe") || message.startsWith("/recipe")) {
            iE.DN.add(playerCommandPreprocessEvent.getPlayer().getUniqueId());
            rA.b(() -> {
                if (playerCommandPreprocessEvent2.getPlayer().getOpenInventory().getType() != InventoryType.WORKBENCH) {
                    iE.DN.remove(playerCommandPreprocessEvent2.getPlayer().getUniqueId());
                }
            }, 10L);
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void b(final InventoryCloseEvent inventoryCloseEvent) {
        if (!iE.DN.contains(inventoryCloseEvent.getPlayer().getUniqueId())) {
            return;
        }
        if (inventoryCloseEvent.getInventory().getType() == InventoryType.WORKBENCH) {
            iE.DN.remove(inventoryCloseEvent.getPlayer().getUniqueId());
        }
    }
}
