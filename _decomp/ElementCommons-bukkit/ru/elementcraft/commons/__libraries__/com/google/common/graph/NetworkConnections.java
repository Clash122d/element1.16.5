// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Set;

@ElementTypesAreNonnullByDefault
interface NetworkConnections<N, E>
{
    Set<N> adjacentNodes();
    
    Set<N> predecessors();
    
    Set<N> successors();
    
    Set<E> incidentEdges();
    
    Set<E> inEdges();
    
    Set<E> outEdges();
    
    Set<E> edgesConnecting(final N node);
    
    N adjacentNode(final E edge);
    
    @CheckForNull
    @CanIgnoreReturnValue
    N removeInEdge(final E edge, final boolean isSelfLoop);
    
    @CanIgnoreReturnValue
    N removeOutEdge(final E edge);
    
    void addInEdge(final E edge, final N node, final boolean isSelfLoop);
    
    void addOutEdge(final E edge, final N node);
}
