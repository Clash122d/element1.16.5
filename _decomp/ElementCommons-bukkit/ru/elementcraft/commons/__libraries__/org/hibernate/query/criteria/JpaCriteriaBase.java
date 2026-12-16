// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CommonAbstractCriteria;

public interface JpaCriteriaBase extends CommonAbstractCriteria, JpaCriteriaNode
{
     <U> JpaSubQuery<U> subquery(final Class<U> p0);
    
    JpaPredicate getRestriction();
}
