// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.CacheMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

public abstract class ConfigurationHelper
{
    public static void overrideProperties(final Properties properties, final Map<?, ?> overrides) {
        for (final Map.Entry entry : overrides.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                properties.put(entry.getKey(), entry.getValue());
            }
        }
    }
    
    public static FlushMode getFlushMode(final Object value, final FlushMode defaultFlushMode) {
        FlushMode flushMode;
        if (value instanceof FlushMode) {
            flushMode = (FlushMode)value;
        }
        else if (value instanceof FlushModeType) {
            flushMode = getFlushMode((FlushModeType)value);
        }
        else if (value instanceof String) {
            flushMode = getFlushMode((String)value);
        }
        else {
            flushMode = defaultFlushMode;
        }
        if (flushMode == null) {
            throw new PersistenceException("Unable to parse org.hibernate.flushMode: " + value);
        }
        return flushMode;
    }
    
    public static FlushMode getFlushMode(final Object value) {
        return getFlushMode(value, null);
    }
    
    private static FlushMode getFlushMode(String flushMode) {
        if (flushMode == null) {
            return null;
        }
        flushMode = flushMode.toUpperCase(Locale.ROOT);
        return FlushMode.valueOf(flushMode);
    }
    
    private static FlushMode getFlushMode(final FlushModeType flushMode) {
        switch (flushMode) {
            case AUTO: {
                return FlushMode.AUTO;
            }
            case COMMIT: {
                return FlushMode.COMMIT;
            }
            default: {
                throw new AssertionFailure("Unknown FlushModeType: " + flushMode);
            }
        }
    }
    
    public static Integer getInteger(final Object value) {
        if (value instanceof Integer) {
            return (Integer)value;
        }
        return Integer.valueOf((String)value);
    }
    
    public static Boolean getBoolean(final Object value) {
        if (value instanceof Boolean) {
            return (Boolean)value;
        }
        return Boolean.valueOf((String)value);
    }
    
    public static CacheMode getCacheMode(final Object value) {
        if (value instanceof CacheMode) {
            return (CacheMode)value;
        }
        return CacheMode.valueOf((String)value);
    }
}
