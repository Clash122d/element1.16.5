// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.factory.primitive;

import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import java.util.function.Predicate;
import java.util.Set;

public abstract class PrimitiveSetFactory<P, L extends Set<P>, F extends Predicate<P>>
{
    protected final int defaultSize = 16;
    protected final float loadFactor = 0.25f;
    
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
    public L forArray(@NotNull final P... source) {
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
        return (Collector<P, ?, L>)Collector.of((Supplier<?>)this::create, Set::add, (left, right) -> {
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
    public Collector<P, ?, L> unmodifiableCollector() {
        return Collector.of((Supplier<?>)this::create, Set::add, (left, right) -> {
            if (left.size() < right.size()) {
                right.addAll(left);
                return right;
            }
            else {
                left.addAll(right);
                return left;
            }
        }, (Function<?, L>)this::unmodifiable, new Collector.Characteristics[] { Collector.Characteristics.UNORDERED });
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public PrimitiveSetBuilder<P, L, F> builder() {
        return new PrimitiveSetBuilder<P, L, F>(this);
    }
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L synchronize(@NotNull final L p0);
    
    @Contract(value = "_ -> new", pure = true)
    @NotNull
    public abstract L unmodifiable(@NotNull final L p0);
}
