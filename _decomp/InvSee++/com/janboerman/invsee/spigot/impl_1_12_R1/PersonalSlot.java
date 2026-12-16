// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import net.minecraft.server.v1_12_R1.EntityHuman;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.IInventory;
import net.minecraft.server.v1_12_R1.Slot;

class PersonalSlot extends Slot
{
    PersonalSlot(final MainNmsInventory inventory, final int index, final int xPos, final int yPos) {
        super((IInventory)inventory, index, xPos, yPos);
    }
    
    boolean works() {
        final MainNmsInventory inv = (MainNmsInventory)this.inventory;
        final int personalSize = inv.personalContents.size();
        final boolean inRange = 45 <= HybridServerSupport.slot(this) && HybridServerSupport.slot(this) < 45 + personalSize;
        return inRange;
    }
    
    public boolean isAllowed(final ItemStack itemStack) {
        return this.works() && super.isAllowed(itemStack);
    }
    
    public ItemStack getItem() {
        if (!this.works()) {
            return InvseeImpl.EMPTY_STACK;
        }
        return super.getItem();
    }
    
    public boolean hasItem() {
        return this.works() && super.hasItem();
    }
    
    public void set(final ItemStack itemStack) {
        if (!this.works()) {
            this.f();
        }
        super.set(itemStack);
    }
    
    public int getMaxStackSize() {
        if (!this.works()) {
            return 0;
        }
        return super.getMaxStackSize();
    }
    
    public ItemStack a(final int subtractAmount) {
        if (!this.works()) {
            return InvseeImpl.EMPTY_STACK;
        }
        return super.a(subtractAmount);
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return this.works() && super.isAllowed(player);
    }
}
