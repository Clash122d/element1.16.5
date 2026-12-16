// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import java.util.Collection;
import com.sekwah.advancedportals.shadowed.inject.internal.Messages;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;

public final class ProvisionException extends RuntimeException
{
    private final ImmutableSet<Message> messages;
    private static final long serialVersionUID = 0L;
    
    public ProvisionException(final Iterable<Message> messages) {
        this.messages = ImmutableSet.copyOf((Iterable<? extends Message>)messages);
        Preconditions.checkArgument(!this.messages.isEmpty());
        this.initCause(Messages.getOnlyCause(this.messages));
    }
    
    public ProvisionException(final String message, final Throwable cause) {
        super(cause);
        this.messages = ImmutableSet.of(new Message(message, cause));
    }
    
    public ProvisionException(final String message) {
        this.messages = ImmutableSet.of(new Message(message));
    }
    
    public Collection<Message> getErrorMessages() {
        return this.messages;
    }
    
    @Override
    public String getMessage() {
        return Messages.formatMessages("Unable to provision, see the following errors", this.messages);
    }
}
