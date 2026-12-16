// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.stream;

import java.util.Collections;
import java.util.HashMap;
import java.util.function.BinaryOperator;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.function.Function;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.Map;

public final class StreamUtils
{
    private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER;
    
    private StreamUtils() {
    }
    
    static <T> Class<T> convertPrimitiveToWrapper(final Class<T> type) {
        return (Class)StreamUtils.PRIMITIVE_TO_WRAPPER.getOrDefault(type, type);
    }
    
    public static <T> long sum(final Iterable<T> iterable, final ToLongFunction<? super T> function) {
        return stream(iterable).mapToLong(function).sum();
    }
    
    public static <T> long sumLongs(final Iterable<T> iterable, final ToLongFunction<? super T> function) {
        return stream(iterable).mapToLong(function).sum();
    }
    
    public static <T> long count(final Iterable<T> iterable, final Predicate<T> filter) {
        return stream(iterable).filter(filter).count();
    }
    
    public static <T> Optional<T> findFirst(final Iterable<T> iterable, final Predicate<T> filter) {
        return stream(iterable).filter(filter).findFirst();
    }
    
    public static <R, T> Collection<R> map(final Iterable<T> iterable, final Function<T, R> mapper) {
        return stream(iterable).map((Function<? super T, ?>)mapper).collect((Collector<? super Object, ?, Collection<R>>)Collectors.toList());
    }
    
    private static <T> Stream<T> stream(final Iterable<T> iterable) {
        return StreamSupport.stream(iterable.spliterator(), false);
    }
    
    public static <T> BinaryOperator<T> emptyBinaryOperator() {
        return (a, b) -> {
            throw new RuntimeException("Empty binary operator called by parallel stream");
        };
    }
    
    static {
        final Map<Class<?>, Class<?>> primitiveToWrapper = new HashMap<Class<?>, Class<?>>();
        primitiveToWrapper.put(Boolean.TYPE, Boolean.class);
        primitiveToWrapper.put(Byte.TYPE, Byte.class);
        primitiveToWrapper.put(Character.TYPE, Character.class);
        primitiveToWrapper.put(Short.TYPE, Short.class);
        primitiveToWrapper.put(Integer.TYPE, Integer.class);
        primitiveToWrapper.put(Long.TYPE, Long.class);
        primitiveToWrapper.put(Float.TYPE, Float.class);
        primitiveToWrapper.put(Double.TYPE, Double.class);
        primitiveToWrapper.put(Void.TYPE, Void.class);
        PRIMITIVE_TO_WRAPPER = Collections.unmodifiableMap((Map<? extends Class<?>, ? extends Class<?>>)primitiveToWrapper);
    }
}
