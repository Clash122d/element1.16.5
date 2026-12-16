// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NotIndexedCollectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;

public interface PluralPersistentAttribute<D, C, E> extends PersistentAttribute<D, C>, SqmPathSource<E>, SqmJoinable<D, E>, PluralAttribute<D, C, E>
{
    ManagedDomainType<D> getDeclaringType();
    
    CollectionClassification getCollectionClassification();
    
    SqmPathSource<E> getElementPathSource();
    
    default SqmPathSource<?> getIndexPathSource() {
        throw new NotIndexedCollectionException("Plural attribute [" + this.getPathName() + "] is not indexed (list / map)");
    }
    
    SimpleDomainType<E> getElementType();
    
    SimpleDomainType<E> getValueGraphType();
    
    default SimpleDomainType<?> getKeyGraphType() {
        throw new NotIndexedCollectionException("Plural attribute [" + this.getPathName() + "] is not indexed (list / map)");
    }
}
