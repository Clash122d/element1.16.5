// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_18_2_R2;

import net.minecraft.world.IInventory;
import net.minecraft.world.item.ItemStack;

class InaccessiblePlaceholderSlot extends InaccessibleSlot
{
    private final ItemStack placeholder;
    
    InaccessiblePlaceholderSlot(final ItemStack placeholder, final IInventory inventory, final int index, final int xPos, final int yPos) {
        super(inventory, index, xPos, yPos);
        this.placeholder = placeholder;
    }
    
    @Override
    public ItemStack e() {
        return this.placeholder;
    }
}
