// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.utils;

import java.util.Iterator;
import java.util.Objects;
import java.util.Map;

public class MapUtil
{
    public static <T, E> T getKeyFromValue(final Map<T, E> map, final E value) {
        for (final Map.Entry<T, E> entry : map.entrySet()) {
            if (Objects.equals(value, entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }
}
