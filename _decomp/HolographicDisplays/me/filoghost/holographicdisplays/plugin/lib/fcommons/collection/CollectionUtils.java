// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import org.jetbrains.annotations.Contract;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;

public final class CollectionUtils
{
    @Contract("null -> null; !null -> !null")
    public static <E> List<E> newArrayList(@Nullable final Collection<E> collection) {
        if (collection == null) {
            return null;
        }
        return new ArrayList<E>((Collection<? extends E>)collection);
    }
    
    @Contract("null -> null; !null -> !null")
    public static <E> Set<E> newHashSet(@Nullable final Collection<E> collection) {
        if (collection == null) {
            return null;
        }
        return new HashSet<E>((Collection<? extends E>)collection);
    }
    
    @Contract("null -> null; !null -> !null")
    public static <K, V> Map<K, V> newHashMap(@Nullable final Map<K, V> map) {
        if (map == null) {
            return null;
        }
        return new HashMap<K, V>((Map<? extends K, ? extends V>)map);
    }
    
    @Contract("null -> null; !null -> !null")
    public static <E> ImmutableList<E> newImmutableList(@Nullable final Collection<E> collection) {
        if (collection == null) {
            return null;
        }
        return (ImmutableList<E>)ImmutableList.copyOf((Collection)collection);
    }
    
    @Contract("null -> null; !null -> !null")
    public static <E> ImmutableSet<E> newImmutableSet(@Nullable final Collection<E> collection) {
        if (collection == null) {
            return null;
        }
        return (ImmutableSet<E>)ImmutableSet.copyOf((Collection)collection);
    }
    
    @Contract("null, _ -> null; !null, _ -> !null")
    public static <A, B> List<B> toArrayList(@Nullable final Collection<A> collection, @NotNull final Function<A, B> transformFunction) {
        if (collection == null) {
            return null;
        }
        final List<B> output = new ArrayList<B>(collection.size());
        for (final A element : collection) {
            output.add(transformFunction.apply(element));
        }
        return output;
    }
    
    @Contract("null, _ -> null; !null, _ -> !null")
    public static <A, B> Set<B> toHashSet(@Nullable final Collection<A> collection, @NotNull final Function<A, B> transformFunction) {
        if (collection == null) {
            return null;
        }
        final int initialSize = Math.max((int)(collection.size() / 0.75f) + 1, 16);
        final Set<B> output = new HashSet<B>(initialSize);
        for (final A element : collection) {
            output.add(transformFunction.apply(element));
        }
        return output;
    }
    
    @Contract("null, _ -> null; !null, _ -> !null")
    public static <A, B> ImmutableList<B> toImmutableList(@Nullable final Collection<A> collection, @NotNull final Function<A, B> transformFunction) {
        if (collection == null) {
            return null;
        }
        final ImmutableList.Builder<B> builder = (ImmutableList.Builder<B>)ImmutableList.builder();
        for (final A element : collection) {
            builder.add((Object)transformFunction.apply(element));
        }
        return (ImmutableList<B>)builder.build();
    }
    
    @Contract("null, _ -> null; !null, _ -> !null")
    public static <A, B> ImmutableSet<B> toImmutableSet(@Nullable final Collection<A> collection, @NotNull final Function<A, B> transformFunction) {
        if (collection == null) {
            return null;
        }
        final ImmutableSet.Builder<B> builder = (ImmutableSet.Builder<B>)ImmutableSet.builder();
        for (final A element : collection) {
            builder.add((Object)transformFunction.apply(element));
        }
        return (ImmutableSet<B>)builder.build();
    }
}
