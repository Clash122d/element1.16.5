// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text.util;

import java.util.StringJoiner;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public final class ShadyPines
{
    private ShadyPines() {
    }
    
    @SafeVarargs
    public static <E extends Enum<E>> Set<E> enumSet(final Class<E> type, final E... constants) {
        final Set<E> set = EnumSet.noneOf(type);
        Collections.addAll(set, constants);
        return Collections.unmodifiableSet((Set<? extends E>)set);
    }
    
    public static String toString(final Object object, final Consumer<Map<String, Object>> consumer) {
        final Map<String, Object> builder = new LinkedHashMap<String, Object>();
        consumer.accept(builder);
        return toString(object, builder);
    }
    
    public static String toString(final Object object, final Map<String, Object> builder) {
        final StringJoiner joiner = new StringJoiner(", ", object.getClass().getSimpleName() + "{", "}");
        builder.forEach((key, value) -> joiner.add(key + "=" + value));
        return joiner.toString();
    }
}
