// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import com.google.common.collect.ImmutableList;

final class AutoValue_CommandMetadataImpl extends CommandMetadataImpl
{
    private final String calledName;
    private final ImmutableList<String> arguments;
    
    private AutoValue_CommandMetadataImpl(final String calledName, final ImmutableList<String> arguments) {
        this.calledName = calledName;
        this.arguments = arguments;
    }
    
    @Override
    public String getCalledName() {
        return this.calledName;
    }
    
    @Override
    public ImmutableList<String> getArguments() {
        return this.arguments;
    }
    
    @Override
    public String toString() {
        return "CommandMetadataImpl{calledName=" + this.calledName + ", arguments=" + this.arguments + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandMetadataImpl) {
            final CommandMetadataImpl that = (CommandMetadataImpl)o;
            return this.calledName.equals(that.getCalledName()) && this.arguments.equals((Object)that.getArguments());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.calledName.hashCode();
        h$ *= 1000003;
        h$ ^= this.arguments.hashCode();
        return h$;
    }
    
    static final class Builder implements CommandMetadataImpl.Builder
    {
        private String calledName;
        private ImmutableList<String> arguments;
        
        @Override
        public CommandMetadataImpl.Builder calledName(final String calledName) {
            if (calledName == null) {
                throw new NullPointerException("Null calledName");
            }
            this.calledName = calledName;
            return this;
        }
        
        @Override
        public CommandMetadataImpl.Builder arguments(final Collection<String> arguments) {
            this.arguments = (ImmutableList<String>)ImmutableList.copyOf((Collection)arguments);
            return this;
        }
        
        @Override
        public CommandMetadataImpl build() {
            String missing = "";
            if (this.calledName == null) {
                missing += " calledName";
            }
            if (this.arguments == null) {
                missing += " arguments";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandMetadataImpl(this.calledName, this.arguments, null);
        }
    }
}
