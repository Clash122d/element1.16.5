// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.shared;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.Map;

public final class MapUtil
{
    private MapUtil() {
    }
    
    public static <E> Option<E> findInstanceOf(final Class<?> type, final Map<Class<?>, E> map) {
        final E element = map.get(type);
        if (element != null) {
            return Option.of(element);
        }
        for (final Map.Entry<Class<?>, E> entry : map.entrySet()) {
            if (type.isAssignableFrom(entry.getKey())) {
                return Option.of(entry.getValue());
            }
        }
        return Option.none();
    }
    
    public static <E> Option<E> findSuperTypeOf(final Class<?> type, final Map<Class<?>, E> map) {
        final E element = map.get(type);
        if (element != null) {
            return Option.of(element);
        }
        for (final Map.Entry<Class<?>, E> entry : map.entrySet()) {
            if (entry.getKey().isAssignableFrom(type)) {
                return Option.of(entry.getValue());
            }
        }
        return Option.none();
    }
}
