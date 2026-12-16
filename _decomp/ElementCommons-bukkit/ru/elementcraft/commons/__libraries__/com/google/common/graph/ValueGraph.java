// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Optional;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;

@ElementTypesAreNonnullByDefault
@Beta
public interface ValueGraph<N, V> extends BaseGraph<N>
{
    Set<N> nodes();
    
    Set<EndpointPair<N>> edges();
    
    Graph<N> asGraph();
    
    boolean isDirected();
    
    boolean allowsSelfLoops();
    
    ElementOrder<N> nodeOrder();
    
    ElementOrder<N> incidentEdgeOrder();
    
    Set<N> adjacentNodes(final N node);
    
    Set<N> predecessors(final N node);
    
    Set<N> successors(final N node);
    
    Set<EndpointPair<N>> incidentEdges(final N node);
    
    int degree(final N node);
    
    int inDegree(final N node);
    
    int outDegree(final N node);
    
    boolean hasEdgeConnecting(final N nodeU, final N nodeV);
    
    boolean hasEdgeConnecting(final EndpointPair<N> endpoints);
    
    Optional<V> edgeValue(final N nodeU, final N nodeV);
    
    Optional<V> edgeValue(final EndpointPair<N> endpoints);
    
    @CheckForNull
    V edgeValueOrDefault(final N nodeU, final N nodeV, @CheckForNull final V defaultValue);
    
    @CheckForNull
    V edgeValueOrDefault(final EndpointPair<N> endpoints, @CheckForNull final V defaultValue);
    
    boolean equals(@CheckForNull final Object object);
    
    int hashCode();
}
