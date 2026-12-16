// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Messages;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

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
