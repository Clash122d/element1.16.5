// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Optional;

@ElementTypesAreNonnullByDefault
abstract class AbstractGraphBuilder<N>
{
    final boolean directed;
    boolean allowsSelfLoops;
    ElementOrder<N> nodeOrder;
    ElementOrder<N> incidentEdgeOrder;
    Optional<Integer> expectedNodeCount;
    
    AbstractGraphBuilder(final boolean directed) {
        this.allowsSelfLoops = false;
        this.nodeOrder = ElementOrder.insertion();
        this.incidentEdgeOrder = ElementOrder.unordered();
        this.expectedNodeCount = Optional.absent();
        this.directed = directed;
    }
}
