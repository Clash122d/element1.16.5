// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Optional;
import org.enginehub.piston.inject.Key;
import java.util.NoSuchElementException;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.CommandMetadata;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.CommandValue;
import com.google.common.collect.ImmutableMap;
import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.CommandParameters;

@AutoValue
abstract class CommandParametersImpl implements CommandParameters
{
    static Builder builder() {
        return new AutoValue_CommandParametersImpl.Builder();
    }
    
    abstract ImmutableSet<CommandPart> presentParts();
    
    abstract ImmutableMap<CommandPart, CommandValue> values();
    
    abstract InjectedValueAccess injectedValues();
    
    abstract CommandMetadata metadata();
    
    abstract ArgumentConverterAccess converters();
    
    @Override
    public final boolean has(final CommandPart part) {
        return this.presentParts().contains((Object)part);
    }
    
    @Override
    public final CommandValue valueOf(final ArgAcceptingCommandPart part) {
        final CommandValue value = (CommandValue)this.values().get((Object)part);
        if (value == null) {
            throw new NoSuchElementException("No value for " + part);
        }
        return value;
    }
    
    @Override
    public CommandMetadata getMetadata() {
        return this.metadata();
    }
    
    @Override
    public ArgumentConverterAccess getConverters() {
        return this.converters();
    }
    
    @Override
    public final <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        return this.injectedValues().injectedValue(key, context);
    }
    
    @AutoValue.Builder
    interface Builder
    {
        default Builder addPresentPart(final CommandPart part) {
            this.presentPartsBuilder().add((Object)part);
            return this;
        }
        
        ImmutableSet.Builder<CommandPart> presentPartsBuilder();
        
        default Builder addValue(final CommandPart part, final CommandValue value) {
            this.valuesBuilder().put((Object)part, (Object)value);
            return this;
        }
        
        ImmutableMap.Builder<CommandPart, CommandValue> valuesBuilder();
        
        Builder injectedValues(final InjectedValueAccess p0);
        
        Builder metadata(final CommandMetadata p0);
        
        Builder converters(final ArgumentConverterAccess p0);
        
        CommandParametersImpl build();
    }
}
