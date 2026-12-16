// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import java.util.function.Function;

public class LegacySpecHelper
{
    private LegacySpecHelper() {
    }
    
    public static Object getValue(final String specName, final String javaeeName, final Function<String, ?> valueAccess) {
        return getValue(specName, javaeeName, valueAccess, null);
    }
    
    public static Object getValue(final String specName, final String javaeeName, final Function<String, ?> valueAccess, final Function<Object, Boolean> valueChecker) {
        final Object specValue = valueAccess.apply(specName);
        if (specValue != null && (valueChecker == null || valueChecker.apply(specValue))) {
            return specValue;
        }
        final Object javaeeValue = valueAccess.apply(javaeeName);
        if (javaeeValue != null && (valueChecker == null || valueChecker.apply(javaeeValue))) {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedSetting(javaeeName, specName);
            return javaeeValue;
        }
        return null;
    }
    
    public static Integer getInteger(final String specName, final String javaeeName, final Function<String, ?> valueAccess) {
        final Object rawValue = getValue(specName, javaeeName, valueAccess);
        if (rawValue == null) {
            return null;
        }
        if (rawValue instanceof Integer) {
            return (Integer)rawValue;
        }
        return Integer.valueOf(rawValue.toString());
    }
    
    public static Integer getInteger(final String specName, final String javaeeName, final Function<String, ?> valueAccess, final Function<Object, Boolean> valueChecker) {
        final Object rawValue = getValue(specName, javaeeName, valueAccess, valueChecker);
        if (rawValue == null) {
            return null;
        }
        if (rawValue instanceof Integer) {
            return (Integer)rawValue;
        }
        return Integer.valueOf(rawValue.toString());
    }
}
