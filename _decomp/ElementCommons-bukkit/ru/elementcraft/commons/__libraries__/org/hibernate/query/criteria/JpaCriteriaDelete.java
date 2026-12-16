// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;

public interface JpaCriteriaDelete<T> extends JpaManipulationCriteria<T>, CriteriaDelete<T>
{
    JpaRoot<T> from(final Class<T> p0);
    
    JpaRoot<T> from(final EntityType<T> p0);
    
    JpaRoot<T> getRoot();
    
    JpaCriteriaDelete<T> where(final Expression<Boolean> p0);
    
    JpaCriteriaDelete<T> where(final Predicate... p0);
}
