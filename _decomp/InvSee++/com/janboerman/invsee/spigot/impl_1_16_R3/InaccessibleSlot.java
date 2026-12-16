// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.Slot;

class InaccessibleSlot extends Slot
{
    InaccessibleSlot(final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
    }
    
    public boolean isAllowed(final ItemStack stack) {
        return false;
    }
    
    public boolean isAllowed(final EntityHuman player) {
        return false;
    }
    
    public ItemStack getItem() {
        return InvseeImpl.EMPTY_STACK;
    }
    
    public boolean hasItem() {
        return false;
    }
    
    public void set(final ItemStack stack) {
        super.d();
    }
    
    public int getMaxStackSize() {
        return 0;
    }
    
    public ItemStack a(final int subtractAmount) {
        return InvseeImpl.EMPTY_STACK;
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
