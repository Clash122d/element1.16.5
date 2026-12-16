// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import java.util.Arrays;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Collections;
import java.util.Objects;
import java.util.Map;
import java.util.function.Function;

public final class Indexing
{
    private Indexing() {
    }
    
    public static <I, R> Map<I, R> build(final Iterable<? extends R> values, final Function<? super R, ? extends I> indexFunction) {
        Objects.requireNonNull(indexFunction, "indexFunction");
        return (Map<I, R>)buildMultiple((Iterable<?>)values, r -> Collections.singleton(indexFunction.apply(r)));
    }
    
    public static <I, R> Map<I, R> buildMultiple(final Iterable<? extends R> values, final Function<? super R, ? extends Iterable<? extends I>> indexFunction) {
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(indexFunction, "indexFunction");
        final Map<I, R> map = new HashMap<I, R>();
        for (final R value : values) {
            final Iterable<? extends I> indexes = (Iterable<? extends I>)indexFunction.apply(value);
            for (final I index : indexes) {
                final R prev = map.put(index, value);
                if (prev != null) {
                    throw new IllegalStateException("An index for " + value + " (" + index + ") was already associated with " + prev);
                }
            }
        }
        return (Map<I, R>)ImmutableMap.copyOf((Map)map);
    }
    
    public static <I, R> Map<I, R> build(final R[] values, final Function<? super R, ? extends I> indexFunction) {
        Objects.requireNonNull(values, "values");
        return build((Iterable<? extends R>)Arrays.asList(values), indexFunction);
    }
    
    public static <I, R> Map<I, R> buildMultiple(final R[] values, final Function<? super R, ? extends Iterable<? extends I>> indexFunction) {
        Objects.requireNonNull(values, "values");
        return buildMultiple((Iterable<? extends R>)Arrays.asList(values), indexFunction);
    }
    
    public static <R extends Enum<?>> Map<String, R> buildFromEnumName(final Class<? extends R> enumClass) {
        Objects.requireNonNull(enumClass, "enumClass");
        final R[] enumConstants = (R[])enumClass.getEnumConstants();
        if (enumConstants == null) {
            throw new IllegalArgumentException("Type is not an enum: " + enumClass);
        }
        return build(enumConstants, (Function<? super R, ? extends String>)Enum::name);
    }
}
