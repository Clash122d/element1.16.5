// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;

public interface AbstractQuery<T> extends CommonAbstractCriteria
{
     <X> Root<X> from(final Class<X> p0);
    
     <X> Root<X> from(final EntityType<X> p0);
    
    AbstractQuery<T> where(final Expression<Boolean> p0);
    
    AbstractQuery<T> where(final Predicate... p0);
    
    AbstractQuery<T> groupBy(final Expression<?>... p0);
    
    AbstractQuery<T> groupBy(final List<Expression<?>> p0);
    
    AbstractQuery<T> having(final Expression<Boolean> p0);
    
    AbstractQuery<T> having(final Predicate... p0);
    
    AbstractQuery<T> distinct(final boolean p0);
    
    Set<Root<?>> getRoots();
    
    Selection<T> getSelection();
    
    List<Expression<?>> getGroupList();
    
    Predicate getGroupRestriction();
    
    boolean isDistinct();
    
    Class<T> getResultType();
}
