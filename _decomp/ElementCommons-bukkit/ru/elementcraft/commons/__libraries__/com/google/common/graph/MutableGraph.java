// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;

@ElementTypesAreNonnullByDefault
@Beta
public interface MutableGraph<N> extends Graph<N>
{
    @CanIgnoreReturnValue
    boolean addNode(final N node);
    
    @CanIgnoreReturnValue
    boolean putEdge(final N nodeU, final N nodeV);
    
    @CanIgnoreReturnValue
    boolean putEdge(final EndpointPair<N> endpoints);
    
    @CanIgnoreReturnValue
    boolean removeNode(final N node);
    
    @CanIgnoreReturnValue
    boolean removeEdge(final N nodeU, final N nodeV);
    
    @CanIgnoreReturnValue
    boolean removeEdge(final EndpointPair<N> endpoints);
}
