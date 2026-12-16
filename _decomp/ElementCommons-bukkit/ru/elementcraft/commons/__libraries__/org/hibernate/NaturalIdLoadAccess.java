// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.util.Optional;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;

public interface NaturalIdLoadAccess<T>
{
    NaturalIdLoadAccess<T> with(final LockOptions p0);
    
    default NaturalIdLoadAccess<T> withFetchGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.FETCH);
    }
    
    default NaturalIdLoadAccess<T> withLoadGraph(final RootGraph<T> graph) {
        return this.with(graph, GraphSemantic.LOAD);
    }
    
    NaturalIdLoadAccess<T> with(final RootGraph<T> p0, final GraphSemantic p1);
    
    NaturalIdLoadAccess<T> enableFetchProfile(final String p0);
    
    NaturalIdLoadAccess<T> disableFetchProfile(final String p0);
    
     <X> NaturalIdLoadAccess<T> using(final SingularAttribute<? super T, X> p0, final X p1);
    
    NaturalIdLoadAccess<T> using(final String p0, final Object p1);
    
    NaturalIdLoadAccess<T> using(final Map<String, ?> p0);
    
    @Deprecated(since = "6.3")
    NaturalIdLoadAccess<T> using(final Object... p0);
    
    NaturalIdLoadAccess<T> setSynchronizationEnabled(final boolean p0);
    
    T getReference();
    
    T load();
    
    Optional<T> loadOptional();
}
