// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.google.auto.value.AutoValue;
import org.enginehub.piston.CommandMetadata;

@AutoValue
abstract class CommandMetadataImpl implements CommandMetadata
{
    static Builder builder() {
        return new AutoValue_CommandMetadataImpl.Builder();
    }
    
    @Override
    public abstract String getCalledName();
    
    @Override
    public abstract ImmutableList<String> getArguments();
    
    @AutoValue.Builder
    interface Builder
    {
        Builder calledName(final String p0);
        
        Builder arguments(final Collection<String> p0);
        
        CommandMetadataImpl build();
    }
}
