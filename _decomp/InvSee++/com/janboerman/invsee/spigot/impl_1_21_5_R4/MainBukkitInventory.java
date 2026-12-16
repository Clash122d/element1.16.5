// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import java.util.HashMap;
import org.bukkit.Material;
import java.util.List;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.world.entity.player.PlayerInventory;
import java.util.function.Function;
import net.minecraft.world.item.ItemStack;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.Iterator;
import net.minecraft.world.inventory.InventoryMerchant;
import org.bukkit.inventory.Inventory;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftItemStack;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftPlayer;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftResultInventory;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftInventoryEnchanting;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftInventoryMerchant;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import net.minecraft.world.inventory.InventoryCrafting;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftInventoryCrafting;
import java.util.Objects;
import org.bukkit.inventory.InventoryView;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.internal.inventory.MainInventory;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftInventory;

class MainBukkitInventory extends CraftInventory implements MainInventory<MainNmsInventory, MainBukkitInventory>
{
    protected MainBukkitInventory(final MainNmsInventory inventory) {
        super((IInventory)inventory);
    }
    
    public MainNmsInventory getInventory() {
        return (MainNmsInventory)super.getInventory();
    }
    
    public void watch(final InventoryView targetPlayerView) {
        Objects.requireNonNull(targetPlayerView, "targetPlayerView cannot be null");
        PlaceholderGroup placeholderGroup = null;
        final MainNmsInventory nms = this.getInventory();
        final Inventory top = targetPlayerView.getTopInventory();
        if (top instanceof final CraftInventoryCrafting cic) {
            final InventoryCrafting targetCrafting = (InventoryCrafting)cic.getInventory();
            nms.personalContents = targetCrafting.getContents();
            placeholderGroup = PlaceholderGroup.CRAFTING;
        }
        else if (top instanceof final CraftInventoryMerchant cim) {
            final InventoryMerchant merchantItems = cim.getInventory();
            nms.personalContents = merchantItems.getContents().subList(0, 2);
            placeholderGroup = PlaceholderGroup.MERCHANT;
        }
        else if (top instanceof final CraftInventoryEnchanting cie) {
            final IInventory enchantItems = cie.getInventory();
            nms.personalContents = enchantItems.getContents();
            placeholderGroup = PlaceholderGroup.ENCHANTING;
        }
        else if (top instanceof final CraftResultInventory cri) {
            final IInventory inputItems = cri.getInventory();
            nms.personalContents = inputItems.getContents();
            placeholderGroup = switch (cri.getType()) {
                case ANVIL -> PlaceholderGroup.ANVIL;
                case CARTOGRAPHY -> PlaceholderGroup.CARTOGRAPHY;
                case GRINDSTONE -> PlaceholderGroup.GRINDSTONE;
                case LOOM -> PlaceholderGroup.LOOM;
                case SMITHING,  SMITHING_NEW -> PlaceholderGroup.SMITHING;
                case STONECUTTER -> PlaceholderGroup.STONECUTTER;
                default -> throw new RuntimeException("CraftResultInventory with unexpected InventoryType: " + String.valueOf(cri.getType()));
            };
        }
        for (final HumanEntity viewer : this.getViewers()) {
            if (viewer instanceof final CraftPlayer spectator) {
                final InventoryView openInventory = spectator.getOpenInventory();
                if (!(openInventory instanceof MainBukkitInventoryView)) {
                    continue;
                }
                final MainBukkitInventoryView view = (MainBukkitInventoryView)openInventory;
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
        nms.personalContents = nms.craftingContents;
        for (final HumanEntity viewer : this.getViewers()) {
            if (viewer instanceof final CraftPlayer spectator) {
                final InventoryView openInventory = spectator.getOpenInventory();
                if (!(openInventory instanceof MainBukkitInventoryView)) {
                    continue;
                }
                final MainBukkitInventoryView view = (MainBukkitInventoryView)openInventory;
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
        return (org.bukkit.inventory.ItemStack[])this.getInventory().nmsPlayerInventory.i().stream().map(CraftItemStack::asCraftMirror).toArray(org.bukkit.inventory.ItemStack[]::new);
    }
    
    public void setStorageContents(final org.bukkit.inventory.ItemStack[] storageContents) {
        Objects.requireNonNull(storageContents, "storageContents cannot be null");
        final int storageContentsSize = this.getInventory().nmsPlayerInventory.i().size();
        if (storageContents.length != storageContentsSize) {
            throw new IllegalArgumentException("storage contents must be of length " + storageContentsSize);
        }
        for (int i = 0; i < storageContentsSize; ++i) {
            this.getInventory().nmsPlayerInventory.i().set(i, (Object)CraftItemStack.asNMSCopy(storageContents[i]));
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getArmourContents() {
        final PlayerInventory inv = this.getInventory().nmsPlayerInventory;
        final int storageContents = inv.i().size();
        return new org.bukkit.inventory.ItemStack[] { (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(inv.a(storageContents)), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(inv.a(storageContents + 1)), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(inv.a(storageContents + 2)), (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(inv.a(storageContents + 3)) };
    }
    
    public void setArmourContents(final org.bukkit.inventory.ItemStack[] armourContents) {
        Objects.requireNonNull(armourContents, "armourContents cannot be null");
        final int armourContentsSize = PlayerInventory.g.size() - 1;
        if (armourContents.length != armourContentsSize) {
            throw new IllegalArgumentException("armour contents must be of length " + armourContentsSize);
        }
        final PlayerInventory inv = this.getInventory().nmsPlayerInventory;
        final int storageContents = inv.i().size();
        for (int i = 0; i < armourContentsSize; ++i) {
            inv.a(storageContents + i, CraftItemStack.asNMSCopy(armourContents[i]));
        }
    }
    
    public org.bukkit.inventory.ItemStack[] getOffHandContents() {
        final PlayerInventory inv = this.getInventory().nmsPlayerInventory;
        return new org.bukkit.inventory.ItemStack[] { (org.bukkit.inventory.ItemStack)CraftItemStack.asCraftMirror(inv.a(40)) };
    }
    
    public void setOffHandContents(final org.bukkit.inventory.ItemStack[] offHand) {
        Objects.requireNonNull(offHand, "offHand cannot be null");
        final int offHandContentsSize = 1;
        if (offHand.length != offHandContentsSize) {
            throw new IllegalArgumentException("offHand must be of length " + offHandContentsSize);
        }
        final PlayerInventory inv = this.getInventory().nmsPlayerInventory;
        for (int i = 0; i < offHandContentsSize; ++i) {
            inv.a(40 + i, CraftItemStack.asNMSCopy(offHand[i]));
        }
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
            return nmsCraftingItems.stream().map((Function<? super Object, ?>)CraftItemStack::asCraftMirror).toArray(org.bukkit.inventory.ItemStack[]::new);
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
    
    public int firstEmpty() {
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final org.bukkit.inventory.ItemStack item = this.getItem(slot);
            if (ItemUtils.isEmpty(item)) {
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
            if (item != null && item.getType() == material && item.getAmount() < ItemUtils.getMaxStackSize(item)) {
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
            if (cItem != null && cItem.getAmount() < ItemUtils.getMaxStackSize(cItem) && cItem.isSimilar(item)) {
                return slot;
            }
        }
        return -1;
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
        final HashMap<Integer, org.bukkit.inventory.ItemStack> leftOvers = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        if (items != null) {
            for (int i = 0; i < items.length; ++i) {
                final org.bukkit.inventory.ItemStack leftOver = this.addItem(items[i]);
                if (leftOver != null && leftOver.getAmount() > 0) {
                    leftOvers.put(i, leftOver);
                }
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
    
    static void addItem(final org.bukkit.inventory.ItemStack[] contents, final org.bukkit.inventory.ItemStack add, final int inventoryMaxStackSize) {
        assert contents != null && add != null;
        for (int i = 0; i < contents.length && add.getAmount() > 0; ++i) {
            final org.bukkit.inventory.ItemStack existingStack = contents[i];
            if (add.isSimilar(existingStack)) {
                final int maxStackSizeForThisItem = Math.min(inventoryMaxStackSize, ItemUtils.getMaxStackSize(existingStack));
                if (existingStack.getAmount() < maxStackSizeForThisItem) {
                    final int maxMergeAmount = Math.min(maxStackSizeForThisItem - existingStack.getAmount(), add.getAmount());
                    assert maxMergeAmount > 0 : "Trying to merge a non-positive number of items: " + maxMergeAmount;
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
        final int maxStackSizeForThisItem2 = Math.min(inventoryMaxStackSize, Math.min(ItemUtils.getMaxStackSize(add), add.getAmount()));
        for (int j = 0; j < contents.length && add.getAmount() > 0; ++j) {
            if (ItemUtils.isEmpty(contents[j])) {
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
        final HashMap<Integer, org.bukkit.inventory.ItemStack> leftOvers = new HashMap<Integer, org.bukkit.inventory.ItemStack>();
        if (items != null) {
            for (int i = 0; i < items.length; ++i) {
                final org.bukkit.inventory.ItemStack leftOver = this.removeItem(items[i]);
                if (leftOver != null && leftOver.getAmount() > 0) {
                    leftOvers.put(i, leftOver);
                }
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
            if (remove.isSimilar(existingStack)) {
                final int maxRemoveAmount = Math.min(existingStack.getAmount(), remove.getAmount());
                existingStack.setAmount(existingStack.getAmount() - maxRemoveAmount);
                remove.setAmount(remove.getAmount() - maxRemoveAmount);
            }
        }
        return remove;
    }
}
