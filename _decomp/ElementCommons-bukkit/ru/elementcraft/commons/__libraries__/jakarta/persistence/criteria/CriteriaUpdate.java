// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;

public interface CriteriaUpdate<T> extends CommonAbstractCriteria
{
    Root<T> from(final Class<T> p0);
    
    Root<T> from(final EntityType<T> p0);
    
    Root<T> getRoot();
    
     <Y, X extends Y> CriteriaUpdate<T> set(final SingularAttribute<? super T, Y> p0, final X p1);
    
     <Y> CriteriaUpdate<T> set(final SingularAttribute<? super T, Y> p0, final Expression<? extends Y> p1);
    
     <Y, X extends Y> CriteriaUpdate<T> set(final Path<Y> p0, final X p1);
    
     <Y> CriteriaUpdate<T> set(final Path<Y> p0, final Expression<? extends Y> p1);
    
    CriteriaUpdate<T> set(final String p0, final Object p1);
    
    CriteriaUpdate<T> where(final Expression<Boolean> p0);
    
    CriteriaUpdate<T> where(final Predicate... p0);
}
