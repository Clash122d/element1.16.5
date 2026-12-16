// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import org.bukkit.inventory.ItemStack;
import java.util.Objects;
import net.glowstone.inventory.GlowInventorySlot;

class DelegatingSlot extends GlowInventorySlot
{
    private final GlowInventorySlot delegate;
    
    DelegatingSlot(final GlowInventorySlot delegate) {
        this.delegate = Objects.requireNonNull(delegate);
    }
    
    public ItemStack getItem() {
        return this.delegate.getItem();
    }
    
    public void setItem(final ItemStack item) {
        this.delegate.setItem(item);
    }
}
