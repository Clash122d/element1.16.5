// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Objects;

public class InventoryNotCreated implements NotOpenedReason
{
    private final NotCreatedReason notCreatedReason;
    
    InventoryNotCreated(final NotCreatedReason notCreatedReason) {
        this.notCreatedReason = Objects.requireNonNull(notCreatedReason);
    }
    
    public NotCreatedReason getNotCreatedReason() {
        return this.notCreatedReason;
    }
    
    @Override
    public String toString() {
        return "Could not open inventory because of NotCreatedReason: " + this.notCreatedReason;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.notCreatedReason);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof InventoryNotCreated)) {
            return false;
        }
        final InventoryNotCreated that = (InventoryNotCreated)o;
        return Objects.equals(this.getNotCreatedReason(), that.getNotCreatedReason());
    }
}
