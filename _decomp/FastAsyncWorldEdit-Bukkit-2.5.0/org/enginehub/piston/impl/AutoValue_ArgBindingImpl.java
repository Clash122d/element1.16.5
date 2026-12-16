// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;

final class AutoValue_ArgBindingImpl extends ArgBindingImpl
{
    private final String input;
    private final ImmutableSet<CommandPart> parts;
    
    private AutoValue_ArgBindingImpl(final String input, final ImmutableSet<CommandPart> parts) {
        this.input = input;
        this.parts = parts;
    }
    
    @Override
    public String getInput() {
        return this.input;
    }
    
    @Override
    public ImmutableSet<CommandPart> getParts() {
        return this.parts;
    }
    
    @Override
    public String toString() {
        return "ArgBindingImpl{input=" + this.input + ", parts=" + this.parts + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ArgBindingImpl) {
            final ArgBindingImpl that = (ArgBindingImpl)o;
            return this.input.equals(that.getInput()) && this.parts.equals((Object)that.getParts());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.input.hashCode();
        h$ *= 1000003;
        h$ ^= this.parts.hashCode();
        return h$;
    }
    
    static final class Builder implements ArgBindingImpl.Builder
    {
        private String input;
        private ImmutableSet<CommandPart> parts;
        
        @Override
        public ArgBindingImpl.Builder input(final String input) {
            if (input == null) {
                throw new NullPointerException("Null input");
            }
            this.input = input;
            return this;
        }
        
        @Override
        public ArgBindingImpl.Builder parts(final Collection<CommandPart> parts) {
            this.parts = (ImmutableSet<CommandPart>)ImmutableSet.copyOf((Collection)parts);
            return this;
        }
        
        @Override
        public ArgBindingImpl build() {
            String missing = "";
            if (this.input == null) {
                missing += " input";
            }
            if (this.parts == null) {
                missing += " parts";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_ArgBindingImpl(this.input, this.parts, null);
        }
    }
}
