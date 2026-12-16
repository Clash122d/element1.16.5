// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;

@ElementTypesAreNonnullByDefault
@Beta
public interface MutableNetwork<N, E> extends Network<N, E>
{
    @CanIgnoreReturnValue
    boolean addNode(final N node);
    
    @CanIgnoreReturnValue
    boolean addEdge(final N nodeU, final N nodeV, final E edge);
    
    @CanIgnoreReturnValue
    boolean addEdge(final EndpointPair<N> endpoints, final E edge);
    
    @CanIgnoreReturnValue
    boolean removeNode(final N node);
    
    @CanIgnoreReturnValue
    boolean removeEdge(final E edge);
}
