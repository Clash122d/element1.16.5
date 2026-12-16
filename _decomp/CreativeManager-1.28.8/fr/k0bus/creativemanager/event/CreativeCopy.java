// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import fr.k0bus.creativemanager.settings.Protections;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class CreativeCopy implements Listener
{
    final CreativeManager plugin;
    
    public CreativeCopy(final CreativeManager plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void onBlockCopy(final InventoryClickEvent e) {
        if (!e.getAction().equals((Object)InventoryAction.CLONE_STACK)) {
            return;
        }
        if (!CreativeManager.getSettings().getProtection(Protections.COPY)) {
            return;
        }
        final Player p = (Player)e.getWhoClicked();
        if (!p.getGameMode().equals((Object)GameMode.CREATIVE)) {
            return;
        }
        if (p.hasPermission("creativemanager.bypass.blockcopy")) {
            return;
        }
        final ItemStack i = e.getCurrentItem();
        if (i != null) {
            e.setCurrentItem(new ItemStack(i.getType()));
        }
        else {
            e.setCurrentItem((ItemStack)null);
        }
    }
}
