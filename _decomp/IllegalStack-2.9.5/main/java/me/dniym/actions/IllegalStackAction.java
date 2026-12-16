// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.actions;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import main.java.me.dniym.events.IllegalStackActionEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import main.java.me.dniym.enums.Protections;

public class IllegalStackAction
{
    public static boolean isCompleted(final Protections protection, final Entity cause, final Block block, final ItemStack itemInHand, final Entity mount, final Inventory inventory) {
        final IllegalStackActionEvent event = new IllegalStackActionEvent(protection, cause, block, itemInHand, mount, inventory);
        Bukkit.getPluginManager().callEvent((Event)event);
        return !event.isCancelled();
    }
    
    public static boolean isCompleted(final Protections protection, final Entity entity, final Player player) {
        return isCompleted(protection, (Entity)player, null, null, entity, null);
    }
    
    public static boolean isCompleted(final Protections protection, final Player player, final Block block) {
        return isCompleted(protection, (Entity)player, block, null, null, null);
    }
    
    public static boolean isCompleted(final Protections protection, final Player player, final Block block, final ItemStack itemInHand) {
        return isCompleted(protection, (Entity)player, block, itemInHand, null, null);
    }
    
    public static boolean isCompleted(final Protections protection, final Player player) {
        return isCompleted(protection, (Entity)player, null, null, null, null);
    }
    
    public static boolean isCompleted(final Protections protection, final Entity entity, final Player player, final Block block) {
        return isCompleted(protection, (Entity)player, block, null, entity, null);
    }
    
    public static boolean isCompleted(final Protections protection, final Entity entity, final Entity mount) {
        return isCompleted(protection, entity, null, null, mount, null);
    }
    
    public static boolean isCompleted(final Protections protection, final ItemStack item, final Block block) {
        return isCompleted(protection, null, block, item, null, null);
    }
    
    public static boolean isCompleted(final Protections protection, final ItemStack item, final Inventory inventory) {
        return isCompleted(protection, null, null, item, null, inventory);
    }
}
