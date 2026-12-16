// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.extendedwand;

import org.bukkit.entity.Item;
import org.bukkit.event.player.PlayerDropItemEvent;
import java.util.Iterator;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.Listener;

public class WEWandListener implements Listener
{
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityAttack(final EntityDamageByEntityEvent event) {
        final Entity edamager = event.getDamager();
        if (edamager instanceof final Player player) {
            final ItemStack item = player.getInventory().getItemInMainHand();
            if (WEWand.isWand(item)) {
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerDeath(final PlayerDeathEvent event) {
        final Iterator<ItemStack> dropsit = event.getDrops().iterator();
        while (dropsit.hasNext()) {
            final ItemStack item = dropsit.next();
            if (WEWand.isWand(item)) {
                dropsit.remove();
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onItemDrop(final PlayerDropItemEvent event) {
        final Item drop = event.getItemDrop();
        if (WEWand.isWand(drop.getItemStack())) {
            drop.remove();
        }
    }
}
