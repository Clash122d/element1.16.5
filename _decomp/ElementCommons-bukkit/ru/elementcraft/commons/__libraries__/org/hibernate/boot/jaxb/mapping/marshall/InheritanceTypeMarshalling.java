// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.InheritanceType;

public class InheritanceTypeMarshalling
{
    public static InheritanceType fromXml(final String name) {
        return (name == null) ? null : InheritanceType.valueOf(name);
    }
    
    public static String toXml(final InheritanceType inheritanceType) {
        return (inheritanceType == null) ? null : inheritanceType.name();
    }
}
