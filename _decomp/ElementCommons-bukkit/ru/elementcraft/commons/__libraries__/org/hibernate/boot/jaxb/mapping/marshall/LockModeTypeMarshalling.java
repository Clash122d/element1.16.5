// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;

public class LockModeTypeMarshalling
{
    public static LockModeType fromXml(final String name) {
        return (name == null) ? null : LockModeType.valueOf(name);
    }
    
    public static String toXml(final LockModeType lockModeType) {
        return (lockModeType == null) ? null : lockModeType.name();
    }
}
