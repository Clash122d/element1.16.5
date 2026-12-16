// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.AbstractQuery;

public interface JpaSelectCriteria<T> extends AbstractQuery<T>, JpaCriteriaBase
{
    JpaQueryStructure<T> getQuerySpec();
    
    JpaQueryPart<T> getQueryPart();
    
     <X> JpaDerivedRoot<X> from(final Subquery<X> p0);
    
     <X> JpaRoot<X> from(final JpaCteCriteria<X> p0);
    
    JpaSelectCriteria<T> distinct(final boolean p0);
    
    JpaSelection<T> getSelection();
    
     <X> JpaRoot<X> from(final Class<X> p0);
    
     <X> JpaRoot<X> from(final EntityType<X> p0);
    
    JpaPredicate getRestriction();
    
    JpaSelectCriteria<T> where(final Expression<Boolean> p0);
    
    JpaSelectCriteria<T> where(final Predicate... p0);
    
    JpaSelectCriteria<T> groupBy(final Expression<?>... p0);
    
    JpaSelectCriteria<T> groupBy(final List<Expression<?>> p0);
    
    JpaPredicate getGroupRestriction();
    
    JpaSelectCriteria<T> having(final Expression<Boolean> p0);
    
    JpaSelectCriteria<T> having(final Predicate... p0);
}
