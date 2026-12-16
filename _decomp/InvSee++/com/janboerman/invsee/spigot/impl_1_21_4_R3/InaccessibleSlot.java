// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_4_R3;

import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.IInventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;

class InaccessibleSlot extends Slot
{
    private final ItemStack placeholder;
    
    InaccessibleSlot(final ItemStack placeholder, final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
        this.placeholder = placeholder;
    }
    
    public boolean a(final ItemStack itemStack) {
        return false;
    }
    
    public boolean h() {
        return false;
    }
    
    public void f(final ItemStack itemStack) {
        this.c();
    }
    
    public int a() {
        return 0;
    }
    
    public ItemStack a(final int subtractAmount) {
        return ItemStack.j;
    }
    
    public boolean b(final EntityHuman player) {
        return false;
    }
    
    public boolean a(final EntityHuman player) {
        return false;
    }
    
    public ItemStack g() {
        return this.placeholder;
    }
    
    public boolean d() {
        return false;
    }
}
