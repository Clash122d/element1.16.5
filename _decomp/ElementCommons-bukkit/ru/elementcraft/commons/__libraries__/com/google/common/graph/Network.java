// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Optional;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;

@DoNotMock("Use NetworkBuilder to create a real instance")
@ElementTypesAreNonnullByDefault
@Beta
public interface Network<N, E> extends SuccessorsFunction<N>, PredecessorsFunction<N>
{
    Set<N> nodes();
    
    Set<E> edges();
    
    Graph<N> asGraph();
    
    boolean isDirected();
    
    boolean allowsParallelEdges();
    
    boolean allowsSelfLoops();
    
    ElementOrder<N> nodeOrder();
    
    ElementOrder<E> edgeOrder();
    
    Set<N> adjacentNodes(final N node);
    
    Set<N> predecessors(final N node);
    
    Set<N> successors(final N node);
    
    Set<E> incidentEdges(final N node);
    
    Set<E> inEdges(final N node);
    
    Set<E> outEdges(final N node);
    
    int degree(final N node);
    
    int inDegree(final N node);
    
    int outDegree(final N node);
    
    EndpointPair<N> incidentNodes(final E edge);
    
    Set<E> adjacentEdges(final E edge);
    
    Set<E> edgesConnecting(final N nodeU, final N nodeV);
    
    Set<E> edgesConnecting(final EndpointPair<N> endpoints);
    
    Optional<E> edgeConnecting(final N nodeU, final N nodeV);
    
    Optional<E> edgeConnecting(final EndpointPair<N> endpoints);
    
    @CheckForNull
    E edgeConnectingOrNull(final N nodeU, final N nodeV);
    
    @CheckForNull
    E edgeConnectingOrNull(final EndpointPair<N> endpoints);
    
    boolean hasEdgeConnecting(final N nodeU, final N nodeV);
    
    boolean hasEdgeConnecting(final EndpointPair<N> endpoints);
    
    boolean equals(@CheckForNull final Object object);
    
    int hashCode();
}
