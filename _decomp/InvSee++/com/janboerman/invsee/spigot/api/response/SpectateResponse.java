// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.response;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.NoSuchElementException;
import com.janboerman.invsee.spigot.api.SpectatorInventory;

public interface SpectateResponse<SI extends SpectatorInventory<?>>
{
    boolean isSuccess();
    
    SI getInventory() throws NoSuchElementException;
    
    NotCreatedReason getReason() throws NoSuchElementException;
    
    default void ifSuccess(final Consumer<? super SI> inventoryConsumer) {
        if (this.isSuccess()) {
            inventoryConsumer.accept(this.getInventory());
        }
    }
    
    default void ifFailure(final Consumer<? super NotCreatedReason> reasonConsumer) {
        if (!this.isSuccess()) {
            reasonConsumer.accept(this.getReason());
        }
    }
    
    default <SI extends SpectatorInventory<?>> SpectateResponse<SI> succeed(final SI spectatorInventory) {
        return new Succeed<SI>(spectatorInventory);
    }
    
    default <SI extends SpectatorInventory<?>> SpectateResponse<SI> fail(final NotCreatedReason reason) {
        return new Fail<SI>(reason);
    }
    
    default <SI extends SpectatorInventory<?>> SpectateResponse<SI> fromOptional(final Optional<SI> optional, final NotCreatedReason ifEmpty) {
        if (optional.isPresent()) {
            return succeed(optional.get());
        }
        return fail(ifEmpty);
    }
    
    default <SI extends SpectatorInventory<?>> SpectateResponse<SI> fromOptional(final Optional<SI> optional) {
        return fromOptional(optional, NotCreatedReason.generic());
    }
    
    default <SI extends SpectatorInventory<?>> Optional<SI> toOptional(final SpectateResponse<SI> response) {
        if (response.isSuccess()) {
            return Optional.ofNullable(response.getInventory());
        }
        return Optional.empty();
    }
}
