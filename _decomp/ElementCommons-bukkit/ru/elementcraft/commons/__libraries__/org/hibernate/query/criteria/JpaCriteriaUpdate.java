// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;

public interface JpaCriteriaUpdate<T> extends JpaManipulationCriteria<T>, CriteriaUpdate<T>
{
    boolean isVersioned();
    
    JpaCriteriaUpdate<T> versioned();
    
    JpaCriteriaUpdate<T> versioned(final boolean p0);
    
    JpaRoot<T> from(final Class<T> p0);
    
    JpaRoot<T> from(final EntityType<T> p0);
    
     <Y, X extends Y> JpaCriteriaUpdate<T> set(final SingularAttribute<? super T, Y> p0, final X p1);
    
     <Y> JpaCriteriaUpdate<T> set(final SingularAttribute<? super T, Y> p0, final Expression<? extends Y> p1);
    
     <Y, X extends Y> JpaCriteriaUpdate<T> set(final Path<Y> p0, final X p1);
    
     <Y> JpaCriteriaUpdate<T> set(final Path<Y> p0, final Expression<? extends Y> p1);
    
    JpaCriteriaUpdate<T> set(final String p0, final Object p1);
    
    JpaRoot<T> getRoot();
    
    JpaCriteriaUpdate<T> where(final Expression<Boolean> p0);
    
    JpaCriteriaUpdate<T> where(final Predicate... p0);
}
