// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface MultiIdentifierLoadAccess<T>
{
    MultiIdentifierLoadAccess<T> with(final LockOptions p0);
    
    MultiIdentifierLoadAccess<T> with(final CacheMode p0);
    
    default MultiIdentifierLoadAccess<T> withFetchGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.FETCH);
    }
    
    default MultiIdentifierLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    @Deprecated(since = "6.3")
    default MultiIdentifierLoadAccess<T> with(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    MultiIdentifierLoadAccess<T> with(final RootGraph<T> p0, final GraphSemantic p1);
    
    MultiIdentifierLoadAccess<T> withBatchSize(final int p0);
    
    MultiIdentifierLoadAccess<T> enableSessionCheck(final boolean p0);
    
    MultiIdentifierLoadAccess<T> enableReturnOfDeletedEntities(final boolean p0);
    
    MultiIdentifierLoadAccess<T> enableOrderedReturn(final boolean p0);
    
     <K> List<T> multiLoad(final K... p0);
    
     <K> List<T> multiLoad(final List<K> p0);
}
