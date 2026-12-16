// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import java.util.Collection;

public interface CollectionJoin<Z, E> extends PluralJoin<Z, Collection<E>, E>
{
    CollectionJoin<Z, E> on(final Expression<Boolean> p0);
    
    CollectionJoin<Z, E> on(final Predicate... p0);
    
    CollectionAttribute<? super Z, E> getModel();
}
