// 
// Decompiled by Procyon v0.6.0
// 

package net.jodah.expiringmap.internal;

import java.util.NoSuchElementException;

public final class Assert
{
    private Assert() {
    }
    
    public static <T> T notNull(final T reference, final String parameterName) {
        if (reference == null) {
            throw new NullPointerException(parameterName + " cannot be null");
        }
        return reference;
    }
    
    public static void operation(final boolean condition, final String message) {
        if (!condition) {
            throw new UnsupportedOperationException(message);
        }
    }
    
    public static void state(final boolean expression, final String errorMessageFormat, final Object... args) {
        if (!expression) {
            throw new IllegalStateException(String.format(errorMessageFormat, args));
        }
    }
    
    public static void element(final Object element, final Object key) {
        if (element == null) {
            throw new NoSuchElementException(key.toString());
        }
    }
}
