// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import com.google.common.collect.HashBasedTable;
import java.lang.reflect.Field;
import java.util.List;
import java.util.ArrayList;
import com.google.common.collect.Table;

public final class RegistryUtil
{
    private static final Table<Class<?>, String, Object> registryCache;
    
    private RegistryUtil() {
    }
    
    public static <T> Object[] values(final Class<T> registry) {
        if (registry.getEnumConstants() != null) {
            return registry.getEnumConstants();
        }
        final T[] values = (T[])RegistryUtil.registryCache.get((Object)registry, (Object)"$values");
        if (values != null) {
            return values;
        }
        final List<T> set = new ArrayList<T>();
        for (final Field field : registry.getDeclaredFields()) {
            try {
                final Object value = field.get(null);
                if (value != null && registry.isAssignableFrom(value.getClass())) {
                    set.add((T)value);
                }
            }
            catch (final NullPointerException | IllegalAccessException ex) {}
        }
        final T[] array = (T[])new Object[set.size()];
        for (int i = 0; i < set.size(); ++i) {
            array[i] = set.get(i);
        }
        RegistryUtil.registryCache.put((Object)registry, (Object)"$values", (Object)array);
        return array;
    }
    
    public static <T> T valueOf(final Class<T> registry, final String... names) {
        for (final String name : names) {
            T value = (T)RegistryUtil.registryCache.get((Object)registry, (Object)name);
            if (value != null) {
                return value;
            }
            try {
                value = (T)registry.getDeclaredField(name).get(null);
                if (value != null) {
                    RegistryUtil.registryCache.put((Object)registry, (Object)name, (Object)value);
                    return value;
                }
            }
            catch (final NoSuchFieldException | IllegalAccessException ex) {}
        }
        return null;
    }
    
    static {
        registryCache = (Table)HashBasedTable.create();
    }
}
