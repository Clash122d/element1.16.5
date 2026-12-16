// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;

public class GenerationTypeMarshalling
{
    public static GenerationType fromXml(final String name) {
        return (name == null) ? null : GenerationType.valueOf(name);
    }
    
    public static String toXml(final GenerationType generationType) {
        return (generationType == null) ? null : generationType.name();
    }
}
