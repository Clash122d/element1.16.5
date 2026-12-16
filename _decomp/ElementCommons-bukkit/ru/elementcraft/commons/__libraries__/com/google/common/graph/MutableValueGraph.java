// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.graph;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;

@ElementTypesAreNonnullByDefault
@Beta
public interface MutableValueGraph<N, V> extends ValueGraph<N, V>
{
    @CanIgnoreReturnValue
    boolean addNode(final N node);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V putEdgeValue(final N nodeU, final N nodeV, final V value);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V putEdgeValue(final EndpointPair<N> endpoints, final V value);
    
    @CanIgnoreReturnValue
    boolean removeNode(final N node);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V removeEdge(final N nodeU, final N nodeV);
    
    @CheckForNull
    @CanIgnoreReturnValue
    V removeEdge(final EndpointPair<N> endpoints);
}
