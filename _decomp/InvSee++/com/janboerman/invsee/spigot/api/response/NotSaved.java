// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import com.janboerman.invsee.spigot.api.SpectatorInventory;

final class NotSaved implements SaveResponse
{
    private final SpectatorInventory<?> inventory;
    
    NotSaved(final SpectatorInventory<?> inventory) {
        this.inventory = inventory;
    }
    
    @Override
    public boolean isSaved() {
        return false;
    }
    
    @Override
    public SpectatorInventory<?> getInventory() {
        return this.inventory;
    }
}
