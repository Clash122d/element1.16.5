// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.Set;

public interface From<Z, X> extends Path<X>, FetchParent<Z, X>
{
    Set<Join<X, ?>> getJoins();
    
    boolean isCorrelated();
    
    From<Z, X> getCorrelationParent();
    
     <Y> Join<X, Y> join(final SingularAttribute<? super X, Y> p0);
    
     <Y> Join<X, Y> join(final SingularAttribute<? super X, Y> p0, final JoinType p1);
    
     <Y> CollectionJoin<X, Y> join(final CollectionAttribute<? super X, Y> p0);
    
     <Y> SetJoin<X, Y> join(final SetAttribute<? super X, Y> p0);
    
     <Y> ListJoin<X, Y> join(final ListAttribute<? super X, Y> p0);
    
     <K, V> MapJoin<X, K, V> join(final MapAttribute<? super X, K, V> p0);
    
     <Y> CollectionJoin<X, Y> join(final CollectionAttribute<? super X, Y> p0, final JoinType p1);
    
     <Y> SetJoin<X, Y> join(final SetAttribute<? super X, Y> p0, final JoinType p1);
    
     <Y> ListJoin<X, Y> join(final ListAttribute<? super X, Y> p0, final JoinType p1);
    
     <K, V> MapJoin<X, K, V> join(final MapAttribute<? super X, K, V> p0, final JoinType p1);
    
     <X, Y> Join<X, Y> join(final String p0);
    
     <X, Y> CollectionJoin<X, Y> joinCollection(final String p0);
    
     <X, Y> SetJoin<X, Y> joinSet(final String p0);
    
     <X, Y> ListJoin<X, Y> joinList(final String p0);
    
     <X, K, V> MapJoin<X, K, V> joinMap(final String p0);
    
     <X, Y> Join<X, Y> join(final String p0, final JoinType p1);
    
     <X, Y> CollectionJoin<X, Y> joinCollection(final String p0, final JoinType p1);
    
     <X, Y> SetJoin<X, Y> joinSet(final String p0, final JoinType p1);
    
     <X, Y> ListJoin<X, Y> joinList(final String p0, final JoinType p1);
    
     <X, K, V> MapJoin<X, K, V> joinMap(final String p0, final JoinType p1);
}
