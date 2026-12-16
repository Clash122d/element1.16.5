// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.Slot;

class PersonalSlot extends Slot
{
    PersonalSlot(final MainNmsInventory inventory, final int index, final int xPos, final int yPos) {
        super((IInventory)inventory, index, xPos, yPos);
    }
    
    boolean works() {
        final MainNmsInventory inv = (MainNmsInventory)super.inventory;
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
            return InvseeImpl.EMPTY_STACK;
        }
        return super.a(subtractAmount);
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return this.works() && super.isAllowed(player);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.isAllowed(stack);
    }
    
    public boolean func_82869_a(final EntityHuman playerEntity) {
        return this.isAllowed(playerEntity);
    }
    
    public ItemStack func_75211_c() {
        return this.getItem();
    }
    
    public boolean func_75216_d() {
        return this.hasItem();
    }
    
    public void func_75215_d(final ItemStack stack) {
        this.set(stack);
    }
    
    public int func_75219_a() {
        return this.getMaxStackSize();
    }
    
    public ItemStack func_75209_a(final int subtractAmount) {
        return this.a(subtractAmount);
    }
}
