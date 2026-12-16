// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.common.collect.Maps;
import java.util.Objects;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.Optional;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;

@ElementTypesAreNonnullByDefault
@Beta
public abstract class AbstractValueGraph<N, V> extends AbstractBaseGraph<N> implements ValueGraph<N, V>
{
    @Override
    public Graph<N> asGraph() {
        return new AbstractGraph<N>() {
            @Override
            public Set<N> nodes() {
                return AbstractValueGraph.this.nodes();
            }
            
            @Override
            public Set<EndpointPair<N>> edges() {
                return AbstractValueGraph.this.edges();
            }
            
            @Override
            public boolean isDirected() {
                return AbstractValueGraph.this.isDirected();
            }
            
            @Override
            public boolean allowsSelfLoops() {
                return AbstractValueGraph.this.allowsSelfLoops();
            }
            
            @Override
            public ElementOrder<N> nodeOrder() {
                return AbstractValueGraph.this.nodeOrder();
            }
            
            @Override
            public ElementOrder<N> incidentEdgeOrder() {
                return AbstractValueGraph.this.incidentEdgeOrder();
            }
            
            @Override
            public Set<N> adjacentNodes(final N node) {
                return AbstractValueGraph.this.adjacentNodes(node);
            }
            
            @Override
            public Set<N> predecessors(final N node) {
                return AbstractValueGraph.this.predecessors(node);
            }
            
            @Override
            public Set<N> successors(final N node) {
                return AbstractValueGraph.this.successors(node);
            }
            
            @Override
            public int degree(final N node) {
                return AbstractValueGraph.this.degree();
            }
            
            @Override
            public int inDegree(final N node) {
                return AbstractValueGraph.this.inDegree();
            }
            
            @Override
            public int outDegree(final N node) {
                return AbstractValueGraph.this.outDegree();
            }
        };
    }
    
    @Override
    public Optional<V> edgeValue(final N nodeU, final N nodeV) {
        return Optional.ofNullable(this.edgeValueOrDefault(nodeU, nodeV, null));
    }
    
    @Override
    public Optional<V> edgeValue(final EndpointPair<N> endpoints) {
        return Optional.ofNullable(this.edgeValueOrDefault(endpoints, null));
    }
    
    @Override
    public final boolean equals(@CheckForNull final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ValueGraph)) {
            return false;
        }
        final ValueGraph<?, ?> other = (ValueGraph<?, ?>)obj;
        return this.isDirected() == other.isDirected() && this.nodes().equals(other.nodes()) && edgeValueMap((ValueGraph<Object, Object>)this).equals(edgeValueMap(other));
    }
    
    @Override
    public final int hashCode() {
        return edgeValueMap((ValueGraph<Object, Object>)this).hashCode();
    }
    
    @Override
    public String toString() {
        return "isDirected: " + this.isDirected() + ", allowsSelfLoops: " + this.allowsSelfLoops() + ", nodes: " + this.nodes() + ", edges: " + edgeValueMap((ValueGraph<Object, Object>)this);
    }
    
    private static <N, V> Map<EndpointPair<N>, V> edgeValueMap(final ValueGraph<N, V> graph) {
        return Maps.asMap(graph.edges(), edge -> Objects.requireNonNull((Object)graph.edgeValueOrDefault(edge.nodeU(), edge.nodeV(), null)));
    }
}
