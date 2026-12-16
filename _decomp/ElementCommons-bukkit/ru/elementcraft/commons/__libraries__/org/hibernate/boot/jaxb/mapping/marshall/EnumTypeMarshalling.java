// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;

public class EnumTypeMarshalling
{
    public static EnumType fromXml(final String name) {
        return (name == null) ? null : EnumType.valueOf(name);
    }
    
    public static String toXml(final EnumType enumType) {
        return (enumType == null) ? null : enumType.name();
    }
}
