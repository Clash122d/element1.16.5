// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.NoSuchElementException;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.SpectatorInventory;

class Fail<SI extends SpectatorInventory<?>> implements SpectateResponse<SI>
{
    private final NotCreatedReason reason;
    
    Fail(final NotCreatedReason reason) {
        this.reason = Objects.requireNonNull(reason);
    }
    
    @Override
    public boolean isSuccess() {
        return false;
    }
    
    @Override
    public SI getInventory() throws NoSuchElementException {
        throw new NoSuchElementException("Fail");
    }
    
    @Override
    public NotCreatedReason getReason() {
        return this.reason;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.reason);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Fail)) {
            return false;
        }
        final Fail<?> that = (Fail<?>)obj;
        return Objects.equals(this.getReason(), that.getReason());
    }
}
