// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import java.util.Set;

public interface SetJoin<Z, E> extends PluralJoin<Z, Set<E>, E>
{
    SetJoin<Z, E> on(final Expression<Boolean> p0);
    
    SetJoin<Z, E> on(final Predicate... p0);
    
    SetAttribute<? super Z, E> getModel();
}
