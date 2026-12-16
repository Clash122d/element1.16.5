// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.ArgBinding;

@AutoValue
abstract class ArgBindingImpl implements ArgBinding
{
    static Builder builder() {
        return new AutoValue_ArgBindingImpl.Builder();
    }
    
    @Override
    public abstract String getInput();
    
    @Override
    public abstract ImmutableSet<CommandPart> getParts();
    
    @AutoValue.Builder
    interface Builder
    {
        Builder input(final String p0);
        
        Builder parts(final Collection<CommandPart> p0);
        
        ArgBindingImpl build();
    }
}
