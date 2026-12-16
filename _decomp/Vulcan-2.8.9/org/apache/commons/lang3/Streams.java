// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import java.util.Collections;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Set;
import java.util.List;
import java.util.function.Function;
import java.util.function.BinaryOperator;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.Collection;
import java.util.stream.Stream;

@Deprecated
public class Streams
{
    public static <O> FailableStream<O> stream(final Stream<O> stream) {
        return new FailableStream<O>(stream);
    }
    
    public static <O> FailableStream<O> stream(final Collection<O> collection) {
        return stream(collection.stream());
    }
    
    public static <O> Collector<O, ?, O[]> toArray(final Class<O> clazz) {
        return new ArrayCollector<O>(clazz);
    }
    
    @Deprecated
    public static class FailableStream<O>
    {
        private Stream<O> stream;
        private boolean terminated;
        
        public FailableStream(final Stream<O> stream) {
            this.stream = stream;
        }
        
        protected void assertNotTerminated() {
            if (this.terminated) {
                throw new IllegalStateException("This stream is already terminated.");
            }
        }
        
        protected void makeTerminated() {
            this.assertNotTerminated();
            this.terminated = true;
        }
        
        public FailableStream<O> filter(final Functions.FailablePredicate<O, ?> failablePredicate) {
            this.assertNotTerminated();
            this.stream = this.stream.filter(Functions.asPredicate(failablePredicate));
            return this;
        }
        
        public void forEach(final Functions.FailableConsumer<O, ?> failableConsumer) {
            this.makeTerminated();
            this.stream().forEach(Functions.asConsumer(failableConsumer));
        }
        
        public <A, R> R collect(final Collector<? super O, A, R> collector) {
            this.makeTerminated();
            return this.stream().collect(collector);
        }
        
        public <A, R> R collect(final Supplier<R> supplier, final BiConsumer<R, ? super O> biConsumer, final BiConsumer<R, R> biConsumer2) {
            this.makeTerminated();
            return this.stream().collect(supplier, biConsumer, biConsumer2);
        }
        
        public O reduce(final O o, final BinaryOperator<O> binaryOperator) {
            this.makeTerminated();
            return this.stream().reduce(o, binaryOperator);
        }
        
        public <R> FailableStream<R> map(final Functions.FailableFunction<O, R, ?> failableFunction) {
            this.assertNotTerminated();
            return new FailableStream<R>(this.stream.map((Function<? super O, ? extends R>)Functions.asFunction((Functions.FailableFunction<O, ? extends R, ?>)failableFunction)));
        }
        
        public Stream<O> stream() {
            return this.stream;
        }
        
        public boolean allMatch(final Functions.FailablePredicate<O, ?> failablePredicate) {
            this.assertNotTerminated();
            return this.stream().allMatch(Functions.asPredicate(failablePredicate));
        }
        
        public boolean anyMatch(final Functions.FailablePredicate<O, ?> failablePredicate) {
            this.assertNotTerminated();
            return this.stream().anyMatch(Functions.asPredicate(failablePredicate));
        }
    }
    
    @Deprecated
    public static class ArrayCollector<O> implements Collector<O, List<O>, O[]>
    {
        private static final Set<Characteristics> characteristics;
        private final Class<O> elementType;
        
        public ArrayCollector(final Class<O> elementType) {
            this.elementType = elementType;
        }
        
        @Override
        public Supplier<List<O>> supplier() {
            return (Supplier<List<O>>)ArrayList::new;
        }
        
        @Override
        public BiConsumer<List<O>, O> accumulator() {
            return List::add;
        }
        
        @Override
        public BinaryOperator<List<O>> combiner() {
            return (BinaryOperator<List<O>>)((list, list3) -> {
                list.addAll(list3);
                return list;
            });
        }
        
        @Override
        public Function<List<O>, O[]> finisher() {
            return (Function<List<O>, O[]>)(list2 -> list2.toArray((Object[])Array.newInstance(this.elementType, list2.size())));
        }
        
        @Override
        public Set<Characteristics> characteristics() {
            return ArrayCollector.characteristics;
        }
        
        static {
            characteristics = Collections.emptySet();
        }
    }
}
