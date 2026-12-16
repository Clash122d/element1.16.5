// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.ConstraintMode;

public class ConstraintModeMarshalling
{
    public static ConstraintMode fromXml(final String name) {
        return (name == null) ? null : ConstraintMode.valueOf(name);
    }
    
    public static String toXml(final ConstraintMode constraintMode) {
        return (constraintMode == null) ? null : constraintMode.name();
    }
}
