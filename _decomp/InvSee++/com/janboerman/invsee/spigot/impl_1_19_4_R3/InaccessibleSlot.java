// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_19_4_R3;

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
    
    public void e(final ItemStack itemStack) {
        super.d();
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
    
    public boolean b() {
        return false;
    }
    
    public boolean m_5857_(final ItemStack itemStack) {
        return this.a(itemStack);
    }
    
    public boolean m_6657_() {
        return this.f();
    }
    
    public void m_219996_(final ItemStack itemStack) {
        this.e(itemStack);
    }
    
    public int m_6641_() {
        return this.a();
    }
    
    public ItemStack m_6201_(final int subtractAmount) {
        return this.a(subtractAmount);
    }
    
    public boolean m_150651_(final EntityHuman player) {
        return this.b(player);
    }
    
    public boolean m_8010_(final EntityHuman player) {
        return this.a(player);
    }
    
    public ItemStack m_7993_() {
        return this.e();
    }
    
    public boolean m_6659_() {
        return this.b();
    }
}
