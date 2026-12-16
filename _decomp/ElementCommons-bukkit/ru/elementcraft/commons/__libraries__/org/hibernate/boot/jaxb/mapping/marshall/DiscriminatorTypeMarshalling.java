// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.DiscriminatorType;

public class DiscriminatorTypeMarshalling
{
    public static DiscriminatorType fromXml(final String name) {
        return (name == null) ? null : DiscriminatorType.valueOf(name);
    }
    
    public static String toXml(final DiscriminatorType discriminatorType) {
        return (discriminatorType == null) ? null : discriminatorType.name();
    }
}
