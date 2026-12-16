// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.craftbukkit;

import com.earth2me.essentials.utils.VersionUtil;
import com.earth2me.essentials.utils.MaterialUtil;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class Inventories
{
    private static final int HELM_SLOT = 39;
    private static final int CHEST_SLOT = 38;
    private static final int LEG_SLOT = 37;
    private static final int BOOT_SLOT = 36;
    private static final boolean HAS_OFFHAND;
    private static final int INVENTORY_SIZE;
    
    private Inventories() {
    }
    
    public static ItemStack getItemInHand(final Player player) {
        if (!Inventories.HAS_OFFHAND) {
            return player.getInventory().getItemInHand();
        }
        final PlayerInventory inventory = player.getInventory();
        final ItemStack main = inventory.getItemInMainHand();
        return isEmpty(main) ? inventory.getItemInOffHand() : main;
    }
    
    public static ItemStack getItemInMainHand(final Player player) {
        if (!Inventories.HAS_OFFHAND) {
            return player.getInventory().getItemInHand();
        }
        return player.getInventory().getItemInMainHand();
    }
    
    public static void setItemInMainHand(final Player player, final ItemStack stack) {
        if (Inventories.HAS_OFFHAND) {
            player.getInventory().setItemInMainHand(stack);
        }
        else {
            player.setItemInHand(stack);
        }
    }
    
    public static void setItemInMainHand(final EntityEquipment entityEquipment, final ItemStack stack) {
        if (Inventories.HAS_OFFHAND) {
            entityEquipment.setItemInMainHand(stack);
        }
        else {
            entityEquipment.setItemInHand(stack);
        }
    }
    
    public static void setItemInMainHandDropChance(final EntityEquipment entityEquipment, final float chance) {
        if (Inventories.HAS_OFFHAND) {
            entityEquipment.setItemInMainHandDropChance(chance);
        }
        else {
            entityEquipment.setItemInHandDropChance(chance);
        }
    }
    
    public static boolean containsAtLeast(final Player player, final ItemStack item, int amount) {
        for (final ItemStack invItem : player.getInventory().getContents()) {
            if (!isEmpty(invItem)) {
                if (invItem.isSimilar(item)) {
                    amount -= invItem.getAmount();
                    if (amount <= 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static boolean hasSpace(final Player player, final int maxStack, final boolean includeArmor, ItemStack... items) {
        items = normalizeItems(cloneItems(items));
        final InventoryData inventoryData = parseInventoryData((Inventory)player.getInventory(), items, maxStack, includeArmor);
        final List<Integer> emptySlots = inventoryData.getEmptySlots();
        for (final ItemStack item : items) {
            if (!isEmpty(item)) {
                final int itemMax = Math.max(maxStack, item.getMaxStackSize());
                final List<Integer> partialSlots = inventoryData.getPartialSlots().get(item);
                while (true) {
                    if (partialSlots == null || partialSlots.isEmpty()) {
                        if (emptySlots.isEmpty()) {
                            return false;
                        }
                        emptySlots.remove(0);
                        if (item.getAmount() <= itemMax) {
                            break;
                        }
                        item.setAmount(item.getAmount() - itemMax);
                    }
                    else {
                        final int slot = partialSlots.remove(0);
                        ItemStack existing = player.getInventory().getItem(slot);
                        if (isEmpty(existing)) {
                            existing = item.clone();
                            existing.setAmount(0);
                        }
                        final int amount = item.getAmount();
                        final int existingAmount = existing.getAmount();
                        if (amount + existingAmount <= itemMax) {
                            break;
                        }
                        item.setAmount(amount + existingAmount - itemMax);
                    }
                }
            }
        }
        return true;
    }
    
    public static Map<Integer, ItemStack> addItem(final Player player, final ItemStack... items) {
        return addItem(player, 0, false, items);
    }
    
    public static Map<Integer, ItemStack> addItem(final Player player, final int maxStack, final ItemStack... items) {
        return addItem(player, maxStack, false, items);
    }
    
    public static Map<Integer, ItemStack> addItem(final Player player, final int maxStack, final boolean allowArmor, ItemStack... items) {
        items = normalizeItems(cloneItems(items));
        final Map<Integer, ItemStack> leftover = new HashMap<Integer, ItemStack>();
        final InventoryData inventoryData = parseInventoryData((Inventory)player.getInventory(), items, maxStack, allowArmor);
        final List<Integer> emptySlots = inventoryData.getEmptySlots();
        for (int i = 0; i < items.length; ++i) {
            final ItemStack item = items[i];
            if (!isEmpty(item)) {
                final int itemMax = Math.max(maxStack, item.getMaxStackSize());
                final List<Integer> partialSlots = inventoryData.getPartialSlots().get(item);
                while (true) {
                    if (partialSlots == null || partialSlots.isEmpty()) {
                        if (emptySlots.isEmpty()) {
                            leftover.put(i, item);
                            break;
                        }
                        final int slot = emptySlots.remove(0);
                        if (item.getAmount() <= itemMax) {
                            player.getInventory().setItem(slot, item);
                            break;
                        }
                        final ItemStack split = item.clone();
                        split.setAmount(itemMax);
                        player.getInventory().setItem(slot, split);
                        item.setAmount(item.getAmount() - itemMax);
                    }
                    else {
                        final int slot = partialSlots.remove(0);
                        ItemStack existing = player.getInventory().getItem(slot);
                        if (isEmpty(existing)) {
                            existing = item.clone();
                            existing.setAmount(0);
                        }
                        final int amount = item.getAmount();
                        final int existingAmount = existing.getAmount();
                        if (amount + existingAmount <= itemMax) {
                            existing.setAmount(amount + existingAmount);
                            player.getInventory().setItem(slot, existing);
                            break;
                        }
                        existing.setAmount(itemMax);
                        player.getInventory().setItem(slot, existing);
                        item.setAmount(amount + existingAmount - itemMax);
                    }
                }
            }
        }
        return leftover;
    }
    
    public static ItemStack[] getInventory(final Player player, final boolean includeArmor) {
        final ItemStack[] items = new ItemStack[Inventories.INVENTORY_SIZE];
        for (int i = 0; i < items.length; ++i) {
            if (!includeArmor && isArmorSlot(i)) {
                items[i] = null;
            }
            else {
                items[i] = player.getInventory().getItem(i);
            }
        }
        return items;
    }
    
    public static void removeItemExact(final Player player, final ItemStack toRemove, final boolean includeArmor) {
        removeItems(player, itemStack -> itemStack.equals((Object)toRemove), includeArmor);
    }
    
    public static int removeItemSimilar(final Player player, final ItemStack toRemove, final boolean includeArmor) {
        return removeItems(player, itemStack -> itemStack.isSimilar(toRemove), includeArmor);
    }
    
    public static int removeItems(final Player player, final Predicate<ItemStack> removePredicate, final boolean includeArmor) {
        int removedAmount = 0;
        final ItemStack[] items = player.getInventory().getContents();
        for (int i = 0; i < items.length; ++i) {
            if (includeArmor || !isArmorSlot(i)) {
                final ItemStack item = items[i];
                if (!isEmpty(item)) {
                    if (removePredicate.test(item)) {
                        removedAmount += item.getAmount();
                        item.setAmount(0);
                        player.getInventory().setItem(i, item);
                    }
                }
            }
        }
        return removedAmount;
    }
    
    public static boolean removeItemAmount(final Player player, final ItemStack toRemove, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        final List<Integer> clearSlots = new ArrayList<Integer>();
        final ItemStack[] items = player.getInventory().getContents();
        for (int i = 0; i < items.length; ++i) {
            final ItemStack item = items[i];
            if (!isEmpty(item)) {
                if (item.isSimilar(toRemove)) {
                    if (item.getAmount() >= amount) {
                        item.setAmount(item.getAmount() - amount);
                        player.getInventory().setItem(i, item);
                        for (final int slot : clearSlots) {
                            clearSlot(player, slot);
                        }
                        return true;
                    }
                    amount -= item.getAmount();
                    clearSlots.add(i);
                    if (amount == 0) {
                        for (final int slot : clearSlots) {
                            clearSlot(player, slot);
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public static void clearSlot(final Player player, final int slot) {
        final ItemStack item = player.getInventory().getItem(slot);
        if (!isEmpty(item)) {
            item.setAmount(0);
            player.getInventory().setItem(slot, item);
        }
    }
    
    public static void setSlot(final Player inventory, final int slot, final ItemStack item) {
        inventory.getInventory().setItem(slot, item);
    }
    
    private static ItemStack[] normalizeItems(final ItemStack[] items) {
        if (items.length <= 1) {
            return items;
        }
        final ItemStack[] normalizedItems = new ItemStack[items.length];
        int nextNormalizedIndex = 0;
        for (final ItemStack item : items) {
            Label_0118: {
                if (!isEmpty(item)) {
                    for (final ItemStack normalizedItem : normalizedItems) {
                        if (!isEmpty(normalizedItem)) {
                            if (item.isSimilar(normalizedItem)) {
                                normalizedItem.setAmount(normalizedItem.getAmount() + item.getAmount());
                                break Label_0118;
                            }
                        }
                    }
                    normalizedItems[nextNormalizedIndex++] = item;
                }
            }
        }
        return normalizedItems;
    }
    
    private static ItemStack[] cloneItems(final ItemStack[] items) {
        final ItemStack[] clonedItems = new ItemStack[items.length];
        for (int i = 0; i < items.length; ++i) {
            final ItemStack item = items[i];
            if (!isEmpty(item)) {
                clonedItems[i] = item.clone();
            }
        }
        return clonedItems;
    }
    
    private static InventoryData parseInventoryData(final Inventory inventory, final ItemStack[] items, final int maxStack, final boolean includeArmor) {
        final ItemStack[] inventoryContents = inventory.getContents();
        final List<Integer> emptySlots = new ArrayList<Integer>();
        final HashMap<ItemStack, List<Integer>> partialSlots = new HashMap<ItemStack, List<Integer>>();
        for (int i = 0; i < inventoryContents.length; ++i) {
            if (includeArmor || !isArmorSlot(i)) {
                final ItemStack invItem = inventoryContents[i];
                if (isEmpty(invItem)) {
                    emptySlots.add(i);
                }
                else {
                    for (final ItemStack newItem : items) {
                        if (invItem.getAmount() < Math.max(maxStack, invItem.getMaxStackSize()) && invItem.isSimilar(newItem)) {
                            partialSlots.computeIfAbsent(newItem, k -> new ArrayList()).add(i);
                        }
                    }
                }
            }
        }
        if (includeArmor) {
            ItemStack helm = null;
            ItemStack chest = null;
            ItemStack legs = null;
            ItemStack boots = null;
            for (final ItemStack item : items) {
                if (!isEmpty(item)) {
                    if (helm == null && MaterialUtil.isHelmet(item.getType())) {
                        helm = item;
                        if (emptySlots.contains(39)) {
                            partialSlots.computeIfAbsent(helm, k -> new ArrayList()).add(39);
                        }
                    }
                    else if (chest == null && MaterialUtil.isChestplate(item.getType())) {
                        chest = item;
                        if (emptySlots.contains(38)) {
                            partialSlots.computeIfAbsent(chest, k -> new ArrayList()).add(38);
                        }
                    }
                    else if (legs == null && MaterialUtil.isLeggings(item.getType())) {
                        legs = item;
                        if (emptySlots.contains(37)) {
                            partialSlots.computeIfAbsent(legs, k -> new ArrayList()).add(37);
                        }
                    }
                    else if (boots == null && MaterialUtil.isBoots(item.getType())) {
                        boots = item;
                        if (emptySlots.contains(36)) {
                            partialSlots.computeIfAbsent(boots, k -> new ArrayList()).add(36);
                        }
                    }
                }
            }
            emptySlots.remove((Object)39);
            emptySlots.remove((Object)38);
            emptySlots.remove((Object)37);
            emptySlots.remove((Object)36);
        }
        return new InventoryData(emptySlots, partialSlots);
    }
    
    private static boolean isEmpty(final ItemStack stack) {
        return stack == null || MaterialUtil.isAir(stack.getType());
    }
    
    private static boolean isArmorSlot(final int slot) {
        return slot == 39 || slot == 38 || slot == 37 || slot == 36;
    }
    
    static {
        HAS_OFFHAND = VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_9_R01);
        INVENTORY_SIZE = (Inventories.HAS_OFFHAND ? 41 : 40);
    }
}
