// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;

public interface CriteriaDelete<T> extends CommonAbstractCriteria
{
    Root<T> from(final Class<T> p0);
    
    Root<T> from(final EntityType<T> p0);
    
    Root<T> getRoot();
    
    CriteriaDelete<T> where(final Expression<Boolean> p0);
    
    CriteriaDelete<T> where(final Predicate... p0);
}
