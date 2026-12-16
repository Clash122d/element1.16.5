// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import java.io.IOException;
import java.io.Closeable;
import java.util.Map;
import java.util.Collection;

public class MiscUtils
{
    private MiscUtils() {
    }
    
    public static boolean isNonEmpty(final String string) {
        return !isEmpty(string);
    }
    
    public static boolean isEmpty(final String string) {
        return string == null || string.isEmpty();
    }
    
    public static boolean isNonEmpty(final Object[] array) {
        return array != null && array.length != 0;
    }
    
    public static boolean isNonEmpty(final byte[] array) {
        return array != null && array.length != 0;
    }
    
    public static boolean isNonEmpty(final Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }
    
    public static boolean isNonEmpty(final Map<?, ?> map) {
        return map != null && !map.isEmpty();
    }
    
    public static <T> T withDefault(final T value, final T def) {
        return (value == null) ? def : value;
    }
    
    public static void closeSilently(final Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public static Throwable getCause(final Throwable t) {
        final Throwable cause = t.getCause();
        return (cause != null) ? getCause(cause) : t;
    }
}
