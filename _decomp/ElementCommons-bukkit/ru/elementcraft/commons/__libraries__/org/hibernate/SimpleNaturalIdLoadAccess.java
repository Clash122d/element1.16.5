// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Optional;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface SimpleNaturalIdLoadAccess<T>
{
    SimpleNaturalIdLoadAccess<T> with(final LockOptions p0);
    
    default SimpleNaturalIdLoadAccess<T> withFetchGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.FETCH);
    }
    
    default SimpleNaturalIdLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    SimpleNaturalIdLoadAccess<T> with(final RootGraph<T> p0, final GraphSemantic p1);
    
    SimpleNaturalIdLoadAccess<T> enableFetchProfile(final String p0);
    
    SimpleNaturalIdLoadAccess<T> disableFetchProfile(final String p0);
    
    SimpleNaturalIdLoadAccess<T> setSynchronizationEnabled(final boolean p0);
    
    T getReference(final Object p0);
    
    T load(final Object p0);
    
    Optional<T> loadOptional(final Object p0);
}
