// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import java.util.HashMap;
import org.bukkit.Material;
import com.janboerman.invsee.utils.Ref;
import java.util.List;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.InventoryMerchant;
import org.bukkit.inventory.Inventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryMerchant;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryEnchanting;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftResultInventory;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import net.minecraft.server.v1_16_R3.InventoryCrafting;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventoryCrafting;
import org.bukkit.inventory.InventoryView;
import java.util.Objects;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.IInventory;
import com.janboerman.invsee.spigot.internal.inventory.Wrapper;
import com.janboerman.invsee.spigot.internal.inventory.Personal;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftInventory;

public class MainBukkitInventory extends CraftInventory implements MainSpectatorInventory, Personal, Wrapper<MainNmsInventory, MainBukkitInventory>
{
    protected MainBukkitInventory(final MainNmsInventory nmsInventory) {
        super((IInventory)nmsInventory);
    }
    
    public MainNmsInventory getInventory() {
        return (MainNmsInventory)super.getInventory();
    }
    
    public String getSpectatedPlayerName() {
        return this.getInventory().spectatedPlayerName;
    }
    
    public UUID getSpectatedPlayerId() {
        return this.getInventory().spectatedPlayerUuid;
    }
    
    public String getTitle() {
        return this.getInventory().creationOptions.getTitle().titleFor(Target.byGameProfile(this.getSpectatedPlayerId(), this.getSpectatedPlayerName()));
    }
    
    public ItemStack[] getStorageContents() {
        return (ItemStack[])this.getInventory().storageContents.stream().map(CraftItemStack::asCraftMirror).toArray(ItemStack[]::new);
    }
    
