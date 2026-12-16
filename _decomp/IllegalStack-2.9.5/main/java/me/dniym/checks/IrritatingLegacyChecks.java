// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.checks;

import java.util.ListIterator;
import org.bukkit.block.BlockState;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.Location;
import java.util.Iterator;
import main.java.me.dniym.IllegalStack;
import main.java.me.dniym.utils.SlimefunCompat;
import org.bukkit.enchantments.Enchantment;
import main.java.me.dniym.enums.Protections;
import org.bukkit.inventory.ItemStack;

public class IrritatingLegacyChecks
{
    public static boolean isIllegallyEnchanted(final ItemStack itemStack) {
        if (itemStack == null) {
            return false;
        }
        if (Protections.FixIllegalEnchantmentLevels.isEnabled() && !itemStack.getEnchantments().isEmpty()) {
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
                    return true;
                }
                else {
                    if (enchantment.canEnchantItem(itemStack)) {
                        continue;
                    }
                    if (SlimefunCompat.isValid(itemStack, enchantment)) {
                        continue;
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean CheckItem(final ItemStack item, final Location location) {
        boolean cancel = false;
        if (item.hasItemMeta() && IllegalStack.hasShulkers()) {
            final BlockStateMeta blockStateMeta = (BlockStateMeta)item.getItemMeta();
            if (blockStateMeta.getBlockState() instanceof ShulkerBox) {
                final ShulkerBox shulker = (ShulkerBox)blockStateMeta.getBlockState();
                for (final ItemStack itemStack : shulker.getInventory().getContents()) {
                    boolean overstacked = false;
                    boolean illegalEnchanted = false;
                    if (Protections.RemoveOverstackedItems.isEnabled()) {
                        overstacked = CheckContainer(itemStack, location);
                    }
                    if (Protections.FixIllegalEnchantmentLevels.isEnabled()) {
                        illegalEnchanted = isIllegallyEnchanted(itemStack);
                    }
                    if (overstacked || illegalEnchanted) {
                        cancel = true;
                        break;
                    }
                }
            }
        }
        else {
            cancel = CheckForOverstackedItems(item);
        }
        return cancel;
    }
    
    private static boolean CheckForOverstackedItems(final ItemStack item) {
        return item.getAmount() > item.getType().getMaxStackSize();
    }
    
    public static boolean CheckContainer(final ItemStack itemStack, final Location loc) {
        return itemStack != null && itemStack.getAmount() > itemStack.getMaxStackSize() && !Protections.AllowStack.isWhitelisted(itemStack.getType().name(), null);
    }
    
    public static boolean CheckContainer(final Block block) {
        final BlockState blockState = block.getState();
        boolean invalid = false;
        if (blockState instanceof InventoryHolder) {
            for (final ItemStack itemStack : ((InventoryHolder)blockState).getInventory()) {
                if (itemStack != null && CheckItem(itemStack, block.getLocation())) {
                    Scheduler.runTaskLater((Plugin)IllegalStack.getPlugin(), () -> ((InventoryHolder)blockState).getInventory().removeItem(new ItemStack[] { itemStack }), 2L, blockState.getLocation());
                    invalid = true;
                }
            }
        }
        return invalid;
    }
}
