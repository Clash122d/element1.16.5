// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.stream;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.function.IntFunction;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.panda_std.Pair;
import java.util.function.Function;
import java.util.stream.Stream;

public class PandaStream<T> implements AutoCloseable
{
    private Stream<T> stream;
    
    private PandaStream(final Stream<T> stream) {
        this.stream = stream;
    }
    
    @Override
    public void close() {
        this.stream.close();
    }
    
    public <R> PandaStream<R> stream(final Function<Stream<T>, Stream<R>> function) {
        return new PandaStream<R>(function.apply(this.stream));
    }
    
    public PandaStream<T> concat(final Stream<T> stream) {
        this.stream = Stream.concat((Stream<? extends T>)this.stream, (Stream<? extends T>)stream);
        return this;
    }
    
    public PandaStream<T> concat(final PandaStream<T> pandaStream) {
        this.stream = Stream.concat((Stream<? extends T>)this.stream, (Stream<? extends T>)pandaStream.stream);
        return this;
    }
    
    public PandaStream<T> concat(final Iterable<T> iterable) {
        return this.concat(of(iterable));
    }
    
    @SafeVarargs
    public final PandaStream<T> concat(final T... elements) {
        return this.concat(Stream.of(elements));
    }
    
    public <R> PandaStream<Pair<T, R>> associateWith(final R value) {
        return (PandaStream<Pair<T, R>>)this.map(element -> Pair.of(element, value));
    }
    
    public <R> PandaStream<R> transform(final Function<Stream<T>, Stream<R>> function) {
        return (PandaStream<R>)this.stream((Function<Stream<T>, Stream<Object>>)function);
    }
    
    public <R> PandaStream<R> map(final Function<T, R> function) {
        return new PandaStream<R>(this.stream.map((Function<? super T, ? extends R>)function));
    }
    
    public <A, R> PandaStream<R> mapWith(final A with, final BiFunction<A, T, R> function) {
        return this.map(element -> function.apply(with, element));
    }
    
    public <R> PandaStream<R> mapOpt(final Function<T, Option<R>> function) {
        return (PandaStream<R>)this.map(function).filter(Option::isDefined).map(Option::get);
    }
    
    public <R> PandaStream<R> flatMap(final Function<T, Iterable<R>> function) {
        return new PandaStream<R>(this.stream.flatMap(value -> StreamSupport.stream((Spliterator<Object>)function.apply(value).spliterator(), false)));
    }
    
    public <A, R> PandaStream<R> flatMapWith(final A with, final BiFunction<A, T, Iterable<R>> function) {
        return this.flatMap(element -> function.apply(with, element));
    }
    
    public <R> PandaStream<R> flatMapStream(final Function<T, Stream<R>> function) {
        return new PandaStream<R>(this.stream.flatMap((Function<? super T, ? extends Stream<? extends R>>)function));
    }
    
    public <S> PandaStream<S> is(Class<S> type) {
        if (type.isPrimitive()) {
            type = StreamUtils.convertPrimitiveToWrapper(type);
        }
        final Class<S> obj = type;
        Objects.requireNonNull(obj);
        final PandaStream<Object> filter = this.filter(obj::isInstance);
        final Class<S> obj2 = type;
        Objects.requireNonNull(obj2);
        return filter.map((Function<Object, S>)obj2::cast);
    }
    
    public PandaStream<T> isNot(Class<?> type) {
        if (type.isPrimitive()) {
            type = StreamUtils.convertPrimitiveToWrapper(type);
        }
        final Class<?> obj = type;
        Objects.requireNonNull(obj);
        return this.filterNot((Predicate<T>)obj::isInstance);
    }
    
    public PandaStream<T> filter(final Predicate<T> predicate) {
        return this.with(this.stream.filter(predicate));
    }
    
    public PandaStream<T> filterNot(final Predicate<T> predicate) {
        return this.with(this.stream.filter(obj -> !predicate.test(obj)));
    }
    
    public <E> Result<PandaStream<T>, E> filterToResult(final Function<? super T, Option<E>> predicate) {
        return this.findIterating(predicate).map(Result::error).orElseGet(Result.ok(this));
    }
    
    public <R, E> Result<R, List<E>> search(final Function<T, Result<R, E>> searchFunction) {
        final List<E> errors = new ArrayList<E>();
        return this.map(value -> {
            final Result result = searchFunction.apply(value);
            Objects.requireNonNull(errors);
            return result.onError(errors::add);
        }).filter(Result::isOk).head().map(Result::projectToValue).orElseGet(() -> Result.error(errors));
    }
    
    public PandaStream<T> distinct() {
        return this.with(this.stream.distinct());
    }
    
    public PandaStream<T> sorted() {
        return this.with(this.stream.sorted());
    }
    
    public PandaStream<T> sorted(final Comparator<? super T> comparator) {
        return this.with(this.stream.sorted(comparator));
    }
    
    public PandaStream<T> shuffle() {
        return of(this.toShuffledList());
    }
    
