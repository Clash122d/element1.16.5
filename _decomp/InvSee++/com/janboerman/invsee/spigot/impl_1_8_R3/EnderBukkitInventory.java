// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import org.bukkit.Material;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import net.minecraft.server.v1_8_R3.IInventory;
import com.janboerman.invsee.spigot.internal.inventory.EnderInventory;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;

public class EnderBukkitInventory extends CraftInventory implements EnderInventory<EnderNmsInventory, EnderBukkitInventory>
{
    protected EnderBukkitInventory(final EnderNmsInventory inventory) {
        super((IInventory)inventory);
    }
    
    public EnderNmsInventory getInventory() {
        return (EnderNmsInventory)super.getInventory();
    }
    
    public void setContents(final EnderSpectatorInventory newContents) {
        super.setContents(newContents.getContents());
    }
    
    public ItemStack[] getStorageContents() {
        return super.getContents();
    }
    
    public void setStorageContents(final ItemStack[] storageContents) {
        super.setContents(storageContents);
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
}
