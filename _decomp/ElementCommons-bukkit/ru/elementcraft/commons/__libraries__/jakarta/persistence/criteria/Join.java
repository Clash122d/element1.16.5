// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;

public interface Join<Z, X> extends From<Z, X>
{
    Join<Z, X> on(final Expression<Boolean> p0);
    
    Join<Z, X> on(final Predicate... p0);
    
    Predicate getOn();
    
    Attribute<? super Z, ?> getAttribute();
    
    From<?, Z> getParent();
    
    JoinType getJoinType();
}