    public void setStorageContents(final ItemStack[] storageContents) {
        Objects.requireNonNull(storageContents, "storageContents cannot be null");
        final int storageContentsSize = this.getInventory().storageContents.size();
        if (storageContents.length != storageContentsSize) {
            throw new IllegalArgumentException("storageContents must be of length " + storageContentsSize);
        }
        for (int i = 0; i < storageContentsSize; ++i) {
            this.getInventory().storageContents.set(i, (Object)CraftItemStack.asNMSCopy(storageContents[i]));
        }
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
        else if (top instanceof CraftResultInventory) {
            final IInventory repairItems = ((CraftResultInventory)top).getInventory();
            nms.personalContents = repairItems.getContents();
            switch (top.getType()) {
                case ANVIL: {
                    placeholderGroup = PlaceholderGroup.ANVIL;
                    break;
                }
                case CARTOGRAPHY: {
                    placeholderGroup = PlaceholderGroup.CARTOGRAPHY;
                    break;
                }
                case GRINDSTONE: {
                    placeholderGroup = PlaceholderGroup.GRINDSTONE;
                    break;
                }
                case LOOM: {
                    placeholderGroup = PlaceholderGroup.LOOM;
                    break;
                }
                case SMITHING: {
                    placeholderGroup = PlaceholderGroup.SMITHING;
                    break;
                }
                case STONECUTTER: {
                    placeholderGroup = PlaceholderGroup.STONECUTTER;
                    break;
                }
            }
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
                        final net.minecraft.server.v1_16_R3.ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, placeholderGroup);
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
                        final net.minecraft.server.v1_16_R3.ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, PlaceholderGroup.CRAFTING);
                        InvseeImpl.sendItemChange(spectator.getHandle(), rawIndex, stack);
                    }
                    else {
                        InvseeImpl.sendItemChange(spectator.getHandle(), i, CraftItemStack.asNMSCopy(palette.inaccessible()));
                    }
                }
            }
        }
    }
    
    public ItemStack[] getArmourContents() {
        return (ItemStack[])this.getInventory().armourContents.stream().map(CraftItemStack::asCraftMirror).toArray(ItemStack[]::new);
    }
    
    public void setArmourContents(final ItemStack[] armourContents) {
        Objects.requireNonNull(armourContents, "armourContents cannot be null");
        final int armourContententsSize = this.getInventory().armourContents.size();
        if (armourContents.length != armourContententsSize) {
            throw new IllegalArgumentException("armourContents must be of length " + armourContententsSize);
        }
        for (int i = 0; i < armourContententsSize; ++i) {
            this.getInventory().armourContents.set(i, (Object)CraftItemStack.asNMSCopy(armourContents[i]));
        }
    }
    
    public ItemStack[] getOffHandContents() {
        return (ItemStack[])this.getInventory().offHand.stream().map(CraftItemStack::asCraftMirror).toArray(ItemStack[]::new);
    }
    
    public void setOffHandContents(final ItemStack[] offHand) {
        Objects.requireNonNull(offHand, "offHand cannot be null");
        final int offHandContentsSize = this.getInventory().offHand.size();
        if (offHand.length != offHandContentsSize) {
            throw new IllegalArgumentException("offHand must be of length " + offHandContentsSize);
        }
        for (int i = 0; i < offHandContentsSize; ++i) {
            this.getInventory().offHand.set(i, (Object)CraftItemStack.asNMSCopy(offHand[i]));
        }
    }
    
    public void setPersonalContents(final ItemStack[] craftingContents) {
        Objects.requireNonNull(craftingContents, "craftingContents cannot be null");
        final MainNmsInventory nms = this.getInventory();
        final List<net.minecraft.server.v1_16_R3.ItemStack> nmsCraftingItems = nms.personalContents;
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
    
    public ItemStack[] getPersonalContents() {
        final List<net.minecraft.server.v1_16_R3.ItemStack> nmsCraftingItems = this.getInventory().personalContents;
        if (nmsCraftingItems != null) {
            final int craftingContentsSize = nmsCraftingItems.size();
            final ItemStack[] result = new ItemStack[craftingContentsSize];
            for (int i = 0; i < craftingContentsSize; ++i) {
                result[i] = (ItemStack)CraftItemStack.asCraftMirror((net.minecraft.server.v1_16_R3.ItemStack)nmsCraftingItems.get(i));
            }
            return result;
        }
        return new ItemStack[0];
    }
    
    public int getPersonalContentsSize() {
        final List<net.minecraft.server.v1_16_R3.ItemStack> nmsCraftingItems = this.getInventory().personalContents;
        if (nmsCraftingItems != null) {
            return nmsCraftingItems.size();
        }
        return 0;
    }
    
    public void setCursorContents(final ItemStack cursor) {
        final Ref<net.minecraft.server.v1_16_R3.ItemStack> onCursor = this.getInventory().onCursor;
        if (onCursor != null) {
            onCursor.set(CraftItemStack.asNMSCopy(cursor));
        }
    }
    
    public ItemStack getCursorContents() {
        final Ref<net.minecraft.server.v1_16_R3.ItemStack> onCursor = this.getInventory().onCursor;
        if (onCursor != null) {
            return (ItemStack)CraftItemStack.asCraftMirror((net.minecraft.server.v1_16_R3.ItemStack)onCursor.get());
        }
        return null;
    }
    
    public Mirror<PlayerInventorySlot> getMirror() {
        return this.getInventory().creationOptions.getMirror();
    }
    
    public CreationOptions<PlayerInventorySlot> getCreationOptions() {
        return this.getInventory().creationOptions.clone();
    }
    
    public int first(final ItemStack stack) {
        return this.first(stack, true);
    }
    
    public int first(final ItemStack stack, final boolean withAmount) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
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
            final ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstEmpty() {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (item == null || item.getAmount() == 0 || item.getType() == Material.AIR) {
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
            final ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material && item.getAmount() < item.getMaxStackSize()) {
                return slot;
            }
        }
        return -1;
    }
    
    public int firstPartial(ItemStack item) {
        if (item == null) {
            return -1;
        }
        item = (ItemStack)CraftItemStack.asCraftCopy(item);
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack cItem = this.getItem(slot);
            if (cItem != null && cItem.getAmount() < cItem.getMaxStackSize() && cItem.isSimilar(item)) {
                return slot;
            }
        }
        return -1;
    }
    
    public boolean contains(final Material material) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final ItemStack stack) {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack)) {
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
            final ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material && (amount -= item.getAmount()) <= 0) {
                return true;
            }
        }
        return false;
    }
    
    public boolean contains(final ItemStack stack, final int count) {
        if (count <= 0) {
            return true;
        }
        int encountered = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack) && ++encountered >= count) {
                return true;
            }
        }
        return false;
    }
    
    public boolean containsAtLeast(final ItemStack stack, final int amount) {
        if (amount <= 0) {
            return true;
        }
        if (stack == null) {
            return false;
        }
        int encountered = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (item != null && item.isSimilar(stack)) {
                encountered += item.getAmount();
                if (encountered >= amount) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public HashMap<Integer, ItemStack> all(final Material material) {
        final HashMap<Integer, ItemStack> slots = new HashMap<Integer, ItemStack>();
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if ((item == null && material == null) || (item != null && item.getType() == material)) {
                slots.put(slot, item);
            }
        }
        return slots;
    }
    
    public HashMap<Integer, ItemStack> all(final ItemStack stack) {
        final HashMap<Integer, ItemStack> slots = new HashMap<Integer, ItemStack>();
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (Objects.equals(item, stack)) {
                slots.put(slot, item);
            }
        }
        return slots;
    }
    
    public HashMap<Integer, ItemStack> addItem(final ItemStack[] items) {
        assert items != null;
        final HashMap<Integer, ItemStack> leftOvers = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < items.length; ++i) {
            final ItemStack leftOver = this.addItem(items[i]);
            if (leftOver != null && leftOver.getAmount() > 0) {
                leftOvers.put(i, leftOver);
            }
        }
        return leftOvers;
    }
    
    private ItemStack addItem(final ItemStack itemStack) {
        if (itemStack == null || itemStack.getAmount() == 0) {
            return null;
        }
        final ItemStack[] storageContents = this.getStorageContents();
        addItem(storageContents, itemStack, this.getMaxStackSize());
        this.setStorageContents(storageContents);
        if (itemStack.getAmount() == 0) {
            return null;
        }
        final ItemStack[] armourContents = this.getArmourContents();
        addItem(armourContents, itemStack, this.getMaxStackSize());
        this.setArmourContents(armourContents);
        if (itemStack.getAmount() == 0) {
            return null;
        }
        final ItemStack[] offHand = this.getOffHandContents();
        addItem(offHand, itemStack, this.getMaxStackSize());
        this.setOffHandContents(offHand);
        return itemStack;
    }
    
    private static void addItem(final ItemStack[] contents, final ItemStack add, final int inventoryMaxStackSize) {
        assert contents != null && add != null;
        for (int i = 0; i < contents.length && add.getAmount() > 0; ++i) {
            final ItemStack existingStack = contents[i];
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
                    final ItemStack clone = add.clone();
                    clone.setAmount(maxStackSizeForThisItem2);
                    contents[j] = clone;
                    add.setAmount(add.getAmount() - maxStackSizeForThisItem2);
                }
            }
        }
    }
    
    public void remove(final Material material) {
        if (material == null) {
            return;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (item != null && item.getType() == material) {
                this.clear(slot);
            }
        }
    }
    
    public void remove(final ItemStack stack) {
        if (stack == null) {
            return;
        }
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (item != null && item.equals((Object)stack)) {
                this.clear(slot);
            }
        }
    }
    
    public HashMap<Integer, ItemStack> removeItem(final ItemStack... items) {
        assert items != null;
        final HashMap<Integer, ItemStack> leftOvers = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < items.length; ++i) {
            final ItemStack leftOver = this.removeItem(items[i]);
            if (leftOver != null && leftOver.getAmount() > 0) {
                leftOvers.put(i, leftOver);
            }
        }
        return leftOvers;
    }
    
    private ItemStack removeItem(final ItemStack remove) {
        if (remove == null || remove.getAmount() == 0) {
            return null;
        }
        for (int slot = 0; slot < this.getSize() && remove.getAmount() > 0; ++slot) {
            final ItemStack existingStack = this.getItem(slot);
            if (existingStack != null && existingStack.isSimilar(remove)) {
                final int maxRemoveAmount = Math.min(existingStack.getAmount(), remove.getAmount());
                existingStack.setAmount(existingStack.getAmount() - maxRemoveAmount);
                remove.setAmount(remove.getAmount() - maxRemoveAmount);
            }
        }
        return remove;
    }
}
