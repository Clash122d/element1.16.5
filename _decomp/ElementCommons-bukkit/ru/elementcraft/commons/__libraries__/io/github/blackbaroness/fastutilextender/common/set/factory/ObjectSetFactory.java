// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSets;
import java.util.function.Supplier;
import java.util.Set;
import java.util.stream.Collector;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;

public class ObjectSetFactory
{
    private final float loadFactor = 0.25f;
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> create() {
        return this.create(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> create(final int size) {
        return new ObjectOpenHashSet<T>(size, 0.25f);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> of(@NotNull final Collection<T> source) {
        return new ObjectOpenHashSet<T>((Collection<? extends T>)source, 0.25f);
    }
    
    @SafeVarargs
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public final <T> ObjectSet<T> of(@NotNull final T... source) {
        return new ObjectOpenHashSet<T>(source, 0.25f);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public <A, T> ObjectSet<T> convert(@NotNull final Collection<A> anotherCollection, @NotNull final Function<A, T> converter) {
        final ObjectSet<T> result = this.create(anotherCollection.size());
        for (final A object : anotherCollection) {
            result.add(converter.apply(object));
        }
        return result;
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> filter(@NotNull final Collection<T> anotherCollection, @NotNull final Predicate<T> filter) {
        final ObjectSet<T> result = this.create(anotherCollection.size());
        for (final T object : anotherCollection) {
            if (filter.test(object)) {
                result.add(object);
            }
        }
        return result;
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> Collector<T, ?, ObjectSet<T>> collector() {
        return (Collector<T, ?, ObjectSet<T>>)Collector.of((Supplier<?>)this::create, Set::add, (left, right) -> {
            if (left.size() < right.size()) {
                right.addAll(left);
                return right;
            }
            else {
                left.addAll(right);
                return left;
            }
        }, new Collector.Characteristics[] { Collector.Characteristics.UNORDERED });
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> Collector<T, ?, ObjectSet<T>> unmodifiableCollector() {
        return Collector.of((Supplier<?>)this::create, Set::add, (left, right) -> {
            if (left.size() < right.size()) {
                right.addAll(left);
                return right;
            }
            else {
                left.addAll(right);
                return left;
            }
        }, set -> this.unmodifiable((ObjectSet<Object>)set), new Collector.Characteristics[] { Collector.Characteristics.UNORDERED });
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> synchronize(@NotNull final ObjectSet<T> Set) {
        return ObjectSets.synchronize(Set);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectSet<T> unmodifiable(@NotNull final ObjectSet<T> Set) {
        return ObjectSets.unmodifiable((ObjectSet<? extends T>)Set);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> ObjectSetBuilder<T> builder() {
        return new ObjectSetBuilder<T>(this);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectSetBuilder<T> builder(@NotNull final Class<T> type) {
        return this.builder();
    }
}
