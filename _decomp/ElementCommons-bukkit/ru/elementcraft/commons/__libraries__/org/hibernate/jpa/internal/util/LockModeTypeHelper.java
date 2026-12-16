// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.LockModeConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.LockModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;

public final class LockModeTypeHelper
{
    private LockModeTypeHelper() {
    }
    
    public static LockModeType getLockModeType(final LockMode lockMode) {
        return LockModeConverter.convertToLockModeType(lockMode);
    }
    
    public static LockMode getLockMode(final LockModeType lockModeType) {
        return LockModeConverter.convertToLockMode(lockModeType);
    }
    
    public static LockMode interpretLockMode(final Object value) {
        if (value == null) {
            return LockMode.NONE;
        }
        if (value instanceof LockMode) {
            return (LockMode)value;
        }
        if (value instanceof LockModeType) {
            return getLockMode((LockModeType)value);
        }
        if (value instanceof String) {
            return LockMode.fromExternalForm((String)value);
        }
        throw new IllegalArgumentException("Unknown lock mode source: '" + value + "'; can't convert from value of type " + value.getClass());
    }
}
