// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Fetch;

public interface JpaFetch<O, T> extends JpaFetchParent<O, T>, Fetch<O, T>
{
    Set<Fetch<T, ?>> getFetches();
    
     <Y> JpaFetch<T, Y> fetch(final SingularAttribute<? super T, Y> p0);
    
     <Y> JpaFetch<T, Y> fetch(final SingularAttribute<? super T, Y> p0, final JoinType p1);
    
     <Y> JpaFetch<T, Y> fetch(final PluralAttribute<? super T, ?, Y> p0);
    
     <Y> JpaFetch<T, Y> fetch(final PluralAttribute<? super T, ?, Y> p0, final JoinType p1);
    
     <X, Y> JpaFetch<X, Y> fetch(final String p0);
    
     <X, Y> JpaFetch<X, Y> fetch(final String p0, final JoinType p1);
    
    JpaJoin<O, T> on(final JpaExpression<Boolean> p0);
    
    JpaJoin<O, T> on(final JpaPredicate... p0);
}
