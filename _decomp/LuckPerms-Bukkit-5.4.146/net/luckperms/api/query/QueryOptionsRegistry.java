// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public interface QueryOptionsRegistry
{
    QueryOptions defaultContextualOptions();
    
    QueryOptions defaultNonContextualOptions();
}
