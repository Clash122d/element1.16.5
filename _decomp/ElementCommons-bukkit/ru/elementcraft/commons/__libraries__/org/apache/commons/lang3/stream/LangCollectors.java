// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.stream;

import java.util.function.BinaryOperator;
import java.util.function.BiConsumer;
import java.util.Collections;
import java.util.StringJoiner;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.Set;

public final class LangCollectors
{
    private static final Set<Collector.Characteristics> CH_NOID;
    
    public static <T, R, A> R collect(final Collector<? super T, A, R> collector, final T... array) {
        return Arrays.stream(array).collect(collector);
    }
    
    public static Collector<Object, ?, String> joining() {
        return new SimpleCollector<Object, Object, String>((Supplier)StringBuilder::new, StringBuilder::append, StringBuilder::append, (Function)StringBuilder::toString, (Set)LangCollectors.CH_NOID);
    }
    
    public static Collector<Object, ?, String> joining(final CharSequence delimiter) {
        return joining(delimiter, "", "");
    }
    
    public static Collector<Object, ?, String> joining(final CharSequence delimiter, final CharSequence prefix, final CharSequence suffix) {
        return joining(delimiter, prefix, suffix, Objects::toString);
    }
    
    public static Collector<Object, ?, String> joining(final CharSequence delimiter, final CharSequence prefix, final CharSequence suffix, final Function<Object, String> toString) {
        return new SimpleCollector<Object, Object, String>(() -> new StringJoiner(delimiter, prefix, suffix), (a, t) -> a.add(toString.apply(t)), StringJoiner::merge, (Function)StringJoiner::toString, (Set)LangCollectors.CH_NOID);
    }
    
    private LangCollectors() {
    }
    
    static {
        CH_NOID = Collections.emptySet();
    }
    
    private static final class SimpleCollector<T, A, R> implements Collector<T, A, R>
    {
        private final BiConsumer<A, T> accumulator;
        private final Set<Characteristics> characteristics;
        private final BinaryOperator<A> combiner;
        private final Function<A, R> finisher;
        private final Supplier<A> supplier;
        
        private SimpleCollector(final Supplier<A> supplier, final BiConsumer<A, T> accumulator, final BinaryOperator<A> combiner, final Function<A, R> finisher, final Set<Characteristics> characteristics) {
            this.supplier = supplier;
            this.accumulator = accumulator;
            this.combiner = combiner;
            this.finisher = finisher;
            this.characteristics = characteristics;
        }
        
        @Override
        public BiConsumer<A, T> accumulator() {
            return this.accumulator;
        }
        
        @Override
        public Set<Characteristics> characteristics() {
            return this.characteristics;
        }
        
        @Override
        public BinaryOperator<A> combiner() {
            return this.combiner;
        }
        
        @Override
        public Function<A, R> finisher() {
            return this.finisher;
        }
        
        @Override
        public Supplier<A> supplier() {
            return this.supplier;
        }
    }
}
