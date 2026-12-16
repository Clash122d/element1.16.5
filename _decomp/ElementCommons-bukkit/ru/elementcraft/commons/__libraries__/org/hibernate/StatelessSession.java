// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityGraph;

public interface StatelessSession extends SharedSessionContract
{
    void close();
    
    Object insert(final Object p0);
    
    Object insert(final String p0, final Object p1);
    
    void update(final Object p0);
    
    void update(final String p0, final Object p1);
    
    void delete(final Object p0);
    
    void delete(final String p0, final Object p1);
    
    @Incubating
    void upsert(final Object p0);
    
    @Incubating
    void upsert(final String p0, final Object p1);
    
    Object get(final String p0, final Object p1);
    
     <T> T get(final Class<T> p0, final Object p1);
    
    Object get(final String p0, final Object p1, final LockMode p2);
    
     <T> T get(final Class<T> p0, final Object p1, final LockMode p2);
    
     <T> T get(final EntityGraph<T> p0, final GraphSemantic p1, final Object p2);
    
     <T> T get(final EntityGraph<T> p0, final GraphSemantic p1, final Object p2, final LockMode p3);
    
    void refresh(final Object p0);
    
    void refresh(final String p0, final Object p1);
    
    void refresh(final Object p0, final LockMode p1);
    
    void refresh(final String p0, final Object p1, final LockMode p2);
    
    void fetch(final Object p0);
    
    Object getIdentifier(final Object p0);
}
