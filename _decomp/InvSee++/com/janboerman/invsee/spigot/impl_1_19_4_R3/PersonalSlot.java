// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_19_4_R3;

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
        final MainNmsInventory inv = (MainNmsInventory)super.d;
        final int personalSize = inv.personalContents.size();
        final boolean inRange = 45 <= super.g() && super.g() < 45 + personalSize;
        return inRange;
    }
    
    public boolean a(final ItemStack itemStack) {
        return this.works() && super.a(itemStack);
    }
    
    public boolean f() {
        return this.works() && super.f();
    }
    
    public void e(final ItemStack itemStack) {
        if (!this.works()) {
            this.d();
        }
        super.e(itemStack);
    }
    
    public int a() {
        if (!this.works()) {
            return 0;
        }
        return super.a();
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
    
    public boolean a(final EntityHuman player) {
        return this.works() && super.a(player);
    }
    
    public ItemStack e() {
        if (!this.works()) {
            return ItemStack.b;
        }
        return super.e();
    }
    
    public boolean b() {
        return this.works();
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
