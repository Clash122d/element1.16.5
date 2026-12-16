// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.util;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.ExecutionException;
import java.util.Objects;
import java.util.Optional;
import java.util.Map;
import com.google.common.cache.LoadingCache;

public final class EnumLookup
{
    private static final LoadingCache<Class<? extends Enum<?>>, Map<String, Enum<?>>> ENUM_FIELD_CACHE;
    
    private EnumLookup() {
    }
    
    private static String processKey(final String key) {
        return "\ud83c\udf38" + key.toLowerCase().replace("_", "");
    }
    
    public static <T extends Enum<T>> Optional<T> lookupEnum(final Class<T> clazz, final String key) {
        try {
            final Map<String, Enum<?>> vals = (Map<String, Enum<?>>)EnumLookup.ENUM_FIELD_CACHE.get((Object)Objects.requireNonNull(clazz, "clazz"));
            final Enum<?> possibleRet = vals.get(Objects.requireNonNull(key, "key"));
            if (possibleRet != null) {
                return Optional.of(possibleRet);
            }
            return Optional.ofNullable(vals.get(processKey(key)));
        }
        catch (final ExecutionException e) {
            return Optional.empty();
        }
    }
    
    static {
        ENUM_FIELD_CACHE = CacheBuilder.newBuilder().weakKeys().maximumSize(512L).build((CacheLoader)new CacheLoader<Class<? extends Enum<?>>, Map<String, Enum<?>>>() {
            public Map<String, Enum<?>> load(final Class<? extends Enum<?>> key) {
                final Map<String, Enum<?>> ret = new HashMap<String, Enum<?>>();
                for (final Enum<?> field : (Enum[])key.getEnumConstants()) {
                    ret.put(field.name(), field);
                    ret.putIfAbsent(processKey(field.name()), field);
                }
                return (Map<String, Enum<?>>)ImmutableMap.copyOf((Map)ret);
            }
        });
    }
}
