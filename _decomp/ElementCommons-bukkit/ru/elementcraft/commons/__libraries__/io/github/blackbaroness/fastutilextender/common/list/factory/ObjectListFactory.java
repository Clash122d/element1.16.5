// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.function.Supplier;
import java.util.List;
import java.util.stream.Collector;
import java.util.function.Predicate;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectList;

public class ObjectListFactory
{
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> ObjectList<T> create() {
        return this.create(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectList<T> create(final int size) {
        return new ObjectArrayList<T>(size);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectList<T> of(@NotNull final Collection<T> source) {
        return new ObjectArrayList<T>((Collection<? extends T>)source);
    }
    
    @SafeVarargs
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public final <T> ObjectList<T> of(@NotNull final T... source) {
        return new ObjectArrayList<T>(source);
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public <A, T> ObjectList<T> convert(@NotNull final Collection<A> anotherCollection, @NotNull final Function<A, T> converter) {
        final ObjectList<T> result = this.create(anotherCollection.size());
        for (final A object : anotherCollection) {
            result.add(converter.apply(object));
        }
        return result;
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public <T> ObjectList<T> filter(@NotNull final Collection<T> anotherCollection, @NotNull final Predicate<T> filter) {
        final ObjectList<T> result = this.create(anotherCollection.size());
        for (final T object : anotherCollection) {
            if (filter.test(object)) {
                result.add(object);
            }
        }
        return result;
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> Collector<T, ?, ObjectList<T>> collector() {
        return (Collector<T, ?, ObjectList<T>>)Collector.of((Supplier<?>)this::create, List::add, (left, right) -> {
            left.addAll(right);
            return left;
        }, new Collector.Characteristics[0]);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> Collector<T, ?, ObjectList<T>> unmodifiableCollector() {
        return Collector.of((Supplier<?>)this::create, List::add, (left, right) -> {
            left.addAll(right);
            return left;
        }, list -> this.unmodifiable((ObjectList<Object>)list), new Collector.Characteristics[0]);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectList<T> synchronize(@NotNull final ObjectList<T> list) {
        return ObjectLists.synchronize(list);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectList<T> unmodifiable(@NotNull final ObjectList<T> list) {
        return ObjectLists.unmodifiable((ObjectList<? extends T>)list);
    }
    
    @Deprecated
    @Contract(value = "-> new", pure = true)
    @NotNull
    public <T> ObjectListBuilder<T> builder() {
        return new ObjectListBuilder<T>(this);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public <T> ObjectListBuilder<T> builder(@NotNull final Class<T> type) {
        return this.builder();
    }
}
