// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaCteContainer extends JpaCriteriaNode
{
    Collection<? extends JpaCteCriteria<?>> getCteCriterias();
    
     <T> JpaCteCriteria<T> getCteCriteria(final String p0);
    
     <T> JpaCteCriteria<T> with(final AbstractQuery<T> p0);
    
     <T> JpaCteCriteria<T> withRecursiveUnionAll(final AbstractQuery<T> p0, final Function<JpaCteCriteria<T>, AbstractQuery<T>> p1);
    
     <T> JpaCteCriteria<T> withRecursiveUnionDistinct(final AbstractQuery<T> p0, final Function<JpaCteCriteria<T>, AbstractQuery<T>> p1);
    
     <T> JpaCteCriteria<T> with(final String p0, final AbstractQuery<T> p1);
    
     <T> JpaCteCriteria<T> withRecursiveUnionAll(final String p0, final AbstractQuery<T> p1, final Function<JpaCteCriteria<T>, AbstractQuery<T>> p2);
    
     <T> JpaCteCriteria<T> withRecursiveUnionDistinct(final String p0, final AbstractQuery<T> p1, final Function<JpaCteCriteria<T>, AbstractQuery<T>> p2);
}
