// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.factory.primitive;

import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import java.util.function.Predicate;
import java.util.List;

public abstract class PrimitiveListFactory<P, L extends List<P>, F extends Predicate<P>>
{
    @Contract(value = "-> new", pure = true)
    @NotNull
    public L create() {
        return this.create(16);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L create(final int p0);
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L of(@NotNull final Collection<P> p0);
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public L of(@NotNull final P... source) {
        return this.of(Arrays.asList(source));
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public <A> L convert(@NotNull final Collection<A> anotherCollection, @NotNull final Function<A, P> converter) {
        final L result = this.create(anotherCollection.size());
        for (final A object : anotherCollection) {
            result.add(converter.apply(object));
        }
        return result;
    }
    
    @Contract(value = "_, _ -> new", pure = true)
    @NotNull
    public L filter(@NotNull final Collection<P> anotherCollection, @NotNull final F filter) {
        final L result = this.create(anotherCollection.size());
        for (final P object : anotherCollection) {
            if (filter.test(object)) {
                result.add(object);
            }
        }
        return result;
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public Collector<P, ?, L> collector() {
        return (Collector<P, ?, L>)Collector.of((Supplier<?>)this::create, List::add, (left, right) -> {
            left.addAll(right);
            return left;
        }, new Collector.Characteristics[0]);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public Collector<P, ?, L> unmodifiableCollector() {
        return Collector.of((Supplier<?>)this::create, List::add, (left, right) -> {
            left.addAll(right);
            return left;
        }, (Function<?, L>)this::unmodifiable, new Collector.Characteristics[0]);
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public PrimitiveListBuilder<P, L, F> builder() {
        return new PrimitiveListBuilder<P, L, F>(this);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L synchronize(@NotNull final L p0);
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L unmodifiable(@NotNull final L p0);
}
