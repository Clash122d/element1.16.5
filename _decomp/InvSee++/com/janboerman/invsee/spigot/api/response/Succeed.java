// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.NoSuchElementException;
import java.util.Objects;
import com.janboerman.invsee.spigot.api.SpectatorInventory;

class Succeed<SI extends SpectatorInventory<?>> implements SpectateResponse<SI>
{
    private final SI inventory;
    
    Succeed(final SI inventory) {
        this.inventory = Objects.requireNonNull(inventory);
    }
    
    @Override
    public boolean isSuccess() {
        return true;
    }
    
    @Override
    public SI getInventory() {
        return this.inventory;
    }
    
    @Override
    public NotCreatedReason getReason() throws NoSuchElementException {
        throw new NoSuchElementException("Succeed");
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.inventory);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Succeed)) {
            return false;
        }
        final Succeed<?> that = (Succeed<?>)obj;
        return Objects.equals(this.getInventory(), that.getInventory());
    }
}
