// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.inventory;

import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ObjectArrays;
import java.util.Iterator;
import org.bukkit.inventory.PlayerInventory;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import org.bukkit.entity.Player;

public final class InventoryUtil
{
    private static final String INVENTORY_IDENTIFIER = "INVENTORY";
    private static final String ARMOR_IDENTIFIER = "ARMOR";
    private static final String SECOND_HOTBAR_IDENTIFIER = "SECOND_HOTBAR";
    
    private InventoryUtil() {
    }
    
    public static void addToMap(final Player player, final Map<String, Map<Integer, ItemStack>> items) {
        final PlayerInventory inventory = player.getInventory();
        final Map<Integer, ItemStack> contents = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < inventory.getSize(); ++i) {
            final ItemStack itemStack = inventory.getItem(i);
            if (itemStack != null) {
                if (itemStack.getType() != Material.AIR) {
                    if (!GeneralMethods.isMagicItem(itemStack)) {
                        contents.put(i, itemStack.clone());
                    }
                }
            }
        }
        items.put("INVENTORY", contents);
        final Map<Integer, ItemStack> armorContents = new HashMap<Integer, ItemStack>();
        for (int j = inventory.getArmorContents().length - 1; j >= 0; --j) {
            final ItemStack itemStack2 = inventory.getArmorContents()[j];
            if (itemStack2 != null) {
                if (itemStack2.getType() != Material.AIR) {
                    armorContents.put(4 - j, inventory.getArmorContents()[j].clone());
                }
            }
        }
        items.put("ARMOR", armorContents);
        final ItemStack[] secondHotbar = ProjectKorra.getSecondHotbarService().getSavedHotbarItems(player);
        final Map<Integer, ItemStack> secondHotbarContents = new HashMap<Integer, ItemStack>();
        for (int k = 0; k < secondHotbar.length; ++k) {
            final ItemStack itemStack3 = secondHotbar[k];
            if (itemStack3 != null) {
                if (itemStack3.getType() != Material.AIR) {
                    if (!GeneralMethods.isMagicItem(itemStack3)) {
                        secondHotbarContents.put(k, itemStack3.clone());
                    }
                }
            }
        }
        items.put("SECOND_HOTBAR", secondHotbarContents);
    }
    
    public static void fillFromMap(final Player player, final Map<String, Map<Integer, ItemStack>> items) {
        final PlayerInventory inventory = player.getInventory();
        final Map<Integer, ItemStack> inventoryItems = items.get("INVENTORY");
        Integer slot = null;
        if (inventoryItems != null) {
            for (final Map.Entry<Integer, ItemStack> entry : inventoryItems.entrySet()) {
                slot = entry.getKey();
                final ItemStack savedItem = entry.getValue().clone();
                final ItemStack inventoryItem = inventory.getItem((int)slot);
                inventory.setItem((int)slot, savedItem);
                if (!GeneralMethods.isMagicItem(inventoryItem)) {
                    continue;
                }
                final int emptySlot = inventory.firstEmpty();
                if (emptySlot == -1) {
                    continue;
                }
                inventory.setItem(emptySlot, inventoryItem);
            }
        }
        final Map<Integer, ItemStack> armorItems = items.get("ARMOR");
        if (armorItems != null) {
            final ItemStack[] armor = new ItemStack[4];
            armorItems.forEach((slot, item) -> armor[4 - slot] = item.clone());
            inventory.setArmorContents(armor);
        }
        final Map<Integer, ItemStack> secondHotbarItems = items.get("SECOND_HOTBAR");
        if (secondHotbarItems != null) {
            final ItemStack[] secondHotbar = new ItemStack[9];
            secondHotbarItems.forEach((slot, item) -> secondHotbar[slot] = item.clone());
            ProjectKorra.getSecondHotbarService().setSavedHotbarItems(player, secondHotbar);
        }
    }
    
    public static boolean hasItem(final Player player) {
        final PlayerInventory inventory = player.getInventory();
        for (final ItemStack item : (ItemStack[])ObjectArrays.concat((Object[])inventory.getArmorContents(), (Object[])inventory.getContents(), (Class)ItemStack.class)) {
            if (item != null && item.getType() != Material.AIR) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean addOrDrop(final Player player, final Collection<ItemStack> items) {
        if (items.isEmpty()) {
            return false;
        }
        final Map<Integer, ItemStack> result = player.getInventory().addItem((ItemStack[])items.stream().filter(Objects::nonNull).toArray(ItemStack[]::new));
        if (!result.isEmpty()) {
            result.values().forEach(item -> player.getWorld().dropItemNaturally(player.getLocation(), item));
        }
        return true;
    }
    
    public static ItemStack getItemInHand(final Player player) {
        return player.getInventory().getItem(player.getInventory().getHeldItemSlot());
    }
}
