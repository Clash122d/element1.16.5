// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.stream;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.Failable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailablePredicate;
import java.util.function.Consumer;
import java.util.Collections;
import java.util.ArrayList;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;
import java.util.function.Function;
import java.util.function.BinaryOperator;
import java.util.function.BiConsumer;
import java.util.Set;
import java.util.List;
import java.util.stream.Collector;
import java.util.Spliterators;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import java.util.Enumeration;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.Collection;

public class Streams
{
    public static <T> FailableStream<T> failableStream(final Collection<T> stream) {
        return failableStream((Stream<T>)of((Collection<T>)stream));
    }
    
    public static <T> FailableStream<T> failableStream(final Stream<T> stream) {
        return new FailableStream<T>(stream);
    }
    
    public static <T> FailableStream<T> failableStream(final T value) {
        return failableStream((Stream<T>)streamOf((T)value));
    }
    
    @SafeVarargs
    public static <T> FailableStream<T> failableStream(final T... values) {
        return failableStream((Stream<T>)of((T[])values));
    }
    
    public static <E> Stream<E> instancesOf(final Class<? super E> clazz, final Collection<? super E> collection) {
        return instancesOf(clazz, of((Collection<?>)collection));
    }
    
    private static <E> Stream<E> instancesOf(final Class<? super E> clazz, final Stream<?> stream) {
        final Stream<?> of = of(stream);
        Objects.requireNonNull(clazz);
        return (Stream<E>)of.filter(clazz::isInstance);
    }
    
    public static <E> Stream<E> nonNull(final Collection<E> collection) {
        return (Stream<E>)of((Collection<Object>)collection).filter(Objects::nonNull);
    }
    
    public static <E> Stream<E> nonNull(final E array) {
        return nonNull((Stream<E>)streamOf((E)array));
    }
    
    @SafeVarargs
    public static <E> Stream<E> nonNull(final E... array) {
        return nonNull((Stream<E>)of((E[])array));
    }
    
    public static <E> Stream<E> nonNull(final Stream<E> stream) {
        return (Stream<E>)of((Stream<Object>)stream).filter(Objects::nonNull);
    }
    
    public static <E> Stream<E> of(final Collection<E> collection) {
        return (collection == null) ? Stream.empty() : collection.stream();
    }
    
    public static <E> Stream<E> of(final Enumeration<E> enumeration) {
        return StreamSupport.stream(new EnumerationSpliterator<E>(Long.MAX_VALUE, 16, enumeration), false);
    }
    
    public static <E> Stream<E> of(final Iterable<E> iterable) {
        return (iterable == null) ? Stream.empty() : StreamSupport.stream(iterable.spliterator(), false);
    }
    
