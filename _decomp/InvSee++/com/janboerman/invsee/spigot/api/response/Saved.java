// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import com.janboerman.invsee.spigot.api.SpectatorInventory;

final class Saved implements SaveResponse
{
    private final SpectatorInventory<?> inventory;
    
    Saved(final SpectatorInventory<?> inventory) {
        this.inventory = inventory;
    }
    
    @Override
    public boolean isSaved() {
        return true;
    }
    
    @Override
    public SpectatorInventory<?> getInventory() {
        return this.inventory;
    }
}
