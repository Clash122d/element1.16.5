// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_18_2_R2;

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
        final boolean inRange = 45 <= HybridServerSupport.slot(this) && HybridServerSupport.slot(this) < 45 + personalSize;
        return inRange;
    }
    
    public boolean a(final ItemStack itemStack) {
        return this.works() && super.a(itemStack);
    }
    
    public boolean f() {
        return this.works() && super.f();
    }
    
    public void d(final ItemStack itemStack) {
        if (!this.works()) {
            this.d();
        }
        super.d(itemStack);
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
}
