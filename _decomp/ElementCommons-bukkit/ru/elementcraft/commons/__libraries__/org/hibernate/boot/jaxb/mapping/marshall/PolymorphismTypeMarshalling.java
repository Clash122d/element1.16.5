// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.PolymorphismType;

public class PolymorphismTypeMarshalling
{
    public static PolymorphismType fromXml(final String value) {
        return (value == null) ? null : PolymorphismType.fromExternalValue(value);
    }
    
    public static String toXml(final PolymorphismType value) {
        return (value == null) ? null : value.getExternalForm();
    }
}
