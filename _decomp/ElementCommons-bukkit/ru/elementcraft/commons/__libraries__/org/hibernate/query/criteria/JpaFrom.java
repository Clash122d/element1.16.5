// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;

public interface JpaFrom<O, T> extends JpaPath<T>, JpaFetchParent<O, T>, From<O, T>
{
    JpaFrom<O, T> getCorrelationParent();
    
     <X> JpaEntityJoin<X> join(final Class<X> p0);
    
     <X> JpaEntityJoin<X> join(final EntityDomainType<X> p0);
    
     <X> JpaEntityJoin<X> join(final Class<X> p0, final SqmJoinType p1);
    
     <X> JpaEntityJoin<X> join(final EntityDomainType<X> p0, final SqmJoinType p1);
    
    @Incubating
     <X> JpaDerivedJoin<X> join(final Subquery<X> p0);
    
    @Incubating
     <X> JpaDerivedJoin<X> join(final Subquery<X> p0, final SqmJoinType p1);
    
    @Incubating
     <X> JpaDerivedJoin<X> joinLateral(final Subquery<X> p0);
    
    @Incubating
     <X> JpaDerivedJoin<X> joinLateral(final Subquery<X> p0, final SqmJoinType p1);
    
    @Incubating
     <X> JpaDerivedJoin<X> join(final Subquery<X> p0, final SqmJoinType p1, final boolean p2);
    
    @Incubating
     <X> JpaJoinedFrom<?, X> join(final JpaCteCriteria<X> p0);
    
    @Incubating
     <X> JpaJoinedFrom<?, X> join(final JpaCteCriteria<X> p0, final SqmJoinType p1);
    
    @Incubating
     <X> JpaCrossJoin<X> crossJoin(final Class<X> p0);
    
    @Incubating
     <X> JpaCrossJoin<X> crossJoin(final EntityDomainType<X> p0);
    
     <Y> JpaJoin<T, Y> join(final SingularAttribute<? super T, Y> p0);
    
     <Y> JpaJoin<T, Y> join(final SingularAttribute<? super T, Y> p0, final JoinType p1);
    
     <Y> JpaCollectionJoin<T, Y> join(final CollectionAttribute<? super T, Y> p0);
    
     <Y> JpaSetJoin<T, Y> join(final SetAttribute<? super T, Y> p0);
    
     <Y> JpaListJoin<T, Y> join(final ListAttribute<? super T, Y> p0);
    
     <K, V> JpaMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> p0);
    
     <Y> JpaCollectionJoin<T, Y> join(final CollectionAttribute<? super T, Y> p0, final JoinType p1);
    
     <Y> JpaSetJoin<T, Y> join(final SetAttribute<? super T, Y> p0, final JoinType p1);
    
     <Y> JpaListJoin<T, Y> join(final ListAttribute<? super T, Y> p0, final JoinType p1);
    
     <K, V> JpaMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> p0, final JoinType p1);
    
     <X, Y> JpaJoin<X, Y> join(final String p0);
    
     <X, Y> JpaCollectionJoin<X, Y> joinCollection(final String p0);
    
     <X, Y> JpaSetJoin<X, Y> joinSet(final String p0);
    
     <X, Y> JpaListJoin<X, Y> joinList(final String p0);
    
     <X, K, V> JpaMapJoin<X, K, V> joinMap(final String p0);
    
     <X, Y> JpaJoin<X, Y> join(final String p0, final JoinType p1);
    
     <X, Y> JpaCollectionJoin<X, Y> joinCollection(final String p0, final JoinType p1);
    
     <X, Y> JpaSetJoin<X, Y> joinSet(final String p0, final JoinType p1);
    
     <X, Y> JpaListJoin<X, Y> joinList(final String p0, final JoinType p1);
    
     <X, K, V> JpaMapJoin<X, K, V> joinMap(final String p0, final JoinType p1);
}
