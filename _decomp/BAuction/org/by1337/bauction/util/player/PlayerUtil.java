// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.player;

import java.util.Collection;
import java.util.ArrayList;
import org.by1337.bauction.Main;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public class PlayerUtil
{
    public static void giveItems(final Player player, final ItemStack... itemStack) {
        Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> new ArrayList(player.getInventory().addItem(itemStack).values()).forEach(i -> player.getWorld().dropItem(player.getLocation(), i)), 0L);
    }
}
