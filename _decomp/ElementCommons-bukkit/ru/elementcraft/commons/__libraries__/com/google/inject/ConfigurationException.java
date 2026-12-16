// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Messages;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Message;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

public final class ConfigurationException extends RuntimeException
{
    private final ImmutableSet<Message> messages;
    private Object partialValue;
    private static final long serialVersionUID = 0L;
    
    public ConfigurationException(final Iterable<Message> messages) {
        this.partialValue = null;
        this.messages = ImmutableSet.copyOf((Iterable<? extends Message>)messages);
        this.initCause(Messages.getOnlyCause(this.messages));
    }
    
    public ConfigurationException withPartialValue(final Object partialValue) {
        Preconditions.checkState(this.partialValue == null, "Can't clobber existing partial value %s with %s", this.partialValue, partialValue);
        final ConfigurationException result = new ConfigurationException(this.messages);
        result.partialValue = partialValue;
        return result;
    }
    
    public Collection<Message> getErrorMessages() {
        return this.messages;
    }
    
    public <E> E getPartialValue() {
        return (E)this.partialValue;
    }
    
    @Override
    public String getMessage() {
        return Messages.formatMessages("Guice configuration errors", this.messages);
    }
}
