// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util;

import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.Inventory;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.Attribute;
import me.realized.duels.util.compat.CompatUtil;
import org.bukkit.entity.Player;

public final class PlayerUtil
{
    private static final double DEFAULT_MAX_HEALTH = 20.0;
    private static final int DEFAULT_MAX_FOOD_LEVEL = 20;
    
    private PlayerUtil() {
    }
    
    public static double getMaxHealth(final Player player) {
        if (CompatUtil.isPre1_9()) {
            return player.getMaxHealth();
        }
        final AttributeInstance attribute = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attribute == null) {
            return 20.0;
        }
        return attribute.getValue();
    }
    
    private static void setMaxHealth(final Player player) {
        player.setHealth(getMaxHealth(player));
    }
    
    public static void reset(final Player player) {
        player.setFireTicks(0);
        player.getActivePotionEffects().forEach(effect -> player.removePotionEffect(effect.getType()));
        setMaxHealth(player);
        player.setFoodLevel(20);
        player.setItemOnCursor((ItemStack)null);
        final Inventory top = player.getOpenInventory().getTopInventory();
        if (top.getType() == InventoryType.CRAFTING) {
            top.clear();
        }
        final PlayerInventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getSize(); ++slot) {
            final ItemStack itemStack = inventory.getItem(slot);
            if (!GeneralMethods.isMagicItem(itemStack)) {
                player.getInventory().clear(slot);
            }
        }
        player.getInventory().setArmorContents(new ItemStack[4]);
        final ItemStack[] savedHotBar = ProjectKorra.getSecondHotbarService().getSavedHotbarItems(player);
        for (int slot2 = 0; slot2 < savedHotBar.length; ++slot2) {
            final ItemStack itemStack2 = savedHotBar[slot2];
            if (!GeneralMethods.isMagicItem(itemStack2)) {
                savedHotBar[slot2] = null;
            }
        }
        ProjectKorra.getSecondHotbarService().setSavedHotbarItems(player, savedHotBar);
        player.updateInventory();
    }
}
