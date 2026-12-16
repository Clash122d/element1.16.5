// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility;

import com.google.common.collect.ImmutableMap;
import java.util.function.Function;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.stream.Collectors;
import com.google.common.collect.ImmutableList;
import java.util.stream.Collector;

public final class GuavaCollectors
{
    public static <E> Collector<E, ?, ImmutableList<E>> toImmutableList() {
        return Collectors.collectingAndThen((Collector<E, ?, Collection<E>>)Collectors.toList(), ImmutableList::copyOf);
    }
    
    public static <E> Collector<E, ?, ImmutableSet<E>> toImmutableSet() {
        return Collectors.collectingAndThen((Collector<E, ?, Collection<E>>)Collectors.toSet(), ImmutableSet::copyOf);
    }
    
    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> toImmutableMap(final Function<? super T, ? extends K> keyFunction, final Function<? super T, ? extends V> valueFunction) {
        return Collectors.collectingAndThen(Collectors.toMap((Function<? super T, ?>)keyFunction, (Function<? super T, ?>)valueFunction), ImmutableMap::copyOf);
    }
}
