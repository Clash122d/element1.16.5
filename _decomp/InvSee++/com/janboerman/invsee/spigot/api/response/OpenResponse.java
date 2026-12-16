// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.NoSuchElementException;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;

public interface OpenResponse<SIV extends SpectatorInventoryView<?>>
{
    boolean isOpen();
    
    SIV getOpenInventory() throws NoSuchElementException;
    
    NotOpenedReason getReason() throws NoSuchElementException;
    
    default <SIV extends SpectatorInventoryView<?>> OpenResponse<SIV> open(final SIV inventoryView) {
        return new Open<SIV>(inventoryView);
    }
    
    default <SIV extends SpectatorInventoryView<?>> OpenResponse<SIV> closed(final NotOpenedReason reason) {
        return new Closed<SIV>(reason);
    }
    
    @Deprecated
    default <SIV extends SpectatorInventoryView<?>> OpenResponse<SIV> ofNullable(final SIV nullableView, final NotOpenedReason ifNull) {
        if (nullableView == null) {
            return closed(ifNull);
        }
        return open(nullableView);
    }
}
