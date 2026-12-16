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

final class AutoValue_ArgAcceptingCommandFlag extends ArgAcceptingCommandFlag
{
    private final Component description;
    private final char name;
    private final TranslatableComponent argumentName;
    private final ImmutableSet<Key<?>> types;
    private final ImmutableList<String> defaults;
    
    private AutoValue_ArgAcceptingCommandFlag(final Component description, final char name, final TranslatableComponent argumentName, final ImmutableSet<Key<?>> types, final ImmutableList<String> defaults) {
        this.description = description;
        this.name = name;
        this.argumentName = argumentName;
        this.types = types;
        this.defaults = defaults;
    }
    
    @Override
    public Component getDescription() {
        return this.description;
    }
    
    @Override
    public char getName() {
        return this.name;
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
    public String toString() {
        return "ArgAcceptingCommandFlag{description=" + this.description + ", name=" + this.name + ", argumentName=" + this.argumentName + ", types=" + this.types + ", defaults=" + this.defaults + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ArgAcceptingCommandFlag) {
            final ArgAcceptingCommandFlag that = (ArgAcceptingCommandFlag)o;
            return this.description.equals(that.getDescription()) && this.name == that.getName() && this.argumentName.equals(that.getArgumentName()) && this.types.equals((Object)that.getTypes()) && this.defaults.equals((Object)that.getDefaults());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.description.hashCode();
        h$ *= 1000003;
        h$ ^= this.name;
        h$ *= 1000003;
        h$ ^= this.argumentName.hashCode();
        h$ *= 1000003;
        h$ ^= this.types.hashCode();
        h$ *= 1000003;
        h$ ^= this.defaults.hashCode();
        return h$;
    }
    
    static final class Builder extends ArgAcceptingCommandFlag.Builder
    {
        private Component description;
        private Character name;
        private TranslatableComponent argumentName;
        private ImmutableSet<Key<?>> types;
        private ImmutableList<String> defaults;
        
        @Override
        ArgAcceptingCommandFlag.Builder description(final Component description) {
            if (description == null) {
                throw new NullPointerException("Null description");
            }
            this.description = description;
            return this;
        }
        
        @Override
        ArgAcceptingCommandFlag.Builder name(final char name) {
            this.name = name;
            return this;
        }
        
        @Override
        ArgAcceptingCommandFlag.Builder argumentName(final TranslatableComponent argumentName) {
            if (argumentName == null) {
                throw new NullPointerException("Null argumentName");
            }
            this.argumentName = argumentName;
            return this;
        }
        
        @Override
        ArgAcceptingCommandFlag.Builder types(final Collection<Key<?>> types) {
            this.types = (ImmutableSet<Key<?>>)ImmutableSet.copyOf((Collection)types);
            return this;
        }
        
        @Override
        ArgAcceptingCommandFlag.Builder defaults(final Iterable<String> defaults) {
            this.defaults = (ImmutableList<String>)ImmutableList.copyOf((Iterable)defaults);
            return this;
        }
        
        @Override
        public ArgAcceptingCommandFlag build() {
            String missing = "";
            if (this.description == null) {
                missing += " description";
            }
            if (this.name == null) {
                missing += " name";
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
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_ArgAcceptingCommandFlag(this.description, this.name, this.argumentName, this.types, this.defaults, null);
        }
    }
}
