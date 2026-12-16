// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject;

import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.Collection;
import com.sekwah.advancedportals.shadowed.inject.internal.Messages;
import com.sekwah.advancedportals.shadowed.inject.spi.Message;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableSet;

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
