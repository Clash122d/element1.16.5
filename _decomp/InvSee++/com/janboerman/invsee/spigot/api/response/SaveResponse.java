// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import com.janboerman.invsee.spigot.api.SpectatorInventory;

public interface SaveResponse
{
    boolean isSaved();
    
    SpectatorInventory<?> getInventory();
    
    default SaveResponse saved(final SpectatorInventory<?> inventory) {
        return new Saved(inventory);
    }
    
    default SaveResponse notSaved(final SpectatorInventory<?> inventory) {
        return new NotSaved(inventory);
    }
}
