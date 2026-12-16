// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryType;
import net.glowstone.inventory.GlowInventorySlot;

final class InaccessibleSlot extends GlowInventorySlot
{
    static final GlowInventorySlot INSTANCE;
    
    private InaccessibleSlot() {
        super(InventoryType.SlotType.OUTSIDE);
    }
    
    public ItemStack getItem() {
        return InvseeImpl.EMPTY_STACK;
    }
    
    public void setItem(final ItemStack stack) {
    }
    
    static {
        INSTANCE = new InaccessibleSlot();
    }
}
