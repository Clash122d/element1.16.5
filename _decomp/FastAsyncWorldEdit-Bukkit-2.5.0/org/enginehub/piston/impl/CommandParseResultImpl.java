// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.ArgBinding;
import org.enginehub.piston.Command;
import com.google.common.collect.ImmutableList;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.CommandParseResult;

@AutoValue
abstract class CommandParseResultImpl implements CommandParseResult
{
    static Builder builder() {
        return new AutoValue_CommandParseResultImpl.Builder();
    }
    
    @Override
    public abstract ImmutableList<Command> getExecutionPath();
    
    @Override
    public abstract ImmutableList<ArgBinding> getBoundArguments();
    
    @Override
    public abstract CommandParameters getParameters();
    
    @AutoValue.Builder
    abstract static class Builder
    {
        public final Builder addCommand(final Command command) {
            this.executionPathBuilder().add((Object)command);
            return this;
        }
        
        abstract ImmutableList.Builder<Command> executionPathBuilder();
        
        public abstract ImmutableList<Command> getExecutionPath();
        
        public final Builder addArgument(final ArgBinding argBinding) {
            this.boundArgumentsBuilder().add((Object)argBinding);
            return this;
        }
        
        abstract ImmutableList.Builder<ArgBinding> boundArgumentsBuilder();
        
        public abstract Builder parameters(final CommandParameters p0);
        
        public abstract CommandParseResultImpl build();
    }
}
