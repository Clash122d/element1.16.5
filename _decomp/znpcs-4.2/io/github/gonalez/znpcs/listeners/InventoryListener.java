// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.listeners;

import org.bukkit.event.EventHandler;
import io.github.gonalez.znpcs.utility.inventory.ZInventory;
import io.github.gonalez.znpcs.utility.inventory.ZInventoryHolder;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.plugin.Plugin;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.event.Listener;

public class InventoryListener implements Listener
{
    public InventoryListener(final ServersNPC serversNPC) {
        serversNPC.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)serversNPC);
    }
    
    @EventHandler
    public void onClick(final InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }
        if (event.getCurrentItem() == null) {
            return;
        }
        if (!(event.getInventory().getHolder() instanceof ZInventoryHolder)) {
            return;
        }
        event.setCancelled(true);
        final ZInventory zInventory = ((ZInventoryHolder)event.getInventory().getHolder()).getzInventory();
        if (!zInventory.getPage().containsItem(event.getRawSlot())) {
            return;
        }
        zInventory.getPage().findItem(event.getRawSlot()).getInventoryCallback().onClick(event);
        ((Player)event.getWhoClicked()).updateInventory();
    }
}
