// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;

public class TemporalTypeMarshalling
{
    public static TemporalType fromXml(final String name) {
        return (name == null) ? null : TemporalType.valueOf(name);
    }
    
    public static String toXml(final TemporalType temporalType) {
        return (temporalType == null) ? null : temporalType.name();
    }
}
