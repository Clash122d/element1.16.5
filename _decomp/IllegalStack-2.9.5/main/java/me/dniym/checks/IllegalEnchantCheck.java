// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import java.util.Iterator;
import main.java.me.dniym.utils.SlimefunCompat;
import org.bukkit.enchantments.Enchantment;
import java.util.HashSet;
import org.bukkit.Location;
import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.enums.Msg;
import main.java.me.dniym.listeners.fListener;
import org.bukkit.Material;
import main.java.me.dniym.IllegalStack;
import org.bukkit.entity.Player;
import org.bukkit.block.Container;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class IllegalEnchantCheck
{
    public static boolean CheckForIllegalEnchants(final ItemStack itemStack, final Object obj) {
        return itemStack != null && (obj instanceof Inventory || obj instanceof Container) && isIllegallyEnchanted(itemStack, obj);
    }
    
    public static boolean CheckStorageInventory(final Inventory inv, final Player player) {
        if (!IllegalStack.hasStorage()) {
            return false;
        }
        boolean invalid = false;
        for (final ItemStack itemStack : inv.getStorageContents()) {
            if (itemStack != null && itemStack.getType() != Material.AIR && (invalid = isIllegallyEnchanted(itemStack, inv, true))) {
                fListener.getLog().append2(Msg.GenericItemRemoval.getValue(itemStack, Protections.FixIllegalEnchantmentLevels, player, "Crafting Inventory"));
            }
        }
        return invalid;
    }
    
    public static boolean isIllegallyEnchanted(final ItemStack itemStack, final Object obj) {
        return isIllegallyEnchanted(itemStack, obj, false);
    }
    
    public static boolean isIllegallyEnchanted(final ItemStack itemStack, final Object obj, final boolean silent) {
        if (itemStack == null) {
            return false;
        }
        if (Protections.FixIllegalEnchantmentLevels.isEnabled(obj) && !itemStack.getEnchantments().isEmpty()) {
            if (!Protections.OnlyFunctionInWorlds.getTxtSet().isEmpty()) {
                Location loc = null;
                if (obj instanceof Inventory) {
                    loc = ((Inventory)obj).getLocation();
                }
                else if (obj instanceof Location) {
                    loc = (Location)obj;
                }
                else if (obj instanceof Container) {
                    loc = ((Container)obj).getLocation();
                }
                if (loc != null && !Protections.OnlyFunctionInWorlds.getTxtSet().contains(loc.getWorld().getName())) {
                    return false;
                }
            }
            final HashSet<Enchantment> replace = new HashSet<Enchantment>();
            for (final Enchantment enchantment : itemStack.getEnchantments().keySet()) {
                if (itemStack.getEnchantmentLevel(enchantment) > enchantment.getMaxLevel()) {
                    if (SlimefunCompat.isValid(itemStack, enchantment)) {
                        continue;
                    }
                    if (IllegalStack.isEpicRename() && (enchantment == Enchantment.LURE || enchantment == Enchantment.ARROW_INFINITE) && itemStack.getEnchantmentLevel(enchantment) == 4341) {
                        continue;
                    }
                    if (Protections.EnchantedItemWhitelist.isWhitelisted(itemStack)) {
                        break;
                    }
                    if (Protections.CustomEnchantOverride.isAllowedEnchant(enchantment, itemStack.getEnchantmentLevel(enchantment))) {
                        continue;
                    }
                    if (Protections.DestroyIllegallyEnchantedItemsInstead.isEnabled(obj)) {
                        if (!silent) {
                            fListener.getLog().append(Msg.DestroyedEnchantedItem.getValue(obj, itemStack, enchantment), Protections.DestroyIllegallyEnchantedItemsInstead);
                        }
                        itemStack.setType(Material.AIR);
                        return true;
                    }
                    if (enchantment.canEnchantItem(itemStack)) {
                        if (silent) {
                            continue;
                        }
                        fListener.getLog().append(Msg.IllegalEnchantLevel.getValue(obj, itemStack, enchantment), Protections.FixIllegalEnchantmentLevels);
                    }
                    else {
                        if (!silent) {
                            fListener.getLog().append2(Msg.IllegalEnchantType.getValue(obj, itemStack, enchantment));
                        }
                        replace.add(enchantment);
                    }
                }
                else {
                    if (enchantment.canEnchantItem(itemStack)) {
                        continue;
                    }
                    if (SlimefunCompat.isValid(itemStack, enchantment)) {
                        continue;
                    }
                    replace.add(enchantment);
                    if (silent) {
                        continue;
                    }
                    fListener.getLog().append2(Msg.IllegalEnchantType.getValue(obj, itemStack, enchantment));
                }
            }
            for (final Enchantment en : replace) {
                itemStack.removeEnchantment(en);
                if (en.canEnchantItem(itemStack)) {
                    itemStack.addEnchantment(en, en.getMaxLevel());
                }
            }
        }
        return false;
    }
}
