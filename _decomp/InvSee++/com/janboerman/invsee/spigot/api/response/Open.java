// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.NoSuchElementException;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;

class Open<SIV extends SpectatorInventoryView<?>> implements OpenResponse<SIV>
{
    private final SIV inventoryView;
    
    Open(final SIV inventoryView) {
        this.inventoryView = Objects.requireNonNull(inventoryView);
    }
    
    @Override
    public boolean isOpen() {
        return true;
    }
    
    @Override
    public SIV getOpenInventory() {
        return this.inventoryView;
    }
    
    @Override
    public NotOpenedReason getReason() throws NoSuchElementException {
        throw new NoSuchElementException("Open");
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.inventoryView);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Open)) {
            return false;
        }
        final Open<?> that = (Open<?>)o;
        return Objects.equals(this.getOpenInventory(), that.getOpenInventory());
    }
}
