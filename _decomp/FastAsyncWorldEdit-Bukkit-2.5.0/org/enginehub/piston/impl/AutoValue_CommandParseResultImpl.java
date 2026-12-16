// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.ArgBinding;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;

final class AutoValue_CommandParseResultImpl extends CommandParseResultImpl
{
    private final ImmutableList<Command> executionPath;
    private final ImmutableList<ArgBinding> boundArguments;
    private final CommandParameters parameters;
    
    private AutoValue_CommandParseResultImpl(final ImmutableList<Command> executionPath, final ImmutableList<ArgBinding> boundArguments, final CommandParameters parameters) {
        this.executionPath = executionPath;
        this.boundArguments = boundArguments;
        this.parameters = parameters;
    }
    
    @Override
    public ImmutableList<Command> getExecutionPath() {
        return this.executionPath;
    }
    
    @Override
    public ImmutableList<ArgBinding> getBoundArguments() {
        return this.boundArguments;
    }
    
    @Override
    public CommandParameters getParameters() {
        return this.parameters;
    }
    
    @Override
    public String toString() {
        return "CommandParseResultImpl{executionPath=" + this.executionPath + ", boundArguments=" + this.boundArguments + ", parameters=" + this.parameters + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof CommandParseResultImpl) {
            final CommandParseResultImpl that = (CommandParseResultImpl)o;
            return this.executionPath.equals((Object)that.getExecutionPath()) && this.boundArguments.equals((Object)that.getBoundArguments()) && this.parameters.equals(that.getParameters());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.executionPath.hashCode();
        h$ *= 1000003;
        h$ ^= this.boundArguments.hashCode();
        h$ *= 1000003;
        h$ ^= this.parameters.hashCode();
        return h$;
    }
    
    static final class Builder extends CommandParseResultImpl.Builder
    {
        private ImmutableList.Builder<Command> executionPathBuilder$;
        private ImmutableList<Command> executionPath;
        private ImmutableList.Builder<ArgBinding> boundArgumentsBuilder$;
        private ImmutableList<ArgBinding> boundArguments;
        private CommandParameters parameters;
        
        @Override
        ImmutableList.Builder<Command> executionPathBuilder() {
            if (this.executionPathBuilder$ == null) {
                this.executionPathBuilder$ = (ImmutableList.Builder<Command>)ImmutableList.builder();
            }
            return this.executionPathBuilder$;
        }
        
        @Override
        public ImmutableList<Command> getExecutionPath() {
            if (this.executionPathBuilder$ != null) {
                return (ImmutableList<Command>)this.executionPathBuilder$.build();
            }
            if (this.executionPath == null) {
                this.executionPath = (ImmutableList<Command>)ImmutableList.of();
            }
            return this.executionPath;
        }
        
        @Override
        ImmutableList.Builder<ArgBinding> boundArgumentsBuilder() {
            if (this.boundArgumentsBuilder$ == null) {
                this.boundArgumentsBuilder$ = (ImmutableList.Builder<ArgBinding>)ImmutableList.builder();
            }
            return this.boundArgumentsBuilder$;
        }
        
        @Override
        public CommandParseResultImpl.Builder parameters(final CommandParameters parameters) {
            if (parameters == null) {
                throw new NullPointerException("Null parameters");
            }
            this.parameters = parameters;
            return this;
        }
        
        @Override
        public CommandParseResultImpl build() {
            if (this.executionPathBuilder$ != null) {
                this.executionPath = (ImmutableList<Command>)this.executionPathBuilder$.build();
            }
            else if (this.executionPath == null) {
                this.executionPath = (ImmutableList<Command>)ImmutableList.of();
            }
            if (this.boundArgumentsBuilder$ != null) {
                this.boundArguments = (ImmutableList<ArgBinding>)this.boundArgumentsBuilder$.build();
            }
            else if (this.boundArguments == null) {
                this.boundArguments = (ImmutableList<ArgBinding>)ImmutableList.of();
            }
            String missing = "";
            if (this.parameters == null) {
                missing += " parameters";
            }
            if (!missing.isEmpty()) {
                throw new IllegalStateException("Missing required properties:" + missing);
            }
            return new AutoValue_CommandParseResultImpl(this.executionPath, this.boundArguments, this.parameters, null);
        }
    }
}
