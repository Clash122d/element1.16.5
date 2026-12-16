// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_18_2_R2;

import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;

class InaccessibleSlot extends Slot
{
    InaccessibleSlot(final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
    }
    
    public boolean a(final ItemStack itemStack) {
        return false;
    }
    
    public boolean f() {
        return false;
    }
    
    public void d(final ItemStack itemStack) {
        this.d();
    }
    
    public int a() {
        return 0;
    }
    
    public ItemStack a(final int subtractAmount) {
        return ItemStack.b;
    }
    
    public boolean b(final EntityHuman player) {
        return false;
    }
    
    public boolean a(final EntityHuman player) {
        return false;
    }
    
    public ItemStack e() {
        return ItemStack.b;
    }
}
