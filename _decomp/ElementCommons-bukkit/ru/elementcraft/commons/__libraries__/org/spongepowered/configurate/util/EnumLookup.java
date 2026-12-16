// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.WeakHashMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import java.util.Locale;
import java.util.Map;

public final class EnumLookup
{
    private static final Map<Class<? extends Enum<?>>, Map<String, Enum<?>>> ENUM_FIELD_CACHE;
    
    private EnumLookup() {
    }
    
    private static String processKey(final String key) {
        return "\ud83c\udf38" + key.toLowerCase(Locale.ROOT).replace("_", "");
    }
    
    public static <T extends Enum<T>> T lookupEnum(final Class<T> clazz, final String key) {
        final Map<String, Enum<?>> vals = EnumLookup.ENUM_FIELD_CACHE.computeIfAbsent((Class<? extends Enum<?>>)Objects.requireNonNull(clazz), c2 -> {
            final Map<String, Enum<?>> ret = new HashMap<String, Enum<?>>();
            final Enum[] array = c2.getEnumConstants();
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final Enum<?> field = array[i];
                ret.put(field.name(), field);
                ret.putIfAbsent(processKey(field.name()), field);
            }
            return Collections.unmodifiableMap((Map<?, ?>)ret);
        });
        final Enum<?> possibleRet = vals.get(Objects.requireNonNull(key, "key"));
        if (possibleRet != null) {
            return (T)possibleRet;
        }
        return (T)vals.get(processKey(key));
    }
    
    static {
        ENUM_FIELD_CACHE = new WeakHashMap<Class<? extends Enum<?>>, Map<String, Enum<?>>>();
    }
}
