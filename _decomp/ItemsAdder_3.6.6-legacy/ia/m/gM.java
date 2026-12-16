// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import lonelibs.net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class gm implements U
{
    public gm(final Plugin plugin) {
        sf.a((Listener)this, plugin);
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    private void a(final PrepareAnvilEvent prepareAnvilEvent) {
        final ItemStack item = prepareAnvilEvent.getInventory().getItem(1);
        if (item == null || item.getType() == Material.AIR) {
            return;
        }
        if (G.k().c(prepareAnvilEvent.getInventory().getItem(0)) != null) {
            if (prepareAnvilEvent.getInventory().getRepairCost() > 1) {
                prepareAnvilEvent.getInventory().setRepairCost(prepareAnvilEvent.getInventory().getRepairCost() - 1);
            }
            final ItemStack result = prepareAnvilEvent.getResult();
            final eL c = G.k().c(result);
            if (c == null) {
                return;
            }
            final Component am = rm.am(result);
            final Component am2 = rm.am(c);
            if (am2 == null || am == null) {
                return;
            }
            if (am2.equals(am)) {
                rm.a(result, am2);
            }
        }
    }
}
