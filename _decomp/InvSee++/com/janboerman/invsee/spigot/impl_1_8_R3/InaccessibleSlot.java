// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import net.minecraft.server.v1_8_R3.EntityHuman;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.IInventory;
import net.minecraft.server.v1_8_R3.Slot;

class InaccessibleSlot extends Slot
{
    InaccessibleSlot(final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
    }
    
    public boolean isAllowed(final ItemStack var0) {
        return false;
    }
    
    public ItemStack getItem() {
        return InvseeImpl.EMPTY_STACK;
    }
    
    public boolean hasItem() {
        return false;
    }
    
    public void set(final ItemStack stack) {
        this.f();
    }
    
    public int getMaxStackSize() {
        return 0;
    }
    
    public ItemStack a(final int subtractAmount) {
        return InvseeImpl.EMPTY_STACK;
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return false;
    }
}
