// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

public interface CommonAbstractCriteria
{
     <U> Subquery<U> subquery(final Class<U> p0);
    
    Predicate getRestriction();
}
