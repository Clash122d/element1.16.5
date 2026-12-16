// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;

public interface Fetch<Z, X> extends FetchParent<Z, X>
{
    Attribute<? super Z, ?> getAttribute();
    
    FetchParent<?, Z> getParent();
    
    JoinType getJoinType();
}
