// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.cacheddata;

import net.luckperms.api.node.Node;

public interface Result<T, N extends Node>
{
    T result();
    
    N node();
}
