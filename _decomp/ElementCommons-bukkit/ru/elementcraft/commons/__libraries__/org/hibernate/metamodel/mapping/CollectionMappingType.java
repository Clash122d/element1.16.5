// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;

public interface CollectionMappingType<C> extends MappingType
{
    CollectionSemantics<C, ?> getCollectionSemantics();
}
