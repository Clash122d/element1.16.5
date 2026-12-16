// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Locale;

public enum WrapperArrayHandling
{
    DISALLOW, 
    ALLOW, 
    LEGACY, 
    PICK;
    
    public static WrapperArrayHandling interpretExternalSetting(final Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Null value passed to convert");
        }
        return (WrapperArrayHandling)((value instanceof WrapperArrayHandling) ? value : valueOf(value.toString().toUpperCase(Locale.ROOT)));
    }
    
    public static WrapperArrayHandling interpretExternalSettingLeniently(final Object value) {
        if (value == null) {
            return null;
        }
        return (WrapperArrayHandling)((value instanceof WrapperArrayHandling) ? value : valueOf(value.toString().toUpperCase(Locale.ROOT)));
    }
}
