// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import com.sekwah.advancedportals.shadowed.inject.internal.Messages;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;

public class CreationException extends RuntimeException
{
    private final ImmutableSet<Message> messages;
    private static final long serialVersionUID = 0L;
    
    public CreationException(final Collection<Message> messages) {
        this.messages = ImmutableSet.copyOf((Collection<? extends Message>)messages);
        Preconditions.checkArgument(!this.messages.isEmpty());
        this.initCause(Messages.getOnlyCause(this.messages));
    }
    
    public Collection<Message> getErrorMessages() {
        return this.messages;
    }
    
    @Override
    public String getMessage() {
        return Messages.formatMessages("Unable to create injector, see the following errors", this.messages);
    }
}