    public static <E> Stream<E> of(final Iterator<E> iterator) {
        return (iterator == null) ? Stream.empty() : StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<? extends E>)iterator, 16), false);
    }
    
    private static <E> Stream<E> of(final Stream<E> stream) {
        return (stream == null) ? Stream.empty() : stream;
    }
    
    @SafeVarargs
    public static <T> Stream<T> of(final T... values) {
        return (values == null) ? Stream.empty() : Stream.of(values);
    }
    
    @Deprecated
    public static <E> FailableStream<E> stream(final Collection<E> collection) {
        return failableStream(collection);
    }
    
    @Deprecated
    public static <T> FailableStream<T> stream(final Stream<T> stream) {
        return (FailableStream<T>)failableStream((Stream<Object>)stream);
    }
    
    private static <T> Stream<T> streamOf(final T value) {
        return (value == null) ? Stream.empty() : Stream.of(value);
    }
    
    public static <T> Collector<T, ?, T[]> toArray(final Class<T> elementType) {
        return new ArrayCollector<T>(elementType);
    }
    
    @Deprecated
    public Streams() {
    }
    
    public static class ArrayCollector<E> implements Collector<E, List<E>, E[]>
    {
        private static final Set<Characteristics> characteristics;
        private final Class<E> elementType;
        
        public ArrayCollector(final Class<E> elementType) {
            this.elementType = Objects.requireNonNull(elementType, "elementType");
        }
        
        @Override
        public BiConsumer<List<E>, E> accumulator() {
            return List::add;
        }
        
        @Override
        public Set<Characteristics> characteristics() {
            return ArrayCollector.characteristics;
        }
        
        @Override
        public BinaryOperator<List<E>> combiner() {
            return (BinaryOperator<List<E>>)((left, right) -> {
                left.addAll(right);
                return left;
            });
        }
        
        @Override
        public Function<List<E>, E[]> finisher() {
            return (Function<List<E>, E[]>)(list -> list.toArray(ArrayUtils.newInstance(this.elementType, list.size())));
        }
        
        @Override
        public Supplier<List<E>> supplier() {
            return (Supplier<List<E>>)ArrayList::new;
        }
        
        static {
            characteristics = Collections.emptySet();
        }
    }
    
    private static final class EnumerationSpliterator<T> extends Spliterators.AbstractSpliterator<T>
    {
        private final Enumeration<T> enumeration;
        
        protected EnumerationSpliterator(final long estimatedSize, final int additionalCharacteristics, final Enumeration<T> enumeration) {
            super(estimatedSize, additionalCharacteristics);
            this.enumeration = Objects.requireNonNull(enumeration, "enumeration");
        }
        
        @Override
        public void forEachRemaining(final Consumer<? super T> action) {
            while (this.enumeration.hasMoreElements()) {
                this.next(action);
            }
        }
        
        private boolean next(final Consumer<? super T> action) {
            action.accept(this.enumeration.nextElement());
            return true;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super T> action) {
            return this.enumeration.hasMoreElements() && this.next(action);
        }
    }
    
    public static class FailableStream<T>
    {
        private Stream<T> stream;
        private boolean terminated;
        
        public FailableStream(final Stream<T> stream) {
            this.stream = stream;
        }
        
        public boolean allMatch(final FailablePredicate<T, ?> predicate) {
            this.assertNotTerminated();
            return this.stream().allMatch(Failable.asPredicate(predicate));
        }
        
        public boolean anyMatch(final FailablePredicate<T, ?> predicate) {
            this.assertNotTerminated();
            return this.stream().anyMatch(Failable.asPredicate(predicate));
        }
        
        protected void assertNotTerminated() {
            if (this.terminated) {
                throw new IllegalStateException("This stream is already terminated.");
            }
        }
        
        public <A, R> R collect(final Collector<? super T, A, R> collector) {
            this.makeTerminated();
            return this.stream().collect(collector);
        }
        
        public <A, R> R collect(final Supplier<R> supplier, final BiConsumer<R, ? super T> accumulator, final BiConsumer<R, R> combiner) {
            this.makeTerminated();
            return this.stream().collect(supplier, accumulator, combiner);
        }
        
        public FailableStream<T> filter(final FailablePredicate<T, ?> predicate) {
            this.assertNotTerminated();
            this.stream = this.stream.filter(Failable.asPredicate(predicate));
            return this;
        }
        
        public void forEach(final FailableConsumer<T, ?> action) {
            this.makeTerminated();
            this.stream().forEach(Failable.asConsumer(action));
        }
        
        protected void makeTerminated() {
            this.assertNotTerminated();
            this.terminated = true;
        }
        
        public <R> FailableStream<R> map(final FailableFunction<T, R, ?> mapper) {
            this.assertNotTerminated();
            return new FailableStream<R>(this.stream.map((Function<? super T, ? extends R>)Failable.asFunction((FailableFunction<T, ? extends R, ?>)mapper)));
        }
        
        public T reduce(final T identity, final BinaryOperator<T> accumulator) {
            this.makeTerminated();
            return this.stream().reduce(identity, accumulator);
        }
        
        public Stream<T> stream() {
            return this.stream;
        }
    }
}
