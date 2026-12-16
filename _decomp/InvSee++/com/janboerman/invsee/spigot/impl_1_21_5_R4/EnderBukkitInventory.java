// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.internal.inventory.EnderInventory;
import org.bukkit.craftbukkit.v1_21_R4.inventory.CraftInventory;

class EnderBukkitInventory extends CraftInventory implements EnderInventory<EnderNmsInventory, EnderBukkitInventory>
{
    protected EnderBukkitInventory(final EnderNmsInventory inventory) {
        super((IInventory)inventory);
    }
    
    public EnderNmsInventory getInventory() {
        return (EnderNmsInventory)super.getInventory();
    }
    
    public HashMap<Integer, ItemStack> addItem(final ItemStack[] items) {
        final HashMap<Integer, ItemStack> leftOvers = new HashMap<Integer, ItemStack>();
        if (items != null) {
            for (int i = 0; i < items.length; ++i) {
                final ItemStack leftOver = this.addItem(items[i]);
                if (leftOver != null && leftOver.getAmount() > 0) {
                    leftOvers.put(i, leftOver);
                }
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
        return itemStack;
    }
    
    private static void addItem(final ItemStack[] contents, final ItemStack add, final int inventoryMaxStackSize) {
        assert contents != null && add != null;
        for (int i = 0; i < contents.length && add.getAmount() > 0; ++i) {
            final ItemStack existingStack = contents[i];
            if (add.isSimilar(existingStack)) {
                final int maxStackSizeForThisItem = Math.min(inventoryMaxStackSize, ItemUtils.getMaxStackSize(existingStack));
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
        final int maxStackSizeForThisItem2 = Math.min(inventoryMaxStackSize, Math.min(ItemUtils.getMaxStackSize(add), add.getAmount()));
        for (int j = 0; j < contents.length && add.getAmount() > 0; ++j) {
            if (ItemUtils.isEmpty(contents[j])) {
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
}
