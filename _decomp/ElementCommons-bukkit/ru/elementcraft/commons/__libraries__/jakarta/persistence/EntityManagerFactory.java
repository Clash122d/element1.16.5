// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Metamodel;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import java.util.Map;

public interface EntityManagerFactory extends AutoCloseable
{
    EntityManager createEntityManager();
    
    EntityManager createEntityManager(final Map p0);
    
    EntityManager createEntityManager(final SynchronizationType p0);
    
    EntityManager createEntityManager(final SynchronizationType p0, final Map p1);
    
    CriteriaBuilder getCriteriaBuilder();
    
    Metamodel getMetamodel();
    
    boolean isOpen();
    
    void close();
    
    Map<String, Object> getProperties();
    
    Cache getCache();
    
    PersistenceUnitUtil getPersistenceUnitUtil();
    
    void addNamedQuery(final String p0, final Query p1);
    
     <T> T unwrap(final Class<T> p0);
    
     <T> void addNamedEntityGraph(final String p0, final EntityGraph<T> p1);
}
