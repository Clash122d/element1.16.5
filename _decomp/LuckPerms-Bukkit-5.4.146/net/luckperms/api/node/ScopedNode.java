// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

public interface ScopedNode<N extends ScopedNode<N, B>, B extends NodeBuilder<N, B>> extends Node
{
    NodeType<N> getType();
    
    B toBuilder();
}
