// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class OrderedMapType extends MapType
{
    public OrderedMapType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ORDERED_MAP;
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize > 0) ? CollectionHelper.linkedMap() : CollectionHelper.linkedMapOfSize(anticipatedSize);
    }
}
