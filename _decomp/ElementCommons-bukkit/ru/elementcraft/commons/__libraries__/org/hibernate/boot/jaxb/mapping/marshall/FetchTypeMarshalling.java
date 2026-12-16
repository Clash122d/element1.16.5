// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;

public class FetchTypeMarshalling
{
    public static FetchType fromXml(final String name) {
        return (name == null) ? null : FetchType.valueOf(name);
    }
    
    public static String toXml(final FetchType fetchType) {
        return (fetchType == null) ? null : fetchType.name();
    }
}
