// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.utils;

import java.util.Iterator;
import de.tr7zw.nbtapi.NBTItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import main.java.me.dniym.IllegalStack;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;

public class SlimefunCompat
{
    public static boolean isValid(final Inventory inv) {
        return true;
    }
    
    public static boolean isValid(final ItemStack is, final Enchantment en) {
        if (is == null) {
            return false;
        }
        if (IllegalStack.isSlimeFun()) {
            final SlimefunItem sfi = SlimefunItem.getByItem(is);
            if (sfi != null) {
                final ItemStack sfiBase = sfi.getItem();
                return sfiBase.containsEnchantment(en);
            }
        }
        if (IllegalStack.isClueScrolls() && IllegalStack.isNbtAPI() && is.hasItemMeta()) {
            final NBTItem nbti = new NBTItem(is);
            for (final String key : nbti.getKeys()) {
                if (key.contains("ClueScrolls")) {
                    return true;
                }
            }
        }
        return false;
    }
}
