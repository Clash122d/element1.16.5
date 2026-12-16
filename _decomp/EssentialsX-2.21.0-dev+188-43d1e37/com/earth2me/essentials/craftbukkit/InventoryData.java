// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.craftbukkit;

import org.bukkit.inventory.ItemStack;
import java.util.HashMap;
import java.util.List;

public class InventoryData
{
    private final List<Integer> emptySlots;
    private final HashMap<ItemStack, List<Integer>> partialSlots;
    
    public InventoryData(final List<Integer> emptySlots, final HashMap<ItemStack, List<Integer>> partialSlots) {
        this.emptySlots = emptySlots;
        this.partialSlots = partialSlots;
    }
    
    public List<Integer> getEmptySlots() {
        return this.emptySlots;
    }
    
    public HashMap<ItemStack, List<Integer>> getPartialSlots() {
        return this.partialSlots;
    }
}
