// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import java.util.Optional;
import org.enginehub.piston.inject.Key;
import java.util.NoSuchElementException;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import org.enginehub.piston.part.CommandPart;
import javax.annotation.Nullable;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class NoInputCommandParameters implements CommandParameters
{
    public static Builder builder() {
        return new AutoValue_NoInputCommandParameters.Builder().injectedValues(InjectedValueAccess.EMPTY).converters(ArgumentConverterAccess.EMPTY);
    }
    
    NoInputCommandParameters() {
    }
    
    abstract InjectedValueAccess injectedValues();
    
    @Nullable
    abstract CommandMetadata metadata();
    
    abstract ArgumentConverterAccess converters();
    
    @Override
    public boolean has(final CommandPart part) {
        return false;
    }
    
    @Override
    public CommandValue valueOf(final ArgAcceptingCommandPart part) {
        throw new NoSuchElementException();
    }
    
    @Nullable
    @Override
    public CommandMetadata getMetadata() {
        return this.metadata();
    }
    
    @Override
    public ArgumentConverterAccess getConverters() {
        return this.converters();
    }
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        return this.injectedValues().injectedValue(key, context);
    }
    
    @AutoValue.Builder
    public interface Builder
    {
        Builder injectedValues(final InjectedValueAccess p0);
        
        Builder metadata(@Nullable final CommandMetadata p0);
        
        Builder converters(final ArgumentConverterAccess p0);
        
        NoInputCommandParameters build();
    }
}
