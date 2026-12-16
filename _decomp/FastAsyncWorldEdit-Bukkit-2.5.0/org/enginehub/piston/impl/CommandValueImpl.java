// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import org.enginehub.piston.converter.ConversionResult;
import java.util.Optional;
import com.google.common.collect.UnmodifiableIterator;
import org.enginehub.piston.exception.ConversionFailedException;
import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.ArgumentConverter;
import com.google.common.base.Preconditions;
import org.enginehub.piston.inject.Key;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.part.CommandPart;
import com.google.auto.value.extension.memoized.Memoized;
import org.enginehub.piston.CommandParseResult;
import java.util.function.Supplier;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.CommandValue;

@AutoValue
abstract class CommandValueImpl implements CommandValue
{
    static Builder builder() {
        return new $AutoValue_CommandValueImpl.Builder();
    }
    
    abstract ArgumentConverterAccess manager();
    
    abstract Supplier<CommandParseResult> commandContextSupplier();
    
    @Memoized
    CommandParseResult commandContext() {
        return this.commandContextSupplier().get();
    }
    
    abstract CommandPart partContext();
    
    abstract InjectedValueAccess injectedValues();
    
    abstract ImmutableList<String> values();
    
    @Override
    public ImmutableList<String> asStrings() {
        return this.values();
    }
    
    @Override
    public <T> ImmutableList<T> asMultiple(final Key<T> key) {
        final ImmutableList.Builder<T> values = (ImmutableList.Builder<T>)ImmutableList.builder();
        for (final String value : this.values()) {
            if (value.trim().isEmpty()) {
                continue;
            }
            final Optional<ArgumentConverter<T>> converter = this.manager().getConverter(key);
            Preconditions.checkState(converter.isPresent(), "No converter for %s", (Object)key);
            final ConversionResult<T> convert = converter.get().convert(value, this.injectedValues());
            if (!convert.isSuccessful()) {
                throw new ConversionFailedException(this.commandContext(), this.partContext().getTextRepresentation(), converter.get(), (FailedConversion)convert);
            }
            values.addAll((Iterable)convert.get());
        }
        return (ImmutableList<T>)values.build();
    }
    
    @AutoValue.Builder
    interface Builder
    {
        Builder manager(final ArgumentConverterAccess p0);
        
        Builder commandContextSupplier(final Supplier<CommandParseResult> p0);
        
        Builder partContext(final CommandPart p0);
        
        Builder injectedValues(final InjectedValueAccess p0);
        
        default Builder value(final String value) {
            return this.values((Collection<String>)ImmutableList.of((Object)value));
        }
        
        Builder values(final Collection<String> p0);
        
        CommandValueImpl build();
    }
}
