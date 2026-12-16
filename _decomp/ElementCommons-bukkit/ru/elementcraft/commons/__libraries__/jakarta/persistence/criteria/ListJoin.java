// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import java.util.List;

public interface ListJoin<Z, E> extends PluralJoin<Z, List<E>, E>
{
    ListJoin<Z, E> on(final Expression<Boolean> p0);
    
    ListJoin<Z, E> on(final Predicate... p0);
    
    ListAttribute<? super Z, E> getModel();
    
    Expression<Integer> index();
}
