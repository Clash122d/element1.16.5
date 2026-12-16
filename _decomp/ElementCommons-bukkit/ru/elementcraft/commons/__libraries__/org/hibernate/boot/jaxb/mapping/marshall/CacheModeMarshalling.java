// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.marshall;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;

public class CacheModeMarshalling
{
    public static CacheMode fromXml(final String name) {
        for (final CacheMode mode : CacheMode.values()) {
            if (mode.name().equalsIgnoreCase(name)) {
                return mode;
            }
        }
        return CacheMode.NORMAL;
    }
    
    public static String toXml(final CacheMode cacheMode) {
        return (cacheMode == null) ? null : cacheMode.name().toLowerCase(Locale.ENGLISH);
    }
}
