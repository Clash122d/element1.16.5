// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public interface PluralAttributeMetadata<O, C, E> extends AttributeMetadata<O, C>
{
    CollectionClassification getCollectionClassification();
    
    ValueContext getElementValueContext();
    
    ValueContext getMapKeyValueContext();
}
