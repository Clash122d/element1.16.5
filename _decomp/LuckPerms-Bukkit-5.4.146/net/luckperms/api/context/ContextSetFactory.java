// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.context;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public interface ContextSetFactory
{
    ImmutableContextSet.Builder immutableBuilder();
    
    ImmutableContextSet immutableOf(final String p0, final String p1);
    
    ImmutableContextSet immutableEmpty();
    
    MutableContextSet mutable();
}
