// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.enginehub.piston.CommandMetadata;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.CommandValue;
import com.google.common.collect.ImmutableMap;
import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;

final class AutoValue_CommandParametersImpl extends CommandParametersImpl
{
    private final ImmutableSet<CommandPart> presentParts;
    private final ImmutableMap<CommandPart, CommandValue> values;
    private final InjectedValueAccess injectedValues;
    private final CommandMetadata metadata;
    private final ArgumentConverterAccess converters;
    
    private AutoValue_CommandParametersImpl(final ImmutableSet<CommandPart> presentParts, final ImmutableMap<CommandPart, CommandValue> values, final InjectedValueAccess injectedValues, final CommandMetadata metadata, final ArgumentConverterAccess converters) {
        this.presentParts = presentParts;
        this.values = values;
        this.injectedValues = injectedValues;
        this.metadata = metadata;
        this.converters = converters;
    }
    
    @Override
    ImmutableSet<CommandPart> presentParts() {
        return this.presentParts;
    }
    
    @Override
    ImmutableMap<CommandPart, CommandValue> values() {
        return this.values;
    }
    
    @Override
    InjectedValueAccess injectedValues() {
        return this.injectedValues;
    }
    
    @Override
    CommandMetadata metadata() {
        return this.metadata;
    }
    
    @Override
    ArgumentConverterAccess converters() {
        return this.converters;
    }
    
    @Override
    public String toString() {
        return "CommandParametersImpl{presentParts=" + this.presentParts + ", values=" + this.values + ", injectedValues=" + this.injectedValues + ", metadata=" + this.metadata + ", converters=" + this.converters + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandParametersImpl) {
            final CommandParametersImpl that = (CommandParametersImpl)o;
            return this.presentParts.equals((Object)that.presentParts()) && this.values.equals((Object)that.values()) && this.injectedValues.equals(that.injectedValues()) && this.metadata.equals(that.metadata()) && this.converters.equals(that.converters());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.presentParts.hashCode();
        h$ *= 1000003;
        h$ ^= this.values.hashCode();
        h$ *= 1000003;
        h$ ^= this.injectedValues.hashCode();
        h$ *= 1000003;
        h$ ^= this.metadata.hashCode();
        h$ *= 1000003;
        h$ ^= this.converters.hashCode();
        return h$;
    }
    
    static final class Builder implements CommandParametersImpl.Builder
    {
        private ImmutableSet.Builder<CommandPart> presentPartsBuilder$;
        private ImmutableSet<CommandPart> presentParts;
        private ImmutableMap.Builder<CommandPart, CommandValue> valuesBuilder$;
        private ImmutableMap<CommandPart, CommandValue> values;
        private InjectedValueAccess injectedValues;
        private CommandMetadata metadata;
        private ArgumentConverterAccess converters;
        
        @Override
        public ImmutableSet.Builder<CommandPart> presentPartsBuilder() {
            if (this.presentPartsBuilder$ == null) {
                this.presentPartsBuilder$ = (ImmutableSet.Builder<CommandPart>)ImmutableSet.builder();
            }
            return this.presentPartsBuilder$;
        }
        
        @Override
        public ImmutableMap.Builder<CommandPart, CommandValue> valuesBuilder() {
            if (this.valuesBuilder$ == null) {
                this.valuesBuilder$ = (ImmutableMap.Builder<CommandPart, CommandValue>)ImmutableMap.builder();
            }
            return this.valuesBuilder$;
        }
        
        @Override
        public CommandParametersImpl.Builder injectedValues(final InjectedValueAccess injectedValues) {
            if (injectedValues == null) {
                throw new NullPointerException("Null injectedValues");
            }
            this.injectedValues = injectedValues;
            return this;
        }
        
        @Override
        public CommandParametersImpl.Builder metadata(final CommandMetadata metadata) {
            if (metadata == null) {
                throw new NullPointerException("Null metadata");
            }
            this.metadata = metadata;
            return this;
        }
        
        @Override
        public CommandParametersImpl.Builder converters(final ArgumentConverterAccess converters) {
            if (converters == null) {
                throw new NullPointerException("Null converters");
            }
            this.converters = converters;
            return this;
        }
        
        @Override
        public CommandParametersImpl build() {
            if (this.presentPartsBuilder$ != null) {
                this.presentParts = (ImmutableSet<CommandPart>)this.presentPartsBuilder$.build();
            }
            else if (this.presentParts == null) {
                this.presentParts = (ImmutableSet<CommandPart>)ImmutableSet.of();
            }
            if (this.valuesBuilder$ != null) {
                this.values = (ImmutableMap<CommandPart, CommandValue>)this.valuesBuilder$.build();
            }
            else if (this.values == null) {
                this.values = (ImmutableMap<CommandPart, CommandValue>)ImmutableMap.of();
            }
            String missing = "";
            if (this.injectedValues == null) {
                missing += " injectedValues";
            }
            if (this.metadata == null) {
                missing += " metadata";
            }
            if (this.converters == null) {
                missing += " converters";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandParametersImpl(this.presentParts, this.values, this.injectedValues, this.metadata, this.converters, null);
        }
    }
}
