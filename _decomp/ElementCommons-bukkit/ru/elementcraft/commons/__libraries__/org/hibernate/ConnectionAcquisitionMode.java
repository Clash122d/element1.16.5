// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public enum ConnectionAcquisitionMode
{
    IMMEDIATELY, 
    AS_NEEDED;
    
    public static ConnectionAcquisitionMode interpret(final String value) {
        if ("immediate".equalsIgnoreCase(value) || "immediately".equalsIgnoreCase(value)) {
            return ConnectionAcquisitionMode.IMMEDIATELY;
        }
        return ConnectionAcquisitionMode.AS_NEEDED;
    }
    
    public static ConnectionAcquisitionMode interpret(final Object setting) {
        if (setting == null) {
            return null;
        }
        if (setting instanceof ConnectionAcquisitionMode) {
            return (ConnectionAcquisitionMode)setting;
        }
        final String value = setting.toString();
        if (StringHelper.isEmpty(value)) {
            return null;
        }
        return interpret(value);
    }
}
