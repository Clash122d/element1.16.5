// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface IdentifierLoadAccess<T>
{
    IdentifierLoadAccess<T> with(final LockOptions p0);
    
    IdentifierLoadAccess<T> with(final CacheMode p0);
    
    IdentifierLoadAccess<T> withReadOnly(final boolean p0);
    
    default IdentifierLoadAccess<T> withFetchGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.FETCH);
    }
    
    default IdentifierLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    @Deprecated(since = "6.3")
    default IdentifierLoadAccess<T> with(final RootGraph<T> graph) {
        return this.withLoadGraph(graph);
    }
    
    IdentifierLoadAccess<T> with(final RootGraph<T> p0, final GraphSemantic p1);
    
    IdentifierLoadAccess<T> enableFetchProfile(final String p0);
    
    IdentifierLoadAccess<T> disableFetchProfile(final String p0);
    
    T getReference(final Object p0);
    
    T load(final Object p0);
    
    Optional<T> loadOptional(final Object p0);
}
