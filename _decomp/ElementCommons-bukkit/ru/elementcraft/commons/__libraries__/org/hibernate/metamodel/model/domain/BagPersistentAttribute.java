// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;

public interface BagPersistentAttribute<D, E> extends CollectionAttribute<D, E>, PluralPersistentAttribute<D, Collection<E>, E>
{
    SimpleDomainType<E> getValueGraphType();
    
    SimpleDomainType<E> getElementType();
    
    ManagedDomainType<D> getDeclaringType();
}
