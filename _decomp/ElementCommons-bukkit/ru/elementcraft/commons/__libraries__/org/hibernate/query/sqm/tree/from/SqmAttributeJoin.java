// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFetch;

public interface SqmAttributeJoin<O, T> extends SqmQualifiedJoin<O, T>, JpaFetch<O, T>, JpaJoin<O, T>
{
    SqmFrom<?, O> getLhs();
    
    default boolean isImplicitlySelectable() {
        return !this.isFetched();
    }
    
    SqmPathSource<T> getReferencedPathSource();
    
    JavaType<T> getJavaTypeDescriptor();
    
    boolean isFetched();
    
    @Internal
    void clearFetched();
    
    SqmPredicate getJoinPredicate();
    
    void setJoinPredicate(final SqmPredicate p0);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final Class<S> p0);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final EntityDomainType<S> p0);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final Class<S> p0, final String p1);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final EntityDomainType<S> p0, final String p1);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final Class<S> p0, final String p1, final boolean p2);
    
     <S extends T> SqmAttributeJoin<O, S> treatAs(final EntityDomainType<S> p0, final String p1, final boolean p2);
    
    @Deprecated
    @Remove
    SqmAttributeJoin makeCopy(final SqmCreationProcessingState p0);
}
