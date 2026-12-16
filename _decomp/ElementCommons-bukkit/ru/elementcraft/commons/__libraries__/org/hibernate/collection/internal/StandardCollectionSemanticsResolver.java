// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemanticsResolver;

public class StandardCollectionSemanticsResolver implements CollectionSemanticsResolver
{
    public static final StandardCollectionSemanticsResolver INSTANCE;
    
    @Override
    public CollectionSemantics resolveRepresentation(final Collection bootDescriptor) {
        return bootDescriptor.getCollectionSemantics();
    }
    
    static {
        INSTANCE = new StandardCollectionSemanticsResolver();
    }
}
