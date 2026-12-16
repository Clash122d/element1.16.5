// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;

public class ParameterModeMarshalling
{
    public static ParameterMode fromXml(final String name) {
        return (name == null) ? null : ParameterMode.valueOf(name);
    }
    
    public static String toXml(final ParameterMode parameterMode) {
        return (parameterMode == null) ? null : parameterMode.name();
    }
}
