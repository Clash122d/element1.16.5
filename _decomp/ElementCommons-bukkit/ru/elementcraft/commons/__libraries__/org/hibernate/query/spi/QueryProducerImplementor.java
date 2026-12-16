// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.Query;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NativeQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.MutationQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi.NativeQueryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryProducer;

public interface QueryProducerImplementor extends QueryProducer
{
    SessionFactoryImplementor getFactory();
    
    FlushMode getHibernateFlushMode();
    
    CacheMode getCacheMode();
    
    QueryImplementor getNamedQuery(final String p0);
    
    @Deprecated
    QueryImplementor createQuery(final String p0);
    
     <R> QueryImplementor<R> createQuery(final String p0, final Class<R> p1);
    
    @Deprecated
    QueryImplementor createNamedQuery(final String p0);
    
     <R> QueryImplementor<R> createNamedQuery(final String p0, final Class<R> p1);
    
    @Deprecated
    NativeQueryImplementor createNativeQuery(final String p0);
    
     <R> NativeQueryImplementor<R> createNativeQuery(final String p0, final Class<R> p1);
    
     <R> NativeQueryImplementor<R> createNativeQuery(final String p0, final Class<R> p1, final String p2);
    
    @Deprecated
    NativeQueryImplementor createNativeQuery(final String p0, final String p1);
    
     <R> NativeQueryImplementor<R> createNativeQuery(final String p0, final String p1, final Class<R> p2);
    
    @Deprecated
    NativeQueryImplementor getNamedNativeQuery(final String p0);
    
    @Deprecated
    NativeQueryImplementor getNamedNativeQuery(final String p0, final String p1);
    
    MutationQuery createMutationQuery(final String p0);
    
    MutationQuery createNamedMutationQuery(final String p0);
    
    MutationQuery createNativeMutationQuery(final String p0);
    
    MutationQuery createMutationQuery(final CriteriaUpdate p0);
    
    MutationQuery createMutationQuery(final CriteriaDelete p0);
    
     <R> QueryImplementor<R> createQuery(final CriteriaQuery<R> p0);
    
    @Deprecated
    QueryImplementor createQuery(final CriteriaUpdate p0);
    
    @Deprecated
    QueryImplementor createQuery(final CriteriaDelete p0);
}
