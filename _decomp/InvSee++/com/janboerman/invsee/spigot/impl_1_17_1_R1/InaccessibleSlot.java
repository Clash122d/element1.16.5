// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;

class InaccessibleSlot extends Slot
{
    InaccessibleSlot(final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
    }
    
    public boolean isAllowed(final ItemStack itemStack) {
        return false;
    }
    
    public boolean hasItem() {
        return false;
    }
    
    public void set(final ItemStack itemStack) {
        this.d();
    }
    
    public int getMaxStackSize() {
        return 0;
    }
    
    public ItemStack a(final int subtractAmount) {
        return InvseeImpl.EMPTY_STACK;
    }
    
    public boolean b(final EntityHuman player) {
        return false;
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return false;
    }
    
    public ItemStack getItem() {
        return InvseeImpl.EMPTY_STACK;
    }
}
