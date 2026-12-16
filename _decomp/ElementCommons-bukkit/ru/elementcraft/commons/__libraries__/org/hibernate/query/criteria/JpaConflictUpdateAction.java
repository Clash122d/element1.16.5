// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface JpaConflictUpdateAction<T>
{
     <Y, X extends Y> JpaConflictUpdateAction<T> set(final SingularAttribute<? super T, Y> p0, final X p1);
    
     <Y> JpaConflictUpdateAction<T> set(final SingularAttribute<? super T, Y> p0, final Expression<? extends Y> p1);
    
     <Y, X extends Y> JpaConflictUpdateAction<T> set(final Path<Y> p0, final X p1);
    
     <Y> JpaConflictUpdateAction<T> set(final Path<Y> p0, final Expression<? extends Y> p1);
    
    JpaConflictUpdateAction<T> set(final String p0, final Object p1);
    
    JpaConflictUpdateAction<T> where(final Expression<Boolean> p0);
    
    JpaConflictUpdateAction<T> where(final Predicate... p0);
    
    JpaPredicate getRestriction();
}
