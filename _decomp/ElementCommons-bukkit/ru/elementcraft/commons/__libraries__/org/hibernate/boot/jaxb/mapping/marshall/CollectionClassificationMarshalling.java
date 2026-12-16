// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

public class CollectionClassificationMarshalling
{
    public static CollectionClassification fromXml(final String name) {
        return (name == null) ? null : CollectionClassification.interpretSetting(name.replace('-', '_'));
    }
    
    public static String toXml(final CollectionClassification classification) {
        return (classification == null) ? null : classification.name().replace('_', '-');
    }
}
