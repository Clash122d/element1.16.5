// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface NaturalIdMultiLoadAccess<T>
{
    NaturalIdMultiLoadAccess<T> with(final LockOptions p0);
    
    NaturalIdMultiLoadAccess<T> with(final CacheMode p0);
    
    default NaturalIdMultiLoadAccess<T> withFetchGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.FETCH);
    }
    
    default NaturalIdMultiLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    @Deprecated(since = "6.3")
    default NaturalIdMultiLoadAccess<T> with(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    NaturalIdMultiLoadAccess<T> with(final RootGraph<T> p0, final GraphSemantic p1);
    
    NaturalIdMultiLoadAccess<T> withBatchSize(final int p0);
    
    NaturalIdMultiLoadAccess<T> enableReturnOfDeletedEntities(final boolean p0);
    
    NaturalIdMultiLoadAccess<T> enableOrderedReturn(final boolean p0);
    
    List<T> multiLoad(final Object... p0);
    
    List<T> multiLoad(final List<?> p0);
    
    @Deprecated(since = "6.3")
    default Map<String, ?> compoundValue(final Object... elements) {
        return CollectionHelper.asMap(elements);
    }
}
