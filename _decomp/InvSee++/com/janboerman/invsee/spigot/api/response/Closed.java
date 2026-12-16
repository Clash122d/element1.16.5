// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.NoSuchElementException;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.SpectatorInventoryView;

class Closed<SIV extends SpectatorInventoryView<?>> implements OpenResponse<SIV>
{
    private final NotOpenedReason reason;
    
    Closed(final NotOpenedReason reason) {
        this.reason = Objects.requireNonNull(reason);
    }
    
    @Override
    public boolean isOpen() {
        return false;
    }
    
    @Override
    public SIV getOpenInventory() throws NoSuchElementException {
        throw new NoSuchElementException("Closed");
    }
    
    @Override
    public NotOpenedReason getReason() {
        return this.reason;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.reason);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Closed)) {
            return false;
        }
        final Closed<?> that = (Closed<?>)o;
        return Objects.equals(this.getReason(), that.getReason());
    }
}
