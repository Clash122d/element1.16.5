// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.CommandParseResult;
import java.util.function.Supplier;
import org.enginehub.piston.converter.ArgumentConverterAccess;

abstract class $AutoValue_CommandValueImpl extends CommandValueImpl
{
    private final ArgumentConverterAccess manager;
    private final Supplier<CommandParseResult> commandContextSupplier;
    private final CommandPart partContext;
    private final InjectedValueAccess injectedValues;
    private final ImmutableList<String> values;
    
    $AutoValue_CommandValueImpl(final ArgumentConverterAccess manager, final Supplier<CommandParseResult> commandContextSupplier, final CommandPart partContext, final InjectedValueAccess injectedValues, final ImmutableList<String> values) {
        if (manager == null) {
            throw new NullPointerException("Null manager");
        }
        this.manager = manager;
        if (commandContextSupplier == null) {
            throw new NullPointerException("Null commandContextSupplier");
        }
        this.commandContextSupplier = commandContextSupplier;
        if (partContext == null) {
            throw new NullPointerException("Null partContext");
        }
        this.partContext = partContext;
        if (injectedValues == null) {
            throw new NullPointerException("Null injectedValues");
        }
        this.injectedValues = injectedValues;
        if (values == null) {
            throw new NullPointerException("Null values");
        }
        this.values = values;
    }
    
    @Override
    ArgumentConverterAccess manager() {
        return this.manager;
    }
    
    @Override
    Supplier<CommandParseResult> commandContextSupplier() {
        return this.commandContextSupplier;
    }
    
    @Override
    CommandPart partContext() {
        return this.partContext;
    }
    
    @Override
    InjectedValueAccess injectedValues() {
        return this.injectedValues;
    }
    
    @Override
    ImmutableList<String> values() {
        return this.values;
    }
    
    @Override
    public String toString() {
        return "CommandValueImpl{manager=" + this.manager + ", commandContextSupplier=" + this.commandContextSupplier + ", partContext=" + this.partContext + ", injectedValues=" + this.injectedValues + ", values=" + this.values + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandValueImpl) {
            final CommandValueImpl that = (CommandValueImpl)o;
            return this.manager.equals(that.manager()) && this.commandContextSupplier.equals(that.commandContextSupplier()) && this.partContext.equals(that.partContext()) && this.injectedValues.equals(that.injectedValues()) && this.values.equals((Object)that.values());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.manager.hashCode();
        h$ *= 1000003;
        h$ ^= this.commandContextSupplier.hashCode();
        h$ *= 1000003;
        h$ ^= this.partContext.hashCode();
        h$ *= 1000003;
        h$ ^= this.injectedValues.hashCode();
        h$ *= 1000003;
        h$ ^= this.values.hashCode();
        return h$;
    }
    
    static class Builder implements CommandValueImpl.Builder
    {
        private ArgumentConverterAccess manager;
        private Supplier<CommandParseResult> commandContextSupplier;
        private CommandPart partContext;
        private InjectedValueAccess injectedValues;
        private ImmutableList<String> values;
        
        @Override
        public CommandValueImpl.Builder manager(final ArgumentConverterAccess manager) {
            if (manager == null) {
                throw new NullPointerException("Null manager");
            }
            this.manager = manager;
            return this;
        }
        
        @Override
        public CommandValueImpl.Builder commandContextSupplier(final Supplier<CommandParseResult> commandContextSupplier) {
            if (commandContextSupplier == null) {
                throw new NullPointerException("Null commandContextSupplier");
            }
            this.commandContextSupplier = commandContextSupplier;
            return this;
        }
        
        @Override
        public CommandValueImpl.Builder partContext(final CommandPart partContext) {
            if (partContext == null) {
                throw new NullPointerException("Null partContext");
            }
            this.partContext = partContext;
            return this;
        }
        
        @Override
        public CommandValueImpl.Builder injectedValues(final InjectedValueAccess injectedValues) {
            if (injectedValues == null) {
                throw new NullPointerException("Null injectedValues");
            }
            this.injectedValues = injectedValues;
            return this;
        }
        
        @Override
        public CommandValueImpl.Builder values(final Collection<String> values) {
            this.values = (ImmutableList<String>)ImmutableList.copyOf((Collection)values);
            return this;
        }
        
        @Override
        public CommandValueImpl build() {
            String missing = "";
            if (this.manager == null) {
                missing += " manager";
            }
            if (this.commandContextSupplier == null) {
                missing += " commandContextSupplier";
            }
            if (this.partContext == null) {
                missing += " partContext";
            }
            if (this.injectedValues == null) {
                missing += " injectedValues";
            }
            if (this.values == null) {
                missing += " values";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandValueImpl(this.manager, this.commandContextSupplier, this.partContext, this.injectedValues, this.values);
        }
    }
}
