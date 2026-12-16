// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import java.util.HashMap;
import org.bukkit.Material;
import com.janboerman.invsee.utils.Ref;
import java.util.List;
import java.util.function.Function;
import net.minecraft.server.v1_12_R1.ItemStack;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.Iterator;
import net.minecraft.server.v1_12_R1.InventoryMerchant;
import org.bukkit.inventory.Inventory;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftItemStack;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventoryMerchant;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventoryEnchanting;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventoryAnvil;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import net.minecraft.server.v1_12_R1.InventoryCrafting;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventoryCrafting;
import java.util.Objects;
import org.bukkit.inventory.InventoryView;
import net.minecraft.server.v1_12_R1.IInventory;
import com.janboerman.invsee.spigot.internal.inventory.MainInventory;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventory;

public class MainBukkitInventory extends CraftInventory implements MainInventory<MainNmsInventory, MainBukkitInventory>
{
    protected MainBukkitInventory(final MainNmsInventory nmsInventory) {
        super((IInventory)nmsInventory);
    }
    
    public MainNmsInventory getInventory() {
        return (MainNmsInventory)super.getInventory();
    }
    
    public void watch(final InventoryView targetPlayerView) {
        Objects.requireNonNull(targetPlayerView, "targetPlayerView cannot be null");
        PlaceholderGroup placeholderGroup = null;
        final MainNmsInventory nms = this.getInventory();
        final Inventory top = targetPlayerView.getTopInventory();
        if (top instanceof CraftInventoryCrafting) {
            final InventoryCrafting targetCrafting = (InventoryCrafting)((CraftInventoryCrafting)top).getInventory();
            nms.personalContents = targetCrafting.getContents();
            placeholderGroup = PlaceholderGroup.CRAFTING;
        }
        else if (top instanceof CraftInventoryAnvil) {
            final IInventory repairItems = ((CraftInventoryAnvil)top).getInventory();
            nms.personalContents = repairItems.getContents();
            placeholderGroup = PlaceholderGroup.ANVIL;
        }
        else if (top instanceof CraftInventoryEnchanting) {
            final IInventory enchantItems = ((CraftInventoryEnchanting)top).getInventory();
            nms.personalContents = enchantItems.getContents();
            placeholderGroup = PlaceholderGroup.ENCHANTING;
        }
        else if (top instanceof CraftInventoryMerchant) {
            final InventoryMerchant merchantItems = ((CraftInventoryMerchant)top).getInventory();
            nms.personalContents = merchantItems.getContents().subList(0, 2);
            placeholderGroup = PlaceholderGroup.MERCHANT;
        }
        for (final HumanEntity viewer : this.getViewers()) {
            final CraftPlayer spectator;
            if (viewer instanceof CraftPlayer && (spectator = (CraftPlayer)viewer).getOpenInventory() instanceof MainBukkitInventoryView) {
                final MainBukkitInventoryView view = (MainBukkitInventoryView)spectator.getOpenInventory();
                final CreationOptions<PlayerInventorySlot> creationOptions = view.nms.creationOptions;
                final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
                final PlaceholderPalette palette = creationOptions.getPlaceholderPalette();
                for (int i = PlayerInventorySlot.PERSONAL_00.defaultIndex(); i <= PlayerInventorySlot.PERSONAL_08.defaultIndex(); ++i) {
                    final Integer rawIndex = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
                    if (rawIndex != null) {
                        final ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, placeholderGroup);
                        InvseeImpl.sendItemChange(spectator.getHandle(), rawIndex, stack);
                    }
                    else {
                        InvseeImpl.sendItemChange(spectator.getHandle(), i, CraftItemStack.asNMSCopy(palette.inaccessible()));
                    }
                }
            }
        }
    }
    
    public void unwatch() {
        final MainNmsInventory nms = this.getInventory();
        nms.personalContents = nms.playerCraftingContents;
        for (final HumanEntity viewer : this.getViewers()) {
            final CraftPlayer spectator;
            if (viewer instanceof CraftPlayer && (spectator = (CraftPlayer)viewer).getOpenInventory() instanceof MainBukkitInventoryView) {
                final MainBukkitInventoryView view = (MainBukkitInventoryView)spectator.getOpenInventory();
                final CreationOptions<PlayerInventorySlot> creationOptions = view.nms.creationOptions;
                final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
                final PlaceholderPalette palette = creationOptions.getPlaceholderPalette();
                for (int i = PlayerInventorySlot.PERSONAL_00.defaultIndex(); i <= PlayerInventorySlot.PERSONAL_08.defaultIndex(); ++i) {
                    final Integer rawIndex = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
                    if (rawIndex != null) {
                        final ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, PlaceholderGroup.CRAFTING);
                        InvseeImpl.sendItemChange(spectator.getHandle(), rawIndex, stack);
                    }
                    else {
                        InvseeImpl.sendItemChange(spectator.getHandle(), i, CraftItemStack.asNMSCopy(palette.inaccessible()));
                    }
                }
            }
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getStorageContents() {
        return (org.bukkit.inventory.ItemStack[])this.getInventory().storageContents.stream().map(CraftItemStack::asCraftMirror).toArray(org.bukkit.inventory.ItemStack[]::new);
    }
    
    public void setStorageContents(final org.bukkit.inventory.ItemStack[] storageContents) {
        Objects.requireNonNull(storageContents, "storageContents cannot be null");
        final int storageContentsSize = this.getInventory().storageContents.size();
        if (storageContents.length != storageContentsSize) {
            throw new IllegalArgumentException("storage contents must be of length " + storageContentsSize);
        }
        for (int i = 0; i < storageContentsSize; ++i) {
            this.getInventory().storageContents.set(i, (Object)CraftItemStack.asNMSCopy(storageContents[i]));
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getArmourContents() {
        return (org.bukkit.inventory.ItemStack[])this.getInventory().armourContents.stream().map(CraftItemStack::asCraftMirror).toArray(org.bukkit.inventory.ItemStack[]::new);
    }
    
    public void setArmourContents(final org.bukkit.inventory.ItemStack[] armourContents) {
        Objects.requireNonNull(armourContents, "armourContents cannot be null");
        final int armourContententsSize = this.getInventory().armourContents.size();
        if (armourContents.length != armourContententsSize) {
            throw new IllegalArgumentException("armourContents must be of length " + armourContententsSize);
        }
        for (int i = 0; i < armourContententsSize; ++i) {
            this.getInventory().armourContents.set(i, (Object)CraftItemStack.asNMSCopy(armourContents[i]));
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getOffHandContents() {
        return (org.bukkit.inventory.ItemStack[])this.getInventory().offHand.stream().map(CraftItemStack::asCraftMirror).toArray(org.bukkit.inventory.ItemStack[]::new);
    }
    
    public void setOffHandContents(final org.bukkit.inventory.ItemStack[] offHand) {
        Objects.requireNonNull(offHand, "offHand cannot be null");
        final int offHandContentsSize = this.getInventory().offHand.size();
        if (offHand.length != offHandContentsSize) {
            throw new IllegalArgumentException("offHand must be of length " + offHandContentsSize);
        }
        for (int i = 0; i < offHandContentsSize; ++i) {
            this.getInventory().offHand.set(i, (Object)CraftItemStack.asNMSCopy(offHand[i]));
        }
    }
    
    public void setPersonalContents(final org.bukkit.inventory.ItemStack[] craftingContents) {
        Objects.requireNonNull(craftingContents, "craftingContents cannot be null");
        final MainNmsInventory nms = this.getInventory();
        final List<ItemStack> nmsCraftingItems = nms.personalContents;
        if (nmsCraftingItems != null) {
            final int craftingContentsSize = nmsCraftingItems.size();
            if (craftingContents.length != craftingContentsSize) {
                throw new IllegalArgumentException("craftingContents must be of length " + craftingContentsSize);
            }
            for (int i = 0; i < craftingContentsSize; ++i) {
                nmsCraftingItems.set(i, CraftItemStack.asNMSCopy(craftingContents[i]));
            }
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getPersonalContents() {
        final List<ItemStack> nmsCraftingItems = this.getInventory().personalContents;
        if (nmsCraftingItems != null) {
            final int craftingContentsSize = nmsCraftingItems.size();
            final org.bukkit.inventory.ItemStack[] result = new org.bukkit.inventory.ItemStack[craftingContentsSize];
            for (int i = 0; i < craftingContentsSize; ++i) {
                result[i] = (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror((ItemStack)nmsCraftingItems.get(i));
            }
            return result;
        }
        return new org.bukkit.inventory.ItemStack[0];
    }
    
    public int getPersonalContentsSize() {
        final List<ItemStack> nmsCraftingItems = this.getInventory().personalContents;
        if (nmsCraftingItems != null) {
            return nmsCraftingItems.size();
        }
        return 0;
    }
    
    public void setCursorContents(final org.bukkit.inventory.ItemStack cursor) {
        final Ref<ItemStack> onCursor = this.getInventory().onCursor;
        if (onCursor != null) {
            onCursor.set(CraftItemStack.asNMSCopy(cursor));
        }
    }
    
    public org.bukkit.inventory.ItemStack getCursorContents() {
        final Ref<ItemStack> onCursor = this.getInventory().onCursor;
        if (onCursor != null) {
            return (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror((ItemStack)onCursor.get());
        }
        return null;
    }
    
    public int first(final org.bukkit.inventory.ItemStack stack) {
        return this.first(stack, true);
    }
    
    public int first(final org.bukkit.inventory.ItemStack stack, final boolean withAmount) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null) {
                if (withAmount) {
                    if (item.equals((Object)stack)) {
                        return slot;
                    }
                }
                else if (item.isSimilar(stack)) {
                    return slot;
                }
            }
            else if (stack == null) {
                return slot;
            }
        }
        return -1;
    }
    
    public int first(final Material material) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                return slot;
            }
        }
        return -1;
    }
    
    public int first(final int materialId) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstEmpty() {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item == null || item.getAmount() == 0 || item.getType() == Material.AIR) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstPartial(final int materialId) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId && item.getAmount() < item.getMaxStackSize()) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstPartial(final Material material) {
        if (material == null) {
            return -1;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material && item.getAmount() < item.getMaxStackSize()) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstPartial(org.bukkit.inventory.ItemStack item) {
        if (item == null) {
            return -1;
        }
        item = (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftCopy(item);
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack cItem = this.getItem(slot);
            if (cItem != null && cItem.getAmount() < cItem.getMaxStackSize() && cItem.isSimilar(item)) {
                return slot;
            }
        }
        return -1;
    }
    
    public boolean contains(final int materialId) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final Material material) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final org.bukkit.inventory.ItemStack stack) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final int materialId, int amount) {
        if (amount <= 0) {
            return true;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId && (amount -= item.getAmount()) <= 0) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final Material material, int amount) {
        if (amount <= 0) {
            return true;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material && (amount -= item.getAmount()) <= 0) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final org.bukkit.inventory.ItemStack stack, final int count) {
        if (count <= 0) {
            return true;
        }
        int encountered = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack) && ++encountered >= count) {
                return true;
            }
        }
        return false;
    }
    
    public boolean containsAtLeast(final org.bukkit.inventory.ItemStack stack, final int amount) {
        if (amount <= 0) {
            return true;
        }
        if (stack == null) {
            return false;
        }
        int encountered = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.isSimilar(stack)) {
                encountered += item.getAmount();
                if (encountered >= amount) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public HashMap<Integer, org.bukkit.inventory.ItemStack> all(final int materialId) {
        final HashMap<Integer, org.bukkit.inventory.ItemStack> slots = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId) {
                slots.put(slot, item);
            }
        }
        return slots;
    }
    
    public HashMap<Integer, org.bukkit.inventory.ItemStack> all(final Material material) {
        final HashMap<Integer, org.bukkit.inventory.ItemStack> slots = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                slots.put(slot, item);
            }
        }
        return slots;
    }
    
    public HashMap<Integer, org.bukkit.inventory.ItemStack> all(final org.bukkit.inventory.ItemStack stack) {
        final HashMap<Integer, org.bukkit.inventory.ItemStack> slots = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack)) {
                slots.put(slot, item);
            }
        }
        return slots;
    }
    
    public HashMap<Integer, org.bukkit.inventory.ItemStack> addItem(final org.bukkit.inventory.ItemStack[] items) {
        assert items != null;
        final HashMap<Integer, org.bukkit.inventory.ItemStack> leftOvers = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        for (int i = 0; i < items.length; ++i) {
            final org.bukkit.inventory.ItemStack leftOver = this.addItem(items[i]);
            if (leftOver != null && leftOver.getAmount() > 0) {
                leftOvers.put(i, leftOver);
            }
        }
        return leftOvers;
    }
    
    private org.bukkit.inventory.ItemStack addItem(final org.bukkit.inventory.ItemStack itemStack) {
        if (itemStack == null || itemStack.getAmount() == 0) {
            return null;
        }
        final org.bukkit.inventory.ItemStack[] storageContents = this.getStorageContents();
        addItem(storageContents, itemStack, this.getMaxStackSize());
        this.setStorageContents(storageContents);
        if (itemStack.getAmount() == 0) {
            return null;
        }
        final org.bukkit.inventory.ItemStack[] armourContents = this.getArmourContents();
        addItem(armourContents, itemStack, this.getMaxStackSize());
        this.setArmourContents(armourContents);
        if (itemStack.getAmount() == 0) {
            return null;
        }
        final org.bukkit.inventory.ItemStack[] offHand = this.getOffHandContents();
        addItem(offHand, itemStack, this.getMaxStackSize());
        this.setOffHandContents(offHand);
        return itemStack;
    }
    
    private static void addItem(final org.bukkit.inventory.ItemStack[] contents, final org.bukkit.inventory.ItemStack add, final int inventoryMaxStackSize) {
        assert contents != null && add != null;
        for (int i = 0; i < contents.length && add.getAmount() > 0; ++i) {
            final org.bukkit.inventory.ItemStack existingStack = contents[i];
            if (existingStack != null && existingStack.isSimilar(add)) {
                final int maxStackSizeForThisItem = Math.min(inventoryMaxStackSize, Math.max(existingStack.getMaxStackSize(), add.getAmount()));
                if (existingStack.getAmount() < maxStackSizeForThisItem) {
                    final int maxMergeAmount = Math.min(maxStackSizeForThisItem - existingStack.getAmount(), add.getAmount());
                    if (maxMergeAmount > 0) {
                        if (add.getAmount() <= maxMergeAmount) {
                            existingStack.setAmount(existingStack.getAmount() + add.getAmount());
                            add.setAmount(0);
                        }
                        else {
                            assert maxStackSizeForThisItem == existingStack.getAmount() + maxMergeAmount;
                            existingStack.setAmount(maxStackSizeForThisItem);
                            add.setAmount(add.getAmount() - maxMergeAmount);
                        }
                    }
                }
            }
        }
        final int maxStackSizeForThisItem2 = Math.min(inventoryMaxStackSize, Math.max(add.getMaxStackSize(), add.getAmount()));
        for (int j = 0; j < contents.length && add.getAmount() > 0; ++j) {
            if (contents[j] == null || contents[j].getAmount() == 0 || contents[j].getType() == Material.AIR) {
                if (add.getAmount() <= maxStackSizeForThisItem2) {
                    contents[j] = add.clone();
                    add.setAmount(0);
                }
                else {
                    final org.bukkit.inventory.ItemStack clone = add.clone();
                    clone.setAmount(maxStackSizeForThisItem2);
                    contents[j] = clone;
                    add.setAmount(add.getAmount() - maxStackSizeForThisItem2);
                }
            }
        }
    }
    
    public void remove(final int materialId) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getTypeId() == materialId) {
                this.clear(slot);
            }
        }
    }
    
    public void remove(final Material material) {
        if (material == null) {
            return;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material) {
                this.clear(slot);
            }
        }
    }
    
    public void remove(final org.bukkit.inventory.ItemStack stack) {
        if (stack == null) {
            return;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (item != null && item.equals((Object)stack)) {
                this.clear(slot);
            }
        }
    }
    
    public HashMap<Integer, org.bukkit.inventory.ItemStack> removeItem(final org.bukkit.inventory.ItemStack... items) {
        assert items != null;
        final HashMap<Integer, org.bukkit.inventory.ItemStack> leftOvers = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        for (int i = 0; i < items.length; ++i) {
            final org.bukkit.inventory.ItemStack leftOver = this.removeItem(items[i]);
            if (leftOver != null && leftOver.getAmount() > 0) {
                leftOvers.put(i, leftOver);
            }
        }
        return leftOvers;
    }
    
    private org.bukkit.inventory.ItemStack removeItem(final org.bukkit.inventory.ItemStack remove) {
        if (remove == null || remove.getAmount() == 0) {
            return null;
        }
        for (int slot = 0; slot < this.getSize() && remove.getAmount() > 0; ++slot) {
            final org.bukkit.inventory.ItemStack existingStack = this.getItem(slot);
            if (existingStack != null && existingStack.isSimilar(remove)) {
                final int maxRemoveAmount = Math.min(existingStack.getAmount(), remove.getAmount());
                existingStack.setAmount(existingStack.getAmount() - maxRemoveAmount);
                remove.setAmount(remove.getAmount() - maxRemoveAmount);
            }
        }
        return remove;
    }
}
