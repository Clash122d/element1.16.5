// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;

public class AccessTypeMarshalling
{
    public static AccessType fromXml(final String name) {
        return (name == null) ? null : AccessType.valueOf(name);
    }
    
    public static String toXml(final AccessType accessType) {
        return (accessType == null) ? null : accessType.name();
    }
}
