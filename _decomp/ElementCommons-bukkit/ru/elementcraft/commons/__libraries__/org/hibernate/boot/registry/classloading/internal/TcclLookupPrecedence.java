// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.internal;

import java.util.Map;

public enum TcclLookupPrecedence
{
    NEVER, 
    BEFORE, 
    AFTER;
    
    public static TcclLookupPrecedence from(final Map<?, ?> settings) {
        return from(settings, null);
    }
    
    public static TcclLookupPrecedence from(final Map<?, ?> settings, final TcclLookupPrecedence defaultValue) {
        final String explicitSetting = (String)settings.get("hibernate.classLoader.tccl_lookup_precedence");
        if (explicitSetting == null) {
            return defaultValue;
        }
        if (TcclLookupPrecedence.NEVER.name().equalsIgnoreCase(explicitSetting)) {
            return TcclLookupPrecedence.NEVER;
        }
        if (TcclLookupPrecedence.BEFORE.name().equalsIgnoreCase(explicitSetting)) {
            return TcclLookupPrecedence.BEFORE;
        }
        throw new IllegalArgumentException("Unknown TcclLookupPrecedence - " + explicitSetting);
    }
}
