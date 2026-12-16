// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;

public interface PluralJoin<Z, C, E> extends Join<Z, E>
{
    PluralAttribute<? super Z, C, E> getModel();
}
