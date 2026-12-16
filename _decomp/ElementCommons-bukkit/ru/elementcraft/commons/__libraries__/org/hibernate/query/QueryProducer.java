// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;

public interface QueryProducer
{
    @Deprecated(since = "6.0")
    Query createQuery(final String p0);
    
     <R> Query<R> createQuery(final String p0, final Class<R> p1);
    
     <R> Query<R> createQuery(final CriteriaQuery<R> p0);
    
    @Deprecated(since = "6.0")
    Query createQuery(final CriteriaUpdate p0);
    
    @Deprecated(since = "6.0")
    Query createQuery(final CriteriaDelete p0);
    
    @Deprecated(since = "6.0")
    NativeQuery createNativeQuery(final String p0);
    
     <R> NativeQuery<R> createNativeQuery(final String p0, final Class<R> p1);
    
     <R> NativeQuery<R> createNativeQuery(final String p0, final Class<R> p1, final String p2);
    
    @Deprecated(since = "6.0")
    NativeQuery createNativeQuery(final String p0, final String p1);
    
     <R> NativeQuery<R> createNativeQuery(final String p0, final String p1, final Class<R> p2);
    
    @Deprecated(since = "6.3")
    SelectionQuery<?> createSelectionQuery(final String p0);
    
     <R> SelectionQuery<R> createSelectionQuery(final String p0, final Class<R> p1);
    
     <R> SelectionQuery<R> createSelectionQuery(final CriteriaQuery<R> p0);
    
    MutationQuery createMutationQuery(final String p0);
    
    MutationQuery createMutationQuery(final CriteriaUpdate p0);
    
    MutationQuery createMutationQuery(final CriteriaDelete p0);
    
    MutationQuery createMutationQuery(final JpaCriteriaInsertSelect p0);
    
    MutationQuery createMutationQuery(final JpaCriteriaInsert p0);
    
    MutationQuery createNativeMutationQuery(final String p0);
    
    @Deprecated(since = "6.0")
    Query createNamedQuery(final String p0);
    
     <R> Query<R> createNamedQuery(final String p0, final Class<R> p1);
    
    @Deprecated(since = "6.3")
    SelectionQuery<?> createNamedSelectionQuery(final String p0);
    
     <R> SelectionQuery<R> createNamedSelectionQuery(final String p0, final Class<R> p1);
    
    MutationQuery createNamedMutationQuery(final String p0);
    
    @Deprecated(since = "6.0")
    Query getNamedQuery(final String p0);
    
    @Deprecated(since = "6.0")
    NativeQuery getNamedNativeQuery(final String p0);
    
    @Deprecated(since = "6.0")
    NativeQuery getNamedNativeQuery(final String p0, final String p1);
}
