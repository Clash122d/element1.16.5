// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.Key;
import com.google.common.collect.ImmutableSet;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;

final class AutoValue_CommandArgument extends CommandArgument
{
    private final Component description;
    private final TranslatableComponent argumentName;
    private final ImmutableSet<Key<?>> types;
    private final ImmutableList<String> defaults;
    private final boolean variable;
    
    private AutoValue_CommandArgument(final Component description, final TranslatableComponent argumentName, final ImmutableSet<Key<?>> types, final ImmutableList<String> defaults, final boolean variable) {
        this.description = description;
        this.argumentName = argumentName;
        this.types = types;
        this.defaults = defaults;
        this.variable = variable;
    }
    
    @Override
    public Component getDescription() {
        return this.description;
    }
    
    @Override
    public TranslatableComponent getArgumentName() {
        return this.argumentName;
    }
    
    @Override
    public ImmutableSet<Key<?>> getTypes() {
        return this.types;
    }
    
    @Override
    public ImmutableList<String> getDefaults() {
        return this.defaults;
    }
    
    @Override
    public boolean isVariable() {
        return this.variable;
    }
    
    @Override
    public String toString() {
        return "CommandArgument{description=" + this.description + ", argumentName=" + this.argumentName + ", types=" + this.types + ", defaults=" + this.defaults + ", variable=" + this.variable + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandArgument) {
            final CommandArgument that = (CommandArgument)o;
            return this.description.equals(that.getDescription()) && this.argumentName.equals(that.getArgumentName()) && this.types.equals((Object)that.getTypes()) && this.defaults.equals((Object)that.getDefaults()) && this.variable == that.isVariable();
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.description.hashCode();
        h$ *= 1000003;
        h$ ^= this.argumentName.hashCode();
        h$ *= 1000003;
        h$ ^= this.types.hashCode();
        h$ *= 1000003;
        h$ ^= this.defaults.hashCode();
        h$ *= 1000003;
        h$ ^= (this.variable ? 1231 : 1237);
        return h$;
    }
    
    static final class Builder extends CommandArgument.Builder
    {
        private Component description;
        private TranslatableComponent argumentName;
        private ImmutableSet<Key<?>> types;
        private ImmutableList<String> defaults;
        private Boolean variable;
        
        @Override
        CommandArgument.Builder description(final Component description) {
            if (description == null) {
                throw new NullPointerException("Null description");
            }
            this.description = description;
            return this;
        }
        
        @Override
        CommandArgument.Builder argumentName(final TranslatableComponent argumentName) {
            if (argumentName == null) {
                throw new NullPointerException("Null argumentName");
            }
            this.argumentName = argumentName;
            return this;
        }
        
        @Override
        CommandArgument.Builder types(final Collection<Key<?>> types) {
            this.types = (ImmutableSet<Key<?>>)ImmutableSet.copyOf((Collection)types);
            return this;
        }
        
        @Override
        CommandArgument.Builder defaults(final Iterable<String> defaults) {
            this.defaults = (ImmutableList<String>)ImmutableList.copyOf((Iterable)defaults);
            return this;
        }
        
        @Override
        public CommandArgument.Builder variable(final boolean variable) {
            this.variable = variable;
            return this;
        }
        
        @Override
        public CommandArgument build() {
            String missing = "";
            if (this.description == null) {
                missing += " description";
            }
            if (this.argumentName == null) {
                missing += " argumentName";
            }
            if (this.types == null) {
                missing += " types";
            }
            if (this.defaults == null) {
                missing += " defaults";
            }
            if (this.variable == null) {
                missing += " variable";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandArgument(this.description, this.argumentName, this.types, this.defaults, this.variable, null);
        }
    }
}