    public PandaStream<T> skip(final long n) {
        return this.with(this.stream.skip(n));
    }
    
    public Option<T> find(final Predicate<T> predicate) {
        return this.filter(predicate).head();
    }
    
    public Option<T> head() {
        return Option.ofOptional(this.stream.findFirst());
    }
    
    public Option<T> last() {
        return Option.ofOptional(this.stream.reduce((first, second) -> second));
    }
    
    public Option<T> any() {
        return Option.ofOptional(this.stream.findAny());
    }
    
    public long count(final Predicate<T> predicate) {
        return this.filter(predicate).count();
    }
    
    public long count() {
        return this.stream.count();
    }
    
    private PandaStream<T> with(final Stream<T> stream) {
        this.stream = stream;
        return this;
    }
    
    public <A, R> R collect(final Collector<? super T, A, R> collector) {
        return this.stream.collect(collector);
    }
    
    public <E extends Exception> PandaStream<T> throwIfNot(final Predicate<T> condition, final Function<T, E> exception) {
        return this.with(this.stream.peek(element -> {
            if (!condition.test(element)) {
                throwException(exception.apply(element));
            }
        }));
    }
    
    private static <R, E extends Throwable> R throwException(final Throwable throwable) throws E, Throwable {
        throw throwable;
    }
    
    public PandaStream<T> takeWhile(final Predicate<T> condition) {
        return new PandaStream<T>(StreamSupport.stream(new TakeWhileSpliterator<T>(this.stream.spliterator(), condition), false));
    }
    
    public PandaStream<T> forEach(final Consumer<? super T> consumer) {
        this.stream.forEach(consumer);
        return this;
    }
    
    public <E> Result<PandaStream<T>, E> forEachByResult(final Function<T, Option<E>> predicate) {
        return this.findIterating(predicate).map(Result::error).orElseGet(Result.ok(this));
    }
    
    public <R> Option<R> findIterating(final Function<? super T, Option<R>> predicate) {
        for (final T element : this.duplicate()) {
            final Option<R> result = predicate.apply(element);
            if (result.isDefined()) {
                return result;
            }
        }
        return Option.none();
    }
    
    public PandaStream<T> duplicate() {
        final List<T> buffer = this.toList();
        this.stream = buffer.stream();
        return of(buffer);
    }
    
    public T[] toArray(final IntFunction<T[]> function) {
        return this.stream.toArray(function);
    }
    
    public List<T> toList() {
        return this.stream.collect((Collector<? super T, ?, List<T>>)Collectors.toList());
    }
    
    public List<T> toShuffledList(final Random random) {
        return this.stream.collect((Collector<? super T, Object, List<T>>)PandaCollectors.shufflingCollector(random));
    }
    
    public List<T> toShuffledList() {
        return this.toShuffledList(ThreadLocalRandom.current());
    }
    
    public Set<T> toSet() {
        return this.stream.collect((Collector<? super T, ?, Set<T>>)Collectors.toSet());
    }
    
    public <K, V> Map<K, V> toMap(final Function<T, K> keyMapper, final Function<T, V> valueMapper) {
        return this.toMap((Supplier<Map<K, V>>)HashMap::new, keyMapper, valueMapper);
    }
    
    public <K, V> Map<K, V> toMap(final Supplier<Map<K, V>> mapSupplier, final Function<T, K> keyMapper, final Function<T, V> valueMapper) {
        return this.stream.collect((Collector<? super T, ?, Map<K, V>>)Collectors.toMap((Function<? super T, ?>)keyMapper, (Function<? super T, ?>)valueMapper, PandaCollectors.throwingMerger(), (Supplier<R>)mapSupplier));
    }
    
    public <K, V> Map<K, V> toMapByPair(final Supplier<Map<K, V>> mapSupplier, final Function<T, Pair<K, V>> mapper) {
        return this.toMap(mapSupplier, key -> mapper.apply(key).getFirst(), value -> mapper.apply(value).getSecond());
    }
    
    public <K, V> Map<K, V> toMapByPair(final Function<T, Pair<K, V>> mapper) {
        return this.toMapByPair((Supplier<Map<K, V>>)HashMap::new, mapper);
    }
    
    public Stream<T> toStream() {
        return this.stream;
    }
    
    public Iterator<T> iterator() {
        return this.stream.iterator();
    }
    
    public static <T> PandaStream<T> of(final Stream<T> stream) {
        return new PandaStream<T>(stream);
    }
    
    public static <T> PandaStream<T> of(final Collection<T> collection) {
        return of(collection.stream());
    }
    
    public static <T> PandaStream<T> of(final Iterable<T> iterable) {
        return of((Stream<T>)StreamSupport.stream((Spliterator<T>)iterable.spliterator(), false));
    }
    
    @SafeVarargs
    public static <T> PandaStream<T> of(final T... array) {
        return of((Stream<T>)Arrays.stream((T[])array));
    }
    
    public static <T> PandaStream<T> empty() {
        return new PandaStream<T>(Stream.empty());
    }
}
