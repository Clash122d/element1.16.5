// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.ItemStack;
import net.glowstone.entity.GlowHumanEntity;
import net.glowstone.inventory.GlowInventorySlot;

final class CursorSlot extends GlowInventorySlot
{
    private final GlowHumanEntity target;
    
    CursorSlot(final GlowHumanEntity target) {
        super(target.getItemOnCursor());
        this.target = target;
    }
    
    public ItemStack getItem() {
        ItemStack stack = this.target.getItemOnCursor();
        if (stack == null) {
            stack = InvseeImpl.EMPTY_STACK;
        }
        return stack;
    }
    
    public void setItem(ItemStack item) {
        if (item == null) {
            item = InvseeImpl.EMPTY_STACK;
        }
        this.target.setItemOnCursor(item);
    }
}
