// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Iterator;
import java.util.Set;

@ElementTypesAreNonnullByDefault
interface GraphConnections<N, V>
{
    Set<N> adjacentNodes();
    
    Set<N> predecessors();
    
    Set<N> successors();
    
    Iterator<EndpointPair<N>> incidentEdgeIterator(final N thisNode);
    
    @CheckForNull
    V value(final N node);
    
    void removePredecessor(final N node);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V removeSuccessor(final N node);
    
    void addPredecessor(final N node, final V value);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V addSuccessor(final N node, final V value);
}
