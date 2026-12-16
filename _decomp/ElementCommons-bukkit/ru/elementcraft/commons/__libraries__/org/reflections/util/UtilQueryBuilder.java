// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections.util;

import java.util.stream.Stream;
import java.util.Set;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.LinkedHashSet;
import java.util.function.Predicate;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.reflections.ReflectionUtils;
import ru.elementcraft.commons.__libraries__.org.reflections.Store;

public interface UtilQueryBuilder<F, E>
{
    QueryFunction<Store, E> get(final F p0);
    
    default QueryFunction<Store, E> of(final F element) {
        return this.of(ReflectionUtils.extendType().get((AnnotatedElement)element));
    }
    
    default QueryFunction<Store, E> of(final F element, final Predicate<? super E> predicate) {
        return this.of(element).filter(predicate);
    }
    
    default <T> QueryFunction<Store, E> of(final QueryFunction<Store, T> function) {
        return store -> function.apply(store).stream().flatMap(t -> this.get(t).apply(store).stream()).collect((Collector<? super Object, ?, LinkedHashSet<Object>>)Collectors.toCollection((Supplier<R>)LinkedHashSet::new));
    }
}
