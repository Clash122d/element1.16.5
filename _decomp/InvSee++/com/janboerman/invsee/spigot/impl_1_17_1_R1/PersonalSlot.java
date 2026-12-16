// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;

class PersonalSlot extends Slot
{
    PersonalSlot(final MainNmsInventory inventory, final int index, final int xPos, final int yPos) {
        super((IInventory)inventory, index, xPos, yPos);
    }
    
    boolean works() {
        final MainNmsInventory inv = (MainNmsInventory)this.c;
        final int personalSize = inv.personalContents.size();
        final boolean inRange = 45 <= this.a && this.a < 45 + personalSize;
        return inRange;
    }
    
    public boolean isAllowed(final ItemStack itemStack) {
        return this.works() && super.isAllowed(itemStack);
    }
    
    public boolean hasItem() {
        return this.works() && super.hasItem();
    }
    
    public void set(final ItemStack itemStack) {
        if (!this.works()) {
            this.d();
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
            return ItemStack.b;
        }
        return super.a(subtractAmount);
    }
    
    public boolean b(final EntityHuman player) {
        return this.works() && super.b(player);
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return this.works() && super.isAllowed(player);
    }
    
    public ItemStack getItem() {
        if (!this.works()) {
            return ItemStack.b;
        }
        return super.getItem();
    }
}
