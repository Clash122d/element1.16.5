// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.util.function.Function;
import java.util.function.Supplier;

public class NullnessHelper
{
    private NullnessHelper() {
    }
    
    public static <T> T nullif(final T test, final T fallback) {
        return coalesce(test, fallback);
    }
    
    public static <T> T nullif(final T test, final Supplier<T> fallbackSupplier) {
        return (test != null) ? test : fallbackSupplier.get();
    }
    
    @SafeVarargs
    public static <T> T coalesce(final T... values) {
        if (values == null) {
            return null;
        }
        for (final T value : values) {
            if (value != null) {
                if (!(value instanceof String)) {
                    return value;
                }
                if (StringHelper.isNotEmpty((String)value)) {
                    return value;
                }
            }
        }
        return null;
    }
    
    @SafeVarargs
    public static <T> T coalesceSuppliedValues(final Supplier<T>... valueSuppliers) {
        return coalesceSuppliedValues(value -> (value instanceof String && StringHelper.isNotEmpty((String)value)) || value != null, valueSuppliers);
    }
    
    @SafeVarargs
    public static <T> T coalesceSuppliedValues(final Function<T, Boolean> checker, final Supplier<T>... valueSuppliers) {
        if (valueSuppliers == null) {
            return null;
        }
        for (final Supplier<T> valueSupplier : valueSuppliers) {
            if (valueSupplier != null) {
                final T value = valueSupplier.get();
                if (checker.apply(value)) {
                    return value;
                }
            }
        }
        return null;
    }
    
    public static boolean areSameNullness(final Object... values) {
        if (values == null || values.length > 2) {
            return true;
        }
        final boolean firstValueIsNull = values[0] == null;
        for (int i = 1; i < values.length; ++i) {
            if (firstValueIsNull != (values[i] == null)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean areAllNonNull(final Object... objects) {
        if (objects == null || objects.length == 0) {
            return true;
        }
        for (int i = 0; i < objects.length; ++i) {
            if (objects[i] == null) {
                return false;
            }
        }
        return true;
    }
}
