// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_1_R1;

import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.IInventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.Slot;

class PersonalSlot extends Slot
{
    private final ItemStack placeholder;
    
    PersonalSlot(final ItemStack placeholder, final MainNmsInventory inventory, final int index, final int xPos, final int yPos) {
        super((IInventory)inventory, index, xPos, yPos);
        this.placeholder = placeholder;
    }
    
    final boolean works() {
        final MainNmsInventory inv = (MainNmsInventory)this.c;
        final int personalSize = inv.personalContents.size();
        final boolean inRange = 45 <= this.i() && this.i() < 45 + personalSize;
        return inRange;
    }
    
    public boolean a(final ItemStack itemStack) {
        return this.works() && super.a(itemStack);
    }
    
    public boolean h() {
        return this.works() && super.h();
    }
    
    public void f(final ItemStack itemStack) {
        if (!this.works()) {
            this.c();
        }
        super.f(itemStack);
    }
    
    public int a() {
        if (!this.works()) {
            return 0;
        }
        return super.a();
    }
    
    public ItemStack a(final int subtractAmount) {
        if (!this.works()) {
            return ItemStack.l;
        }
        return super.a(subtractAmount);
    }
    
    public boolean b(final EntityHuman player) {
        return this.works() && super.b(player);
    }
    
    public boolean a(final EntityHuman player) {
        return this.works() && super.a(player);
    }
    
    public ItemStack g() {
        if (!this.works()) {
            return this.placeholder;
        }
        return super.g();
    }
    
    public boolean d() {
        return this.works();
    }
}
