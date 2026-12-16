// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class OrderedSetType extends SetType
{
    public OrderedSetType(final String role, final String propertyRef) {
        super(role, propertyRef);
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return CollectionClassification.ORDERED_SET;
    }
    
    @Override
    public Object instantiate(final int anticipatedSize) {
        return (anticipatedSize > 0) ? CollectionHelper.linkedSetOfSize(anticipatedSize) : CollectionHelper.linkedSet();
    }
}
