// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.HashSet;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListenerFactory;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListener;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.util.retry.Retry;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.util.logging.Level;
import java.util.NoSuchElementException;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.stream.Collector;
import java.util.function.BiConsumer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Predicate;
import java.util.List;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple8;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple7;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple6;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple5;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple4;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuples;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple3;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.time.Duration;
import java.util.concurrent.Callable;
import java.util.Objects;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import java.util.function.BiPredicate;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;

public abstract class Flux<T> implements CorePublisher<T>
{
    static final BiFunction TUPLE2_BIFUNCTION;
    static final Supplier LIST_SUPPLIER;
    static final Supplier SET_SUPPLIER;
    static final BooleanSupplier ALWAYS_BOOLEAN_SUPPLIER;
    static final BiPredicate OBJECT_EQUAL;
    static final Function IDENTITY_FUNCTION;
    
    @SafeVarargs
    public static <T, V> Flux<V> combineLatest(final Function<Object[], V> combinator, final Publisher<? extends T>... sources) {
        return combineLatest(combinator, Queues.XS_BUFFER_SIZE, (Publisher<?>[])sources);
    }
    
    @SafeVarargs
    public static <T, V> Flux<V> combineLatest(final Function<Object[], V> combinator, final int prefetch, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length != 1) {
            return onAssembly((Flux<V>)new FluxCombineLatest(sources, (Function<Object[], Object>)combinator, (Supplier<? extends Queue<FluxCombineLatest.SourceAndArray>>)Queues.get(prefetch), prefetch));
        }
        final Publisher<? extends T> source = sources[0];
        if (source instanceof Fuseable) {
            return onAssembly((Flux<V>)new FluxMapFuseable(from((Publisher<?>)source), v -> combinator.apply(new Object[] { v })));
        }
        return onAssembly((Flux<V>)new FluxMap(from((Publisher<?>)source), v -> combinator.apply(new Object[] { v })));
    }
    
    public static <T1, T2, V> Flux<V> combineLatest(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final BiFunction<? super T1, ? super T2, ? extends V> combinator) {
        return combineLatest(tuple -> combinator.apply(tuple[0], tuple[1]), (Publisher<?>[])new Publisher[] { source1, source2 });
    }
    
    public static <T1, T2, T3, V> Flux<V> combineLatest(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Function<Object[], V> combinator) {
        return combineLatest(combinator, source1, source2, source3);
    }
    
    public static <T1, T2, T3, T4, V> Flux<V> combineLatest(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Function<Object[], V> combinator) {
        return combineLatest(combinator, source1, source2, source3, source4);
    }
    
    public static <T1, T2, T3, T4, T5, V> Flux<V> combineLatest(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5, final Function<Object[], V> combinator) {
        return combineLatest(combinator, source1, source2, source3, source4, source5);
    }
    
    public static <T1, T2, T3, T4, T5, T6, V> Flux<V> combineLatest(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5, final Publisher<? extends T6> source6, final Function<Object[], V> combinator) {
        return combineLatest(combinator, source1, source2, source3, source4, source5, source6);
    }
    
    public static <T, V> Flux<V> combineLatest(final Iterable<? extends Publisher<? extends T>> sources, final Function<Object[], V> combinator) {
        return combineLatest((Iterable<? extends Publisher<?>>)sources, Queues.XS_BUFFER_SIZE, combinator);
    }
    
    public static <T, V> Flux<V> combineLatest(final Iterable<? extends Publisher<? extends T>> sources, final int prefetch, final Function<Object[], V> combinator) {
        return onAssembly((Flux<V>)new FluxCombineLatest(sources, (Function<Object[], Object>)combinator, (Supplier<? extends Queue<FluxCombineLatest.SourceAndArray>>)Queues.get(prefetch), prefetch));
    }
    
    public static <T> Flux<T> concat(final Iterable<? extends Publisher<? extends T>> sources) {
        return onAssembly(new FluxConcatIterable<T>(sources));
    }
    
    @SafeVarargs
    public final Flux<T> concatWithValues(final T... values) {
        return this.concatWith((Publisher<? extends T>)fromArray(values));
    }
    
    public static <T> Flux<T> concat(final Publisher<? extends Publisher<? extends T>> sources) {
        return concat(sources, Queues.XS_BUFFER_SIZE);
    }
    
    public static <T> Flux<T> concat(final Publisher<? extends Publisher<? extends T>> sources, final int prefetch) {
        return from((Publisher<?>)sources).concatMap((Function<? super Object, ? extends Publisher<? extends T>>)identityFunction(), prefetch);
    }
    
    @SafeVarargs
    public static <T> Flux<T> concat(final Publisher<? extends T>... sources) {
        return onAssembly(new FluxConcatArray<T>(false, sources));
    }
    
    public static <T> Flux<T> concatDelayError(final Publisher<? extends Publisher<? extends T>> sources) {
        return concatDelayError(sources, Queues.XS_BUFFER_SIZE);
    }
    
    public static <T> Flux<T> concatDelayError(final Publisher<? extends Publisher<? extends T>> sources, final int prefetch) {
        return from((Publisher<?>)sources).concatMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)identityFunction(), prefetch);
    }
    
    public static <T> Flux<T> concatDelayError(final Publisher<? extends Publisher<? extends T>> sources, final boolean delayUntilEnd, final int prefetch) {
        return from((Publisher<?>)sources).concatMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)identityFunction(), delayUntilEnd, prefetch);
    }
    
    @SafeVarargs
    public static <T> Flux<T> concatDelayError(final Publisher<? extends T>... sources) {
        return onAssembly(new FluxConcatArray<T>(true, sources));
    }
    
    public static <T> Flux<T> create(final Consumer<? super FluxSink<T>> emitter) {
        return create(emitter, FluxSink.OverflowStrategy.BUFFER);
    }
    
    public static <T> Flux<T> create(final Consumer<? super FluxSink<T>> emitter, final FluxSink.OverflowStrategy backpressure) {
        return onAssembly(new FluxCreate<T>(emitter, backpressure, FluxCreate.CreateMode.PUSH_PULL));
    }
    
    public static <T> Flux<T> push(final Consumer<? super FluxSink<T>> emitter) {
        return push(emitter, FluxSink.OverflowStrategy.BUFFER);
    }
    
    public static <T> Flux<T> push(final Consumer<? super FluxSink<T>> emitter, final FluxSink.OverflowStrategy backpressure) {
        return onAssembly(new FluxCreate<T>(emitter, backpressure, FluxCreate.CreateMode.PUSH_ONLY));
    }
    
    public static <T> Flux<T> defer(final Supplier<? extends Publisher<T>> supplier) {
        return onAssembly(new FluxDefer<T>((Supplier<? extends Publisher<? extends T>>)supplier));
    }
    
    public static <T> Flux<T> deferContextual(final Function<ContextView, ? extends Publisher<T>> contextualPublisherFactory) {
        return onAssembly(new FluxDeferContextual<T>((Function<ContextView, ? extends Publisher<? extends T>>)contextualPublisherFactory));
    }
    
    public static <T> Flux<T> empty() {
        return FluxEmpty.instance();
    }
    
    public static <T> Flux<T> error(final Throwable error) {
        return error(error, false);
    }
    
    public static <T> Flux<T> error(final Supplier<? extends Throwable> errorSupplier) {
        return onAssembly(new FluxErrorSupplied<T>(errorSupplier));
    }
    
    public static <O> Flux<O> error(final Throwable throwable, final boolean whenRequested) {
        if (whenRequested) {
            return onAssembly(new FluxErrorOnRequest<O>(throwable));
        }
        return onAssembly(new FluxError<O>(throwable));
    }
    
    @SafeVarargs
    @Deprecated
    public static <I> Flux<I> first(final Publisher<? extends I>... sources) {
        return (Flux<I>)firstWithSignal((Publisher<?>[])sources);
    }
    
    @Deprecated
    public static <I> Flux<I> first(final Iterable<? extends Publisher<? extends I>> sources) {
        return (Flux<I>)firstWithSignal((Iterable<? extends Publisher<?>>)sources);
    }
    
    @SafeVarargs
    public static <I> Flux<I> firstWithSignal(final Publisher<? extends I>... sources) {
        return onAssembly(new FluxFirstWithSignal<I>(sources));
    }
    
    public static <I> Flux<I> firstWithSignal(final Iterable<? extends Publisher<? extends I>> sources) {
        return onAssembly(new FluxFirstWithSignal<I>(sources));
    }
    
    public static <I> Flux<I> firstWithValue(final Iterable<? extends Publisher<? extends I>> sources) {
        return onAssembly(new FluxFirstWithValue<I>(sources));
    }
    
    @SafeVarargs
    public static <I> Flux<I> firstWithValue(final Publisher<? extends I> first, final Publisher<? extends I>... others) {
        if (first instanceof FluxFirstWithValue) {
            final FluxFirstWithValue<I> orPublisher = (FluxFirstWithValue)first;
            final FluxFirstWithValue<I> result = orPublisher.firstValuedAdditionalSources(others);
            if (result != null) {
                return result;
            }
        }
        return onAssembly(new FluxFirstWithValue<I>(first, others));
    }
    
    public static <T> Flux<T> from(final Publisher<? extends T> source) {
        if (source instanceof Flux && !ContextPropagationSupport.shouldWrapPublisher(source)) {
            final Flux<T> casted = (Flux)source;
            return casted;
        }
        return onAssembly(wrap(source));
    }
    
    public static <T> Flux<T> fromArray(final T[] array) {
        if (array.length == 0) {
            return empty();
        }
        if (array.length == 1) {
            return just(array[0]);
        }
        return onAssembly(new FluxArray<T>(array));
    }
    
    public static <T> Flux<T> fromIterable(final Iterable<? extends T> it) {
        return onAssembly(new FluxIterable<T>(it));
    }
    
    public static <T> Flux<T> fromStream(final Stream<? extends T> s) {
        Objects.requireNonNull(s, "Stream s must be provided");
        return onAssembly(new FluxStream<T>(() -> s));
    }
    
    public static <T> Flux<T> fromStream(final Supplier<Stream<? extends T>> streamSupplier) {
        return onAssembly(new FluxStream<T>(streamSupplier));
    }
    
    public static <T> Flux<T> generate(final Consumer<SynchronousSink<T>> generator) {
        Objects.requireNonNull(generator, "generator");
        return onAssembly((Flux<T>)new FluxGenerate((Consumer<SynchronousSink<Object>>)generator));
    }
    
    public static <T, S> Flux<T> generate(final Callable<S> stateSupplier, final BiFunction<S, SynchronousSink<T>, S> generator) {
        return onAssembly((Flux<T>)new FluxGenerate((Callable<Object>)stateSupplier, (BiFunction<Object, SynchronousSink<Object>, Object>)generator));
    }
    
    public static <T, S> Flux<T> generate(final Callable<S> stateSupplier, final BiFunction<S, SynchronousSink<T>, S> generator, final Consumer<? super S> stateConsumer) {
        return onAssembly((Flux<T>)new FluxGenerate((Callable<Object>)stateSupplier, (BiFunction<Object, SynchronousSink<Object>, Object>)generator, (Consumer<? super Object>)stateConsumer));
    }
    
    public static Flux<Long> interval(final Duration period) {
        return interval(period, Schedulers.parallel());
    }
    
    public static Flux<Long> interval(final Duration delay, final Duration period) {
        return interval(delay, period, Schedulers.parallel());
    }
    
    public static Flux<Long> interval(final Duration period, final Scheduler timer) {
        return interval(period, period, timer);
    }
    
    public static Flux<Long> interval(final Duration delay, final Duration period, final Scheduler timer) {
        return onAssembly((Flux<Long>)new FluxInterval(delay.toNanos(), period.toNanos(), TimeUnit.NANOSECONDS, timer));
    }
    
    @SafeVarargs
    public static <T> Flux<T> just(final T... data) {
        return (Flux<T>)fromArray((Object[])data);
    }
    
    public static <T> Flux<T> just(final T data) {
        return onAssembly(new FluxJust<T>(data));
    }
    
    public static <T> Flux<T> merge(final Publisher<? extends Publisher<? extends T>> source) {
        return merge(source, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }
    
    public static <T> Flux<T> merge(final Publisher<? extends Publisher<? extends T>> source, final int concurrency) {
        return merge(source, concurrency, Queues.XS_BUFFER_SIZE);
    }
    
    public static <T> Flux<T> merge(final Publisher<? extends Publisher<? extends T>> source, final int concurrency, final int prefetch) {
        return onAssembly((Flux<T>)new FluxFlatMap(from((Publisher<?>)source), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), false, concurrency, Queues.get(concurrency), prefetch, Queues.get(prefetch)));
    }
    
    public static <I> Flux<I> merge(final Iterable<? extends Publisher<? extends I>> sources) {
        return merge((Publisher<? extends Publisher<? extends I>>)fromIterable((Iterable<?>)sources));
    }
    
    @SafeVarargs
    public static <I> Flux<I> merge(final Publisher<? extends I>... sources) {
        return merge(Queues.XS_BUFFER_SIZE, sources);
    }
    
    @SafeVarargs
    public static <I> Flux<I> merge(final int prefetch, final Publisher<? extends I>... sources) {
        return merge(prefetch, false, sources);
    }
    
    @SafeVarargs
    public static <I> Flux<I> mergeDelayError(final int prefetch, final Publisher<? extends I>... sources) {
        return merge(prefetch, true, sources);
    }
    
    @SafeVarargs
    public static <I extends Comparable<? super I>> Flux<I> mergePriority(final Publisher<? extends I>... sources) {
        return mergePriority(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), sources);
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergePriority(final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        return mergePriority(Queues.SMALL_BUFFER_SIZE, comparator, sources);
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergePriority(final int prefetch, final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMergeComparing<T>(prefetch, comparator, false, false, sources));
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergePriorityDelayError(final int prefetch, final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMergeComparing<T>(prefetch, comparator, true, false, sources));
    }
    
    @SafeVarargs
    public static <I extends Comparable<? super I>> Flux<I> mergeComparing(final Publisher<? extends I>... sources) {
        return mergeComparing(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), sources);
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergeComparing(final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        return mergeComparing(Queues.SMALL_BUFFER_SIZE, comparator, sources);
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergeComparing(final int prefetch, final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMergeComparing<T>(prefetch, comparator, false, true, sources));
    }
    
    @SafeVarargs
    public static <T> Flux<T> mergeComparingDelayError(final int prefetch, final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMergeComparing<T>(prefetch, comparator, true, true, sources));
    }
    
    @SafeVarargs
    @Deprecated
    public static <I extends Comparable<? super I>> Flux<I> mergeOrdered(final Publisher<? extends I>... sources) {
        return mergeOrdered(Queues.SMALL_BUFFER_SIZE, Comparator.naturalOrder(), sources);
    }
    
    @SafeVarargs
    @Deprecated
    public static <T> Flux<T> mergeOrdered(final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        return mergeOrdered(Queues.SMALL_BUFFER_SIZE, comparator, sources);
    }
    
    @SafeVarargs
    @Deprecated
    public static <T> Flux<T> mergeOrdered(final int prefetch, final Comparator<? super T> comparator, final Publisher<? extends T>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMergeComparing<T>(prefetch, comparator, true, true, sources));
    }
    
    public static <T> Flux<T> mergeSequential(final Publisher<? extends Publisher<? extends T>> sources) {
        return mergeSequential(sources, false, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }
    
    public static <T> Flux<T> mergeSequential(final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        return mergeSequential(sources, false, maxConcurrency, prefetch);
    }
    
    public static <T> Flux<T> mergeSequentialDelayError(final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        return mergeSequential(sources, true, maxConcurrency, prefetch);
    }
    
    @SafeVarargs
    public static <I> Flux<I> mergeSequential(final Publisher<? extends I>... sources) {
        return mergeSequential(Queues.XS_BUFFER_SIZE, false, sources);
    }
    
    @SafeVarargs
    public static <I> Flux<I> mergeSequential(final int prefetch, final Publisher<? extends I>... sources) {
        return mergeSequential(prefetch, false, sources);
    }
    
    @SafeVarargs
    public static <I> Flux<I> mergeSequentialDelayError(final int prefetch, final Publisher<? extends I>... sources) {
        return mergeSequential(prefetch, true, sources);
    }
    
    public static <I> Flux<I> mergeSequential(final Iterable<? extends Publisher<? extends I>> sources) {
        return mergeSequential(sources, false, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }
    
    public static <I> Flux<I> mergeSequential(final Iterable<? extends Publisher<? extends I>> sources, final int maxConcurrency, final int prefetch) {
        return mergeSequential(sources, false, maxConcurrency, prefetch);
    }
    
    public static <I> Flux<I> mergeSequentialDelayError(final Iterable<? extends Publisher<? extends I>> sources, final int maxConcurrency, final int prefetch) {
        return mergeSequential(sources, true, maxConcurrency, prefetch);
    }
    
    public static <T> Flux<T> never() {
        return FluxNever.instance();
    }
    
    public static Flux<Integer> range(final int start, final int count) {
        if (count == 1) {
            return just(start);
        }
        if (count == 0) {
            return empty();
        }
        return onAssembly((Flux<Integer>)new FluxRange(start, count));
    }
    
    public static <T> Flux<T> switchOnNext(final Publisher<? extends Publisher<? extends T>> mergedPublishers) {
        return onAssembly((Flux<T>)new FluxSwitchMapNoPrefetch(from((Publisher<?>)mergedPublishers), (Function<? super Object, ? extends Publisher<?>>)identityFunction()));
    }
    
    @Deprecated
    public static <T> Flux<T> switchOnNext(final Publisher<? extends Publisher<? extends T>> mergedPublishers, final int prefetch) {
        if (prefetch == 0) {
            return onAssembly((Flux<T>)new FluxSwitchMapNoPrefetch(from((Publisher<?>)mergedPublishers), (Function<? super Object, ? extends Publisher<?>>)identityFunction()));
        }
        return onAssembly((Flux<T>)new FluxSwitchMap(from((Publisher<?>)mergedPublishers), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), Queues.unbounded(prefetch), prefetch));
    }
    
    public static <T, D> Flux<T> using(final Callable<? extends D> resourceSupplier, final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier, final Consumer<? super D> resourceCleanup) {
        return using((Callable<?>)resourceSupplier, (Function<? super Object, ? extends Publisher<? extends T>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, true);
    }
    
    public static <T, D> Flux<T> using(final Callable<? extends D> resourceSupplier, final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier, final Consumer<? super D> resourceCleanup, final boolean eager) {
        return onAssembly((Flux<T>)new FluxUsing((Callable<Object>)resourceSupplier, (Function<? super Object, ? extends Publisher<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    public static <T, D> Flux<T> usingWhen(final Publisher<D> resourceSupplier, final Function<? super D, ? extends Publisher<? extends T>> resourceClosure, final Function<? super D, ? extends Publisher<?>> asyncCleanup) {
        return usingWhen(resourceSupplier, resourceClosure, asyncCleanup, (resource, error) -> asyncCleanup.apply(resource), asyncCleanup);
    }
    
    public static <T, D> Flux<T> usingWhen(final Publisher<D> resourceSupplier, final Function<? super D, ? extends Publisher<? extends T>> resourceClosure, final Function<? super D, ? extends Publisher<?>> asyncComplete, final BiFunction<? super D, ? super Throwable, ? extends Publisher<?>> asyncError, final Function<? super D, ? extends Publisher<?>> asyncCancel) {
        return onAssembly((Flux<T>)new FluxUsingWhen((Publisher<Object>)resourceSupplier, (Function<? super Object, ? extends Publisher<?>>)resourceClosure, (Function<? super Object, ? extends Publisher<?>>)asyncComplete, (BiFunction<? super Object, ? super Throwable, ? extends Publisher<?>>)asyncError, (Function<? super Object, ? extends Publisher<?>>)asyncCancel));
    }
    
    public static <T1, T2, O> Flux<O> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final BiFunction<? super T1, ? super T2, ? extends O> combinator) {
        return onAssembly((Flux<O>)new FluxZip(source1, (Publisher<? extends U>)source2, (BiFunction<? super Object, ? super U, ?>)combinator, Queues.xs(), Queues.XS_BUFFER_SIZE));
    }
    
    public static <T1, T2> Flux<Tuple2<T1, T2>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2) {
        return zip((Publisher<?>)source1, (Publisher<?>)source2, (BiFunction<? super Object, ? super Object, ? extends Tuple2<T1, T2>>)tuple2Function());
    }
    
    public static <T1, T2, T3> Flux<Tuple3<T1, T2, T3>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3) {
        return zip((Function<? super Object[], ? extends Tuple3<T1, T2, T3>>)Tuples.fn3(), (Publisher<?>[])new Publisher[] { source1, source2, source3 });
    }
    
    public static <T1, T2, T3, T4> Flux<Tuple4<T1, T2, T3, T4>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4) {
        return zip((Function<? super Object[], ? extends Tuple4<T1, T2, T3, T4>>)Tuples.fn4(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4 });
    }
    
    public static <T1, T2, T3, T4, T5> Flux<Tuple5<T1, T2, T3, T4, T5>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5) {
        return zip((Function<? super Object[], ? extends Tuple5<T1, T2, T3, T4, T5>>)Tuples.fn5(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5 });
    }
    
    public static <T1, T2, T3, T4, T5, T6> Flux<Tuple6<T1, T2, T3, T4, T5, T6>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5, final Publisher<? extends T6> source6) {
        return zip((Function<? super Object[], ? extends Tuple6<T1, T2, T3, T4, T5, T6>>)Tuples.fn6(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6 });
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7> Flux<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5, final Publisher<? extends T6> source6, final Publisher<? extends T7> source7) {
        return zip((Function<? super Object[], ? extends Tuple7<T1, T2, T3, T4, T5, T6, T7>>)Tuples.fn7(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7 });
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8> Flux<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(final Publisher<? extends T1> source1, final Publisher<? extends T2> source2, final Publisher<? extends T3> source3, final Publisher<? extends T4> source4, final Publisher<? extends T5> source5, final Publisher<? extends T6> source6, final Publisher<? extends T7> source7, final Publisher<? extends T8> source8) {
        return zip((Function<? super Object[], ? extends Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>>)Tuples.fn8(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7, source8 });
    }
    
    public static <O> Flux<O> zip(final Iterable<? extends Publisher<?>> sources, final Function<? super Object[], ? extends O> combinator) {
        return zip(sources, Queues.XS_BUFFER_SIZE, combinator);
    }
    
    public static <O> Flux<O> zip(final Iterable<? extends Publisher<?>> sources, final int prefetch, final Function<? super Object[], ? extends O> combinator) {
        return onAssembly((Flux<O>)new FluxZip(sources, combinator, Queues.get(prefetch), prefetch));
    }
    
    @SafeVarargs
    public static <I, O> Flux<O> zip(final Function<? super Object[], ? extends O> combinator, final Publisher<? extends I>... sources) {
        return zip(combinator, Queues.XS_BUFFER_SIZE, (Publisher<?>[])sources);
    }
    
    @SafeVarargs
    public static <I, O> Flux<O> zip(final Function<? super Object[], ? extends O> combinator, final int prefetch, final Publisher<? extends I>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length != 1) {
            return onAssembly((Flux<O>)new FluxZip(sources, combinator, Queues.get(prefetch), prefetch));
        }
        final Publisher<? extends I> source = sources[0];
        if (source instanceof Fuseable) {
            return onAssembly((Flux<O>)new FluxMapFuseable(from((Publisher<?>)source), v -> combinator.apply(new Object[] { v })));
        }
        return onAssembly((Flux<O>)new FluxMap(from((Publisher<?>)source), v -> combinator.apply(new Object[] { v })));
    }
    
    public static <TUPLE extends Tuple2, V> Flux<V> zip(final Publisher<? extends Publisher<?>> sources, final Function<? super TUPLE, ? extends V> combinator) {
        return onAssembly((Flux<V>)new FluxBuffer(from((Publisher<? extends T>)sources), Integer.MAX_VALUE, listSupplier()).flatMap((Function)new Function<List<? extends Publisher<?>>, Publisher<V>>() {
            @Override
            public Publisher<V> apply(final List<? extends Publisher<?>> publishers) {
                return (Publisher<V>)Flux.zip((Function<? super Object[], ?>)Tuples.fnAny((Function<Tuple2, ? extends O>)combinator), (Publisher<?>[])publishers.toArray(new Publisher[publishers.size()]));
            }
        }));
    }
    
    public final Mono<Boolean> all(final Predicate<? super T> predicate) {
        return Mono.onAssembly(new MonoAll(this, (Predicate<? super Object>)predicate));
    }
    
    public final Mono<Boolean> any(final Predicate<? super T> predicate) {
        return Mono.onAssembly(new MonoAny(this, (Predicate<? super Object>)predicate));
    }
    
    public final <P> P as(final Function<? super Flux<T>, P> transformer) {
        return transformer.apply(this);
    }
    
    @Nullable
    public final T blockFirst() {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingFirstSubscriber<T> subscriber = new BlockingFirstSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet();
    }
    
    @Nullable
    public final T blockFirst(final Duration timeout) {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingFirstSubscriber<T> subscriber = new BlockingFirstSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet(timeout.toNanos(), TimeUnit.NANOSECONDS);
    }
    
    @Nullable
    public final T blockLast() {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingLastSubscriber<T> subscriber = new BlockingLastSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet();
    }
    
    @Nullable
    public final T blockLast(final Duration timeout) {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingLastSubscriber<T> subscriber = new BlockingLastSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet(timeout.toNanos(), TimeUnit.NANOSECONDS);
    }
    
    public final Flux<List<T>> buffer() {
        return this.buffer(Integer.MAX_VALUE);
    }
    
    public final Flux<List<T>> buffer(final int maxSize) {
        return this.buffer(maxSize, listSupplier());
    }
    
    public final <C extends Collection<? super T>> Flux<C> buffer(final int maxSize, final Supplier<C> bufferSupplier) {
        return onAssembly((Flux<C>)new FluxBuffer(this, maxSize, (Supplier<Collection>)bufferSupplier));
    }
    
    public final Flux<List<T>> buffer(final int maxSize, final int skip) {
        return this.buffer(maxSize, skip, listSupplier());
    }
    
    public final <C extends Collection<? super T>> Flux<C> buffer(final int maxSize, final int skip, final Supplier<C> bufferSupplier) {
        return onAssembly((Flux<C>)new FluxBuffer(this, maxSize, skip, (Supplier<Collection>)bufferSupplier));
    }
    
    public final Flux<List<T>> buffer(final Publisher<?> other) {
        return this.buffer(other, listSupplier());
    }
    
    public final <C extends Collection<? super T>> Flux<C> buffer(final Publisher<?> other, final Supplier<C> bufferSupplier) {
        return onAssembly((Flux<C>)new FluxBufferBoundary(this, (Publisher<Object>)other, (Supplier<Collection>)bufferSupplier));
    }
    
    public final Flux<List<T>> buffer(final Duration bufferingTimespan) {
        return this.buffer(bufferingTimespan, Schedulers.parallel());
    }
    
    public final Flux<List<T>> buffer(final Duration bufferingTimespan, final Duration openBufferEvery) {
        return this.buffer(bufferingTimespan, openBufferEvery, Schedulers.parallel());
    }
    
    public final Flux<List<T>> buffer(final Duration bufferingTimespan, final Scheduler timer) {
        return this.buffer(interval(bufferingTimespan, timer));
    }
    
    public final Flux<List<T>> buffer(final Duration bufferingTimespan, final Duration openBufferEvery, final Scheduler timer) {
        if (bufferingTimespan.equals(openBufferEvery)) {
            return this.buffer(bufferingTimespan, timer);
        }
        return this.bufferWhen((Publisher<Long>)interval(Duration.ZERO, openBufferEvery, timer), aLong -> Mono.delay(bufferingTimespan, timer));
    }
    
    public final Flux<List<T>> bufferTimeout(final int maxSize, final Duration maxTime) {
        return this.bufferTimeout(maxSize, maxTime, listSupplier());
    }
    
    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(final int maxSize, final Duration maxTime, final Supplier<C> bufferSupplier) {
        return this.bufferTimeout(maxSize, maxTime, Schedulers.parallel(), bufferSupplier);
    }
    
    public final Flux<List<T>> bufferTimeout(final int maxSize, final Duration maxTime, final Scheduler timer) {
        return this.bufferTimeout(maxSize, maxTime, timer, listSupplier());
    }
    
    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(final int maxSize, final Duration maxTime, final Scheduler timer, final Supplier<C> bufferSupplier) {
        return onAssembly((Flux<C>)new FluxBufferTimeout((Flux<Object>)this, maxSize, maxTime.toNanos(), TimeUnit.NANOSECONDS, timer, (Supplier<Collection>)bufferSupplier, false));
    }
    
    public final Flux<List<T>> bufferTimeout(final int maxSize, final Duration maxTime, final boolean fairBackpressure) {
        return this.bufferTimeout(maxSize, maxTime, Schedulers.parallel(), listSupplier(), fairBackpressure);
    }
    
    public final Flux<List<T>> bufferTimeout(final int maxSize, final Duration maxTime, final Scheduler timer, final boolean fairBackpressure) {
        return this.bufferTimeout(maxSize, maxTime, timer, listSupplier(), fairBackpressure);
    }
    
    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(final int maxSize, final Duration maxTime, final Supplier<C> bufferSupplier, final boolean fairBackpressure) {
        return this.bufferTimeout(maxSize, maxTime, Schedulers.parallel(), bufferSupplier, fairBackpressure);
    }
    
    public final <C extends Collection<? super T>> Flux<C> bufferTimeout(final int maxSize, final Duration maxTime, final Scheduler timer, final Supplier<C> bufferSupplier, final boolean fairBackpressure) {
        return onAssembly((Flux<C>)new FluxBufferTimeout((Flux<Object>)this, maxSize, maxTime.toNanos(), TimeUnit.NANOSECONDS, timer, (Supplier<Collection>)bufferSupplier, fairBackpressure));
    }
    
    public final Flux<List<T>> bufferUntil(final Predicate<? super T> predicate) {
        return onAssembly((Flux<List<T>>)new FluxBufferPredicate(this, (Predicate<? super Object>)predicate, (Supplier<Collection>)listSupplier(), FluxBufferPredicate.Mode.UNTIL));
    }
    
    public final Flux<List<T>> bufferUntil(final Predicate<? super T> predicate, final boolean cutBefore) {
        return onAssembly((Flux<List<T>>)new FluxBufferPredicate(this, (Predicate<? super Object>)predicate, (Supplier<Collection>)listSupplier(), cutBefore ? FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE : FluxBufferPredicate.Mode.UNTIL));
    }
    
    public final Flux<List<T>> bufferUntilChanged() {
        return this.bufferUntilChanged((Function<? super T, ?>)identityFunction());
    }
    
    public final <V> Flux<List<T>> bufferUntilChanged(final Function<? super T, ? extends V> keySelector) {
        return this.bufferUntilChanged((Function<? super T, ?>)keySelector, equalPredicate());
    }
    
    public final <V> Flux<List<T>> bufferUntilChanged(final Function<? super T, ? extends V> keySelector, final BiPredicate<? super V, ? super V> keyComparator) {
        return defer(() -> this.bufferUntil(new FluxBufferPredicate.ChangedPredicate<Object, Object>(keySelector, keyComparator), true));
    }
    
    public final Flux<List<T>> bufferWhile(final Predicate<? super T> predicate) {
        return onAssembly((Flux<List<T>>)new FluxBufferPredicate(this, (Predicate<? super Object>)predicate, (Supplier<Collection>)listSupplier(), FluxBufferPredicate.Mode.WHILE));
    }
    
    public final <U, V> Flux<List<T>> bufferWhen(final Publisher<U> bucketOpening, final Function<? super U, ? extends Publisher<V>> closeSelector) {
        return this.bufferWhen(bucketOpening, (Function<? super U, ? extends Publisher<Object>>)closeSelector, listSupplier());
    }
    
    public final <U, V, C extends Collection<? super T>> Flux<C> bufferWhen(final Publisher<U> bucketOpening, final Function<? super U, ? extends Publisher<V>> closeSelector, final Supplier<C> bufferSupplier) {
        return onAssembly((Flux<C>)new FluxBufferWhen(this, (Publisher<Object>)bucketOpening, (Function<? super Object, ? extends Publisher<Object>>)closeSelector, (Supplier<Collection>)bufferSupplier, (Supplier<? extends Queue<Collection>>)Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }
    
    public final Flux<T> cache() {
        return this.cache(Integer.MAX_VALUE);
    }
    
    public final Flux<T> cache(final int history) {
        return this.replay(history).autoConnect();
    }
    
    public final Flux<T> cache(final Duration ttl) {
        return this.cache(ttl, Schedulers.parallel());
    }
    
    public final Flux<T> cache(final Duration ttl, final Scheduler timer) {
        return this.cache(Integer.MAX_VALUE, ttl, timer);
    }
    
    public final Flux<T> cache(final int history, final Duration ttl) {
        return this.cache(history, ttl, Schedulers.parallel());
    }
    
    public final Flux<T> cache(final int history, final Duration ttl, final Scheduler timer) {
        return this.replay(history, ttl, timer).autoConnect();
    }
    
    public final <E> Flux<E> cast(final Class<E> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        return this.map((Function<? super T, ? extends E>)clazz::cast);
    }
    
    public final Flux<T> cancelOn(final Scheduler scheduler) {
        return onAssembly(new FluxCancelOn((Flux<Object>)this, scheduler));
    }
    
    public final Flux<T> checkpoint() {
        return this.checkpoint(null, true);
    }
    
    public final Flux<T> checkpoint(final String description) {
        return this.checkpoint(Objects.requireNonNull(description), false);
    }
    
    public final Flux<T> checkpoint(@Nullable final String description, final boolean forceStackTrace) {
        FluxOnAssembly.AssemblySnapshot stacktrace;
        if (!forceStackTrace) {
            stacktrace = new FluxOnAssembly.CheckpointLightSnapshot(description);
        }
        else {
            stacktrace = new FluxOnAssembly.CheckpointHeavySnapshot(description, Traces.callSiteSupplierFactory.get());
        }
        return (Flux<T>)new FluxOnAssembly(this, stacktrace);
    }
    
    public final <E> Mono<E> collect(final Supplier<E> containerSupplier, final BiConsumer<E, ? super T> collector) {
        return Mono.onAssembly((Mono<E>)new MonoCollect(this, (Supplier<Object>)containerSupplier, (BiConsumer<? super Object, ? super Object>)collector));
    }
    
    public final <R, A> Mono<R> collect(final Collector<? super T, A, ? extends R> collector) {
        return Mono.onAssembly((Mono<R>)new MonoStreamCollector(this, (Collector<? super Object, Object, ?>)collector));
    }
    
    public final Mono<List<T>> collectList() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoCollectList(this));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable<T>)this;
            T v;
            try {
                v = scalarCallable.call();
            }
            catch (final Exception e) {
                return Mono.error(Exceptions.unwrap(e));
            }
            return Mono.onAssembly(new MonoCallable<List<T>>(() -> {
                final List<T> list = (List<T>)listSupplier().get();
                if (v != null) {
                    list.add((T)v);
                }
                return list;
            }));
        }
        final Callable<T> thiz = (Callable<T>)this;
        return Mono.onAssembly(new MonoCallable<List<T>>(() -> {
            final List<T> list2 = (List<T>)listSupplier().get();
            final T u = thiz.call();
            if (u != null) {
                list2.add(u);
            }
            return list2;
        }));
    }
    
    public final <K> Mono<Map<K, T>> collectMap(final Function<? super T, ? extends K> keyExtractor) {
        return this.collectMap(keyExtractor, (Function<? super T, ? extends T>)identityFunction());
    }
    
    public final <K, V> Mono<Map<K, V>> collectMap(final Function<? super T, ? extends K> keyExtractor, final Function<? super T, ? extends V> valueExtractor) {
        return this.collectMap(keyExtractor, valueExtractor, () -> new HashMap());
    }
    
    public final <K, V> Mono<Map<K, V>> collectMap(final Function<? super T, ? extends K> keyExtractor, final Function<? super T, ? extends V> valueExtractor, final Supplier<Map<K, V>> mapSupplier) {
        Objects.requireNonNull(keyExtractor, "Key extractor is null");
        Objects.requireNonNull(valueExtractor, "Value extractor is null");
        Objects.requireNonNull(mapSupplier, "Map supplier is null");
        return this.collect(mapSupplier, (m, d) -> m.put(keyExtractor.apply(d), valueExtractor.apply(d)));
    }
    
    public final <K> Mono<Map<K, Collection<T>>> collectMultimap(final Function<? super T, ? extends K> keyExtractor) {
        return this.collectMultimap(keyExtractor, (Function<? super T, ? extends T>)identityFunction());
    }
    
    public final <K, V> Mono<Map<K, Collection<V>>> collectMultimap(final Function<? super T, ? extends K> keyExtractor, final Function<? super T, ? extends V> valueExtractor) {
        return this.collectMultimap(keyExtractor, valueExtractor, () -> new HashMap());
    }
    
    public final <K, V> Mono<Map<K, Collection<V>>> collectMultimap(final Function<? super T, ? extends K> keyExtractor, final Function<? super T, ? extends V> valueExtractor, final Supplier<Map<K, Collection<V>>> mapSupplier) {
        Objects.requireNonNull(keyExtractor, "Key extractor is null");
        Objects.requireNonNull(valueExtractor, "Value extractor is null");
        Objects.requireNonNull(mapSupplier, "Map supplier is null");
        return this.collect(mapSupplier, (m, d) -> {
            final Object key = keyExtractor.apply(d);
            final Collection<Object> values = m.computeIfAbsent(key, k -> new ArrayList());
            values.add(valueExtractor.apply(d));
        });
    }
    
    public final Mono<List<T>> collectSortedList() {
        return this.collectSortedList(null);
    }
    
    public final Mono<List<T>> collectSortedList(@Nullable final Comparator<? super T> comparator) {
        return this.collectList().doOnNext(list -> list.sort(comparator));
    }
    
    public final <V> Flux<V> concatMap(final Function<? super T, ? extends Publisher<? extends V>> mapper) {
        return onAssembly((Flux<V>)new FluxConcatMapNoPrefetch(this, (Function<? super Object, ? extends Publisher<?>>)mapper, FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    public final <V> Flux<V> concatMap(final Function<? super T, ? extends Publisher<? extends V>> mapper, final int prefetch) {
        if (prefetch == 0) {
            return onAssembly((Flux<V>)new FluxConcatMapNoPrefetch(this, (Function<? super Object, ? extends Publisher<?>>)mapper, FluxConcatMap.ErrorMode.IMMEDIATE));
        }
        return onAssembly((Flux<V>)new FluxConcatMap(this, (Function<? super Object, ? extends Publisher<?>>)mapper, Queues.get(prefetch), prefetch, FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    public final <V> Flux<V> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends V>> mapper) {
        return this.concatMapDelayError(mapper, 0);
    }
    
    public final <V> Flux<V> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends V>> mapper, final int prefetch) {
        return this.concatMapDelayError(mapper, true, prefetch);
    }
    
    public final <V> Flux<V> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends V>> mapper, final boolean delayUntilEnd, final int prefetch) {
        final FluxConcatMap.ErrorMode errorMode = delayUntilEnd ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.BOUNDARY;
        if (prefetch == 0) {
            return onAssembly((Flux<V>)new FluxConcatMapNoPrefetch(this, (Function<? super Object, ? extends Publisher<?>>)mapper, errorMode));
        }
        return onAssembly((Flux<V>)new FluxConcatMap(this, (Function<? super Object, ? extends Publisher<?>>)mapper, Queues.get(prefetch), prefetch, errorMode));
    }
    
    public final <R> Flux<R> concatMapIterable(final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        return this.concatMapIterable(mapper, Queues.XS_BUFFER_SIZE);
    }
    
    public final <R> Flux<R> concatMapIterable(final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
        return onAssembly((Flux<R>)new FluxFlattenIterable(this, (Function<? super Object, ? extends Iterable<?>>)mapper, prefetch, Queues.get(prefetch)));
    }
    
    public final Flux<T> concatWith(final Publisher<? extends T> other) {
        if (this instanceof FluxConcatArray) {
            final FluxConcatArray<T> fluxConcatArray = (FluxConcatArray<T>)this;
            return fluxConcatArray.concatAdditionalSourceLast(other);
        }
        return concat(this, other);
    }
    
    public final Flux<T> contextCapture() {
        if (!ContextPropagationSupport.isContextPropagationAvailable()) {
            return this;
        }
        if (ContextPropagationSupport.propagateContextToThreadLocals) {
            return onAssembly(new FluxContextWriteRestoringThreadLocals(this, ContextPropagation.contextCapture()));
        }
        return onAssembly(new FluxContextWrite(this, ContextPropagation.contextCapture()));
    }
    
    public final Flux<T> contextWrite(final ContextView contextToAppend) {
        return this.contextWrite(c -> c.putAll(contextToAppend));
    }
    
    public final Flux<T> contextWrite(final Function<Context, Context> contextModifier) {
        if (ContextPropagationSupport.shouldPropagateContextToThreadLocals()) {
            return onAssembly(new FluxContextWriteRestoringThreadLocals(this, contextModifier));
        }
        return onAssembly(new FluxContextWrite(this, contextModifier));
    }
    
    public final Mono<Long> count() {
        return Mono.onAssembly(new MonoCount(this));
    }
    
    public final Flux<T> defaultIfEmpty(final T defaultV) {
        return onAssembly(new FluxDefaultIfEmpty(this, defaultV));
    }
    
    public final Flux<T> delayElements(final Duration delay) {
        return this.delayElements(delay, Schedulers.parallel());
    }
    
    public final Flux<T> delayElements(final Duration delay, final Scheduler timer) {
        return this.delayUntil(d -> Mono.delay(delay, timer));
    }
    
    public final Flux<T> delaySequence(final Duration delay) {
        return this.delaySequence(delay, Schedulers.parallel());
    }
    
    public final Flux<T> delaySequence(final Duration delay, final Scheduler timer) {
        return onAssembly(new FluxDelaySequence((Flux<Object>)this, delay, timer));
    }
    
    public final Flux<T> delayUntil(final Function<? super T, ? extends Publisher<?>> triggerProvider) {
        return this.concatMap(v -> Mono.just(v).delayUntil(triggerProvider));
    }
    
    public final Flux<T> delaySubscription(final Duration delay) {
        return this.delaySubscription(delay, Schedulers.parallel());
    }
    
    public final Flux<T> delaySubscription(final Duration delay, final Scheduler timer) {
        return this.delaySubscription(Mono.delay(delay, timer));
    }
    
    public final <U> Flux<T> delaySubscription(final Publisher<U> subscriptionDelay) {
        return onAssembly((Flux<T>)new FluxDelaySubscription(this, (Publisher<Object>)subscriptionDelay));
    }
    
    public final <X> Flux<X> dematerialize() {
        final Flux<Signal<X>> thiz = (Flux<Signal<X>>)this;
        return onAssembly(new FluxDematerialize((Flux<Signal<Object>>)thiz));
    }
    
    public final Flux<T> distinct() {
        return this.distinct((Function<? super T, ?>)identityFunction());
    }
    
    public final <V> Flux<T> distinct(final Function<? super T, ? extends V> keySelector) {
        return this.distinct((Function<? super T, ?>)keySelector, hashSetSupplier());
    }
    
    public final <V, C extends Collection<? super V>> Flux<T> distinct(final Function<? super T, ? extends V> keySelector, final Supplier<C> distinctCollectionSupplier) {
        return this.distinct(keySelector, distinctCollectionSupplier, Collection::add, Collection::clear);
    }
    
    public final <V, C> Flux<T> distinct(final Function<? super T, ? extends V> keySelector, final Supplier<C> distinctStoreSupplier, final BiPredicate<C, V> distinctPredicate, final Consumer<C> cleanup) {
        if (this instanceof Fuseable) {
            return onAssembly((Flux<T>)new FluxDistinctFuseable(this, (Function<? super Object, ?>)keySelector, (Supplier<Object>)distinctStoreSupplier, (BiPredicate<Object, Object>)distinctPredicate, (Consumer<Object>)cleanup));
        }
        return onAssembly((Flux<T>)new FluxDistinct(this, (Function<? super Object, ?>)keySelector, (Supplier<Object>)distinctStoreSupplier, (BiPredicate<Object, Object>)distinctPredicate, (Consumer<Object>)cleanup));
    }
    
    public final Flux<T> distinctUntilChanged() {
        return this.distinctUntilChanged((Function<? super T, ?>)identityFunction());
    }
    
    public final <V> Flux<T> distinctUntilChanged(final Function<? super T, ? extends V> keySelector) {
        return this.distinctUntilChanged((Function<? super T, ?>)keySelector, equalPredicate());
    }
    
    public final <V> Flux<T> distinctUntilChanged(final Function<? super T, ? extends V> keySelector, final BiPredicate<? super V, ? super V> keyComparator) {
        return onAssembly((Flux<T>)new FluxDistinctUntilChanged(this, (Function<? super Object, Object>)keySelector, (BiPredicate<? super Object, ? super Object>)keyComparator));
    }
    
    public final Flux<T> doAfterTerminate(final Runnable afterTerminate) {
        Objects.requireNonNull(afterTerminate, "afterTerminate");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, afterTerminate, (LongConsumer)null, (Runnable)null);
    }
    
    public final Flux<T> doOnCancel(final Runnable onCancel) {
        Objects.requireNonNull(onCancel, "onCancel");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (LongConsumer)null, onCancel);
    }
    
    public final Flux<T> doOnComplete(final Runnable onComplete) {
        Objects.requireNonNull(onComplete, "onComplete");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, onComplete, (Runnable)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final <R> Flux<T> doOnDiscard(final Class<R> type, final Consumer<? super R> discardHook) {
        return this.contextWrite(Operators.discardLocalAdapter(type, discardHook));
    }
    
    public final Flux<T> doOnEach(final Consumer<? super Signal<T>> signalConsumer) {
        if (this instanceof Fuseable) {
            return onAssembly(new FluxDoOnEachFuseable(this, (Consumer<? super Signal<Object>>)signalConsumer));
        }
        return onAssembly(new FluxDoOnEach(this, (Consumer<? super Signal<Object>>)signalConsumer));
    }
    
    public final Flux<T> doOnError(final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, onError, (Runnable)null, (Runnable)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final <E extends Throwable> Flux<T> doOnError(final Class<E> exceptionType, final Consumer<? super E> onError) {
        Objects.requireNonNull(exceptionType, "type");
        final Consumer<Throwable> handler = (Consumer<Throwable>)onError;
        return this.doOnError(exceptionType::isInstance, handler);
    }
    
    public final Flux<T> doOnError(final Predicate<? super Throwable> predicate, final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(predicate, "predicate");
        return this.doOnError(t -> {
            if (predicate.test(t)) {
                onError.accept(t);
            }
        });
    }
    
    public final Flux<T> doOnNext(final Consumer<? super T> onNext) {
        Objects.requireNonNull(onNext, "onNext");
        return doOnSignal(this, (Consumer<? super Subscription>)null, onNext, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final Flux<T> doOnRequest(final LongConsumer consumer) {
        Objects.requireNonNull(consumer, "consumer");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, consumer, (Runnable)null);
    }
    
    public final Flux<T> doOnSubscribe(final Consumer<? super Subscription> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe");
        return doOnSignal(this, onSubscribe, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final Flux<T> doOnTerminate(final Runnable onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, e -> onTerminate.run(), onTerminate, (Runnable)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final Flux<T> doFirst(final Runnable onFirst) {
        Objects.requireNonNull(onFirst, "onFirst");
        if (this instanceof Fuseable) {
            return onAssembly(new FluxDoFirstFuseable(this, onFirst));
        }
        return onAssembly(new FluxDoFirst(this, onFirst));
    }
    
    public final Flux<T> doFinally(final Consumer<SignalType> onFinally) {
        Objects.requireNonNull(onFinally, "onFinally");
        return onAssembly(new FluxDoFinally(this, onFinally));
    }
    
    public final Flux<Tuple2<Long, T>> elapsed() {
        return this.elapsed(Schedulers.parallel());
    }
    
    public final Flux<Tuple2<Long, T>> elapsed(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return onAssembly(new FluxElapsed((Flux<Object>)this, scheduler));
    }
    
    public final Mono<T> elementAt(final int index) {
        return Mono.onAssembly(new MonoElementAt(this, index));
    }
    
    public final Mono<T> elementAt(final int index, final T defaultValue) {
        return Mono.onAssembly(new MonoElementAt(this, index, defaultValue));
    }
    
    public final Flux<T> expandDeep(final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
        return onAssembly(new FluxExpand((Flux<Object>)this, (Function<? super Object, ? extends Publisher<?>>)expander, false, capacityHint));
    }
    
    public final Flux<T> expandDeep(final Function<? super T, ? extends Publisher<? extends T>> expander) {
        return this.expandDeep(expander, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> expand(final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
        return onAssembly(new FluxExpand((Flux<Object>)this, (Function<? super Object, ? extends Publisher<?>>)expander, true, capacityHint));
    }
    
    public final Flux<T> expand(final Function<? super T, ? extends Publisher<? extends T>> expander) {
        return this.expand(expander, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> filter(final Predicate<? super T> p) {
        if (this instanceof Fuseable) {
            return onAssembly(new FluxFilterFuseable(this, (Predicate<? super Object>)p));
        }
        return onAssembly(new FluxFilter(this, (Predicate<? super Object>)p));
    }
    
    public final Flux<T> filterWhen(final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate) {
        return this.filterWhen(asyncPredicate, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> filterWhen(final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate, final int bufferSize) {
        return onAssembly(new FluxFilterWhen((Flux<Object>)this, (Function<? super Object, ? extends Publisher<Boolean>>)asyncPredicate, bufferSize));
    }
    
    public final <R> Flux<R> flatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.flatMap(mapper, Queues.SMALL_BUFFER_SIZE, Queues.XS_BUFFER_SIZE);
    }
    
    public final <V> Flux<V> flatMap(final Function<? super T, ? extends Publisher<? extends V>> mapper, final int concurrency) {
        return this.flatMap(mapper, concurrency, Queues.XS_BUFFER_SIZE);
    }
    
    public final <V> Flux<V> flatMap(final Function<? super T, ? extends Publisher<? extends V>> mapper, final int concurrency, final int prefetch) {
        return this.flatMap(mapper, false, concurrency, prefetch);
    }
    
    public final <V> Flux<V> flatMapDelayError(final Function<? super T, ? extends Publisher<? extends V>> mapper, final int concurrency, final int prefetch) {
        return this.flatMap(mapper, true, concurrency, prefetch);
    }
    
    public final <R> Flux<R> flatMap(@Nullable final Function<? super T, ? extends Publisher<? extends R>> mapperOnNext, @Nullable final Function<? super Throwable, ? extends Publisher<? extends R>> mapperOnError, @Nullable final Supplier<? extends Publisher<? extends R>> mapperOnComplete) {
        return onAssembly((Flux<R>)new FluxFlatMap(new FluxMapSignal<Object, Object>(this, mapperOnNext, mapperOnError, mapperOnComplete), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), false, Queues.XS_BUFFER_SIZE, Queues.xs(), Queues.XS_BUFFER_SIZE, Queues.xs()));
    }
    
    public final <R> Flux<R> flatMapIterable(final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        return this.flatMapIterable(mapper, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> Flux<R> flatMapIterable(final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
        return onAssembly((Flux<R>)new FluxFlattenIterable(this, (Function<? super Object, ? extends Iterable<?>>)mapper, prefetch, Queues.get(prefetch)));
    }
    
    public final <R> Flux<R> flatMapSequential(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.flatMapSequential(mapper, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> Flux<R> flatMapSequential(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency) {
        return this.flatMapSequential(mapper, maxConcurrency, Queues.XS_BUFFER_SIZE);
    }
    
    public final <R> Flux<R> flatMapSequential(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch) {
        return this.flatMapSequential(mapper, false, maxConcurrency, prefetch);
    }
    
    public final <R> Flux<R> flatMapSequentialDelayError(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch) {
        return this.flatMapSequential(mapper, true, maxConcurrency, prefetch);
    }
    
    public int getPrefetch() {
        return -1;
    }
    
    public final <K> Flux<GroupedFlux<K, T>> groupBy(final Function<? super T, ? extends K> keyMapper) {
        return this.groupBy(keyMapper, (Function<? super T, ? extends T>)identityFunction());
    }
    
    public final <K> Flux<GroupedFlux<K, T>> groupBy(final Function<? super T, ? extends K> keyMapper, final int prefetch) {
        return this.groupBy(keyMapper, (Function<? super T, ? extends T>)identityFunction(), prefetch);
    }
    
    public final <K, V> Flux<GroupedFlux<K, V>> groupBy(final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper) {
        return this.groupBy(keyMapper, valueMapper, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <K, V> Flux<GroupedFlux<K, V>> groupBy(final Function<? super T, ? extends K> keyMapper, final Function<? super T, ? extends V> valueMapper, final int prefetch) {
        return onAssembly((Flux<GroupedFlux<K, V>>)new FluxGroupBy(this, (Function<? super Object, ?>)keyMapper, (Function<? super Object, ?>)valueMapper, (Supplier<? extends Queue<GroupedFlux<Object, Object>>>)Queues.unbounded(prefetch), Queues.unbounded(prefetch), prefetch));
    }
    
    public final <TRight, TLeftEnd, TRightEnd, R> Flux<R> groupJoin(final Publisher<? extends TRight> other, final Function<? super T, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super T, ? super Flux<TRight>, ? extends R> resultSelector) {
        return onAssembly((Flux<R>)new FluxGroupJoin((Flux<Object>)this, other, (Function<? super Object, ? extends Publisher<Object>>)leftEnd, (Function<? super Object, ? extends Publisher<Object>>)rightEnd, (BiFunction<? super Object, ? super Flux<Object>, ?>)resultSelector, Queues.unbounded(Queues.XS_BUFFER_SIZE), Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }
    
    public final <R> Flux<R> handle(final BiConsumer<? super T, SynchronousSink<R>> handler) {
        if (this instanceof Fuseable) {
            return onAssembly((Flux<R>)new FluxHandleFuseable(this, (BiConsumer<? super Object, SynchronousSink<Object>>)handler));
        }
        return onAssembly((Flux<R>)new FluxHandle(this, (BiConsumer<? super Object, SynchronousSink<Object>>)handler));
    }
    
    public final Mono<Boolean> hasElement(final T value) {
        Objects.requireNonNull(value, "value");
        return this.any(t -> Objects.equals(value, t));
    }
    
    public final Mono<Boolean> hasElements() {
        return Mono.onAssembly(new MonoHasElements(this));
    }
    
    public Flux<T> hide() {
        return (Flux<T>)new FluxHide(this);
    }
    
    public final Flux<Tuple2<Long, T>> index() {
        return this.index((BiFunction<? super Long, ? super T, ? extends Tuple2<Long, T>>)tuple2Function());
    }
    
    public final <I> Flux<I> index(final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
        if (this instanceof Fuseable) {
            return onAssembly((Flux<I>)new FluxIndexFuseable((Flux<Object>)this, (BiFunction<? super Long, ? super Object, ?>)indexMapper));
        }
        return onAssembly((Flux<I>)new FluxIndex((Flux<Object>)this, (BiFunction<? super Long, ? super Object, ?>)indexMapper));
    }
    
    public final Mono<T> ignoreElements() {
        return Mono.onAssembly(new MonoIgnoreElements(this));
    }
    
    public final <TRight, TLeftEnd, TRightEnd, R> Flux<R> join(final Publisher<? extends TRight> other, final Function<? super T, ? extends Publisher<TLeftEnd>> leftEnd, final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, final BiFunction<? super T, ? super TRight, ? extends R> resultSelector) {
        return onAssembly((Flux<R>)new FluxJoin((Flux<Object>)this, other, (Function<? super Object, ? extends Publisher<Object>>)leftEnd, (Function<? super Object, ? extends Publisher<Object>>)rightEnd, (BiFunction<? super Object, ? super Object, ?>)resultSelector));
    }
    
    public final Mono<T> last() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoTakeLastOne(this));
        }
        final Callable<T> thiz = (Callable<T>)this;
        final Mono<T> callableMono = wrapToMono(thiz);
        if (callableMono == Mono.empty()) {
            return Mono.onAssembly(new MonoError<T>(new NoSuchElementException("Flux#last() didn't observe any onNext signal from Callable flux")));
        }
        return Mono.onAssembly(callableMono);
    }
    
    public final Mono<T> last(final T defaultValue) {
        if (this instanceof Callable) {
            final Callable<T> thiz = (Callable<T>)this;
            if (thiz instanceof Fuseable.ScalarCallable) {
                final Fuseable.ScalarCallable<T> c = (Fuseable.ScalarCallable)thiz;
                T v;
                try {
                    v = c.call();
                }
                catch (final Exception e) {
                    return Mono.error(Exceptions.unwrap(e));
                }
                if (v == null) {
                    return Mono.just(defaultValue);
                }
                return Mono.just(v);
            }
            else {
                Mono.onAssembly(new MonoCallable<Object>(thiz));
            }
        }
        return Mono.onAssembly(new MonoTakeLastOne(this, defaultValue));
    }
    
    public final Flux<T> limitRate(final int prefetchRate) {
        return onAssembly(this.publishOn(Schedulers.immediate(), prefetchRate));
    }
    
    public final Flux<T> limitRate(final int highTide, final int lowTide) {
        return onAssembly(this.publishOn(Schedulers.immediate(), true, highTide, lowTide));
    }
    
    @Deprecated
    public final Flux<T> limitRequest(final long n) {
        return this.take(n, true);
    }
    
    public final Flux<T> log() {
        return this.log(null, Level.INFO, new SignalType[0]);
    }
    
    public final Flux<T> log(final String category) {
        return this.log(category, Level.INFO, new SignalType[0]);
    }
    
    public final Flux<T> log(@Nullable final String category, final Level level, final SignalType... options) {
        return this.log(category, level, false, options);
    }
    
    public final Flux<T> log(@Nullable final String category, final Level level, final boolean showOperatorLine, final SignalType... options) {
        final SignalLogger<T> log = new SignalLogger<T>(this, category, level, showOperatorLine, options);
        if (this instanceof Fuseable) {
            return onAssembly(new FluxLogFuseable(this, (SignalPeek<Object>)log));
        }
        return onAssembly(new FluxLog(this, (SignalPeek<Object>)log));
    }
    
    public final Flux<T> log(final Logger logger) {
        return this.log(logger, Level.INFO, false, new SignalType[0]);
    }
    
    public final Flux<T> log(final Logger logger, final Level level, final boolean showOperatorLine, final SignalType... options) {
        final SignalLogger<T> log = new SignalLogger<T>((CorePublisher<T>)this, "IGNORED", level, showOperatorLine, s -> logger, options);
        if (this instanceof Fuseable) {
            return onAssembly(new FluxLogFuseable(this, (SignalPeek<Object>)log));
        }
        return onAssembly(new FluxLog(this, (SignalPeek<Object>)log));
    }
    
    public final <V> Flux<V> map(final Function<? super T, ? extends V> mapper) {
        if (this instanceof Fuseable) {
            return onAssembly((Flux<V>)new FluxMapFuseable(this, (Function<? super Object, ?>)mapper));
        }
        return onAssembly((Flux<V>)new FluxMap(this, (Function<? super Object, ?>)mapper));
    }
    
    public final <V> Flux<V> mapNotNull(final Function<? super T, ? extends V> mapper) {
        return this.handle((t, sink) -> {
            final Object v = mapper.apply(t);
            if (v != null) {
                sink.next(v);
            }
        });
    }
    
    public final Flux<Signal<T>> materialize() {
        return onAssembly(new FluxMaterialize((Flux<Object>)this));
    }
    
    @Deprecated
    public final Flux<T> mergeOrderedWith(final Publisher<? extends T> other, final Comparator<? super T> otherComparator) {
        if (this instanceof FluxMergeComparing) {
            final FluxMergeComparing<T> fluxMerge = (FluxMergeComparing<T>)this;
            return fluxMerge.mergeAdditionalSource(other, otherComparator);
        }
        return mergeOrdered(otherComparator, this, other);
    }
    
    public final Flux<T> mergeComparingWith(final Publisher<? extends T> other, final Comparator<? super T> otherComparator) {
        if (this instanceof FluxMergeComparing) {
            final FluxMergeComparing<T> fluxMerge = (FluxMergeComparing<T>)this;
            return fluxMerge.mergeAdditionalSource(other, otherComparator);
        }
        return mergeComparing(otherComparator, this, other);
    }
    
    public final Flux<T> mergeWith(final Publisher<? extends T> other) {
        if (this instanceof FluxMerge) {
            final FluxMerge<T> fluxMerge = (FluxMerge<T>)this;
            return fluxMerge.mergeAdditionalSource(other, Queues::get);
        }
        return merge(this, other);
    }
    
    @Deprecated
    public final Flux<T> metrics() {
        if (!Metrics.isInstrumentationAvailable()) {
            return this;
        }
        if (this instanceof Fuseable) {
            return onAssembly(new FluxMetricsFuseable(this));
        }
        return onAssembly(new FluxMetrics(this));
    }
    
    public final Flux<T> name(final String name) {
        return FluxName.createOrAppend(this, name);
    }
    
    public final Mono<T> next() {
        if (this instanceof Callable) {
            final Callable<T> m = (Callable<T>)this;
            return Mono.onAssembly((Mono<T>)wrapToMono((Callable<T>)m));
        }
        return Mono.onAssembly(new MonoNext(this));
    }
    
    public final <U> Flux<U> ofType(final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        return this.filter(o -> clazz.isAssignableFrom(o.getClass())).cast(clazz);
    }
    
    public final Flux<T> onBackpressureBuffer() {
        return onAssembly(new FluxOnBackpressureBuffer(this, Queues.SMALL_BUFFER_SIZE, true, null));
    }
    
    public final Flux<T> onBackpressureBuffer(final int maxSize) {
        return onAssembly(new FluxOnBackpressureBuffer(this, maxSize, false, null));
    }
    
    public final Flux<T> onBackpressureBuffer(final int maxSize, final Consumer<? super T> onOverflow) {
        Objects.requireNonNull(onOverflow, "onOverflow");
        return onAssembly(new FluxOnBackpressureBuffer(this, maxSize, false, (Consumer<? super Object>)onOverflow));
    }
    
    public final Flux<T> onBackpressureBuffer(final int maxSize, final BufferOverflowStrategy bufferOverflowStrategy) {
        Objects.requireNonNull(bufferOverflowStrategy, "bufferOverflowStrategy");
        return onAssembly(new FluxOnBackpressureBufferStrategy(this, maxSize, null, bufferOverflowStrategy));
    }
    
    public final Flux<T> onBackpressureBuffer(final int maxSize, final Consumer<? super T> onBufferOverflow, final BufferOverflowStrategy bufferOverflowStrategy) {
        Objects.requireNonNull(onBufferOverflow, "onBufferOverflow");
        Objects.requireNonNull(bufferOverflowStrategy, "bufferOverflowStrategy");
        return onAssembly(new FluxOnBackpressureBufferStrategy(this, maxSize, (Consumer<? super Object>)onBufferOverflow, bufferOverflowStrategy));
    }
    
    public final Flux<T> onBackpressureBuffer(final Duration ttl, final int maxSize, final Consumer<? super T> onBufferEviction) {
        return this.onBackpressureBuffer(ttl, maxSize, onBufferEviction, Schedulers.parallel());
    }
    
    public final Flux<T> onBackpressureBuffer(final Duration ttl, final int maxSize, final Consumer<? super T> onBufferEviction, final Scheduler scheduler) {
        Objects.requireNonNull(ttl, "ttl");
        Objects.requireNonNull(onBufferEviction, "onBufferEviction");
        return onAssembly(new FluxOnBackpressureBufferTimeout(this, ttl, scheduler, maxSize, (Consumer<? super Object>)onBufferEviction));
    }
    
    public final Flux<T> onBackpressureDrop() {
        return onAssembly(new FluxOnBackpressureDrop(this));
    }
    
    public final Flux<T> onBackpressureDrop(final Consumer<? super T> onDropped) {
        return onAssembly(new FluxOnBackpressureDrop(this, (Consumer<? super Object>)onDropped));
    }
    
    public final Flux<T> onBackpressureError() {
        return this.onBackpressureDrop(t -> {
            throw Exceptions.failWithOverflow();
        });
    }
    
    public final Flux<T> onBackpressureLatest() {
        return onAssembly(new FluxOnBackpressureLatest(this));
    }
    
    public final Flux<T> onErrorComplete() {
        return onAssembly(new FluxOnErrorReturn(this, null, null));
    }
    
    public final Flux<T> onErrorComplete(final Class<? extends Throwable> type) {
        Objects.requireNonNull(type, "type must not be null");
        return this.onErrorComplete(type::isInstance);
    }
    
    public final Flux<T> onErrorComplete(final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        return onAssembly(new FluxOnErrorReturn(this, predicate, null));
    }
    
    public final Flux<T> onErrorContinue(final BiConsumer<Throwable, Object> errorConsumer) {
        final BiConsumer<Throwable, Object> genericConsumer = errorConsumer;
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.resume(genericConsumer)));
    }
    
    public final <E extends Throwable> Flux<T> onErrorContinue(final Class<E> type, final BiConsumer<Throwable, Object> errorConsumer) {
        return this.onErrorContinue(type::isInstance, errorConsumer);
    }
    
    public final <E extends Throwable> Flux<T> onErrorContinue(final Predicate<E> errorPredicate, final BiConsumer<Throwable, Object> errorConsumer) {
        final Predicate<Throwable> genericPredicate = (Predicate<Throwable>)errorPredicate;
        final BiConsumer<Throwable, Object> genericErrorConsumer = errorConsumer;
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.resumeIf(genericPredicate, genericErrorConsumer)));
    }
    
    public final Flux<T> onErrorStop() {
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.stop()));
    }
    
    public final Flux<T> onErrorMap(final Function<? super Throwable, ? extends Throwable> mapper) {
        return this.onErrorResume(e -> Mono.error(mapper.apply(e)));
    }
    
    public final <E extends Throwable> Flux<T> onErrorMap(final Class<E> type, final Function<? super E, ? extends Throwable> mapper) {
        final Function<Throwable, Throwable> handler = (Function<Throwable, Throwable>)mapper;
        return this.onErrorMap(type::isInstance, handler);
    }
    
    public final Flux<T> onErrorMap(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Throwable> mapper) {
        return this.onErrorResume(predicate, e -> Mono.error(mapper.apply(e)));
    }
    
    public final Flux<T> onErrorResume(final Function<? super Throwable, ? extends Publisher<? extends T>> fallback) {
        return onAssembly(new FluxOnErrorResume(this, fallback));
    }
    
    public final <E extends Throwable> Flux<T> onErrorResume(final Class<E> type, final Function<? super E, ? extends Publisher<? extends T>> fallback) {
        Objects.requireNonNull(type, "type");
        final Function<? super Throwable, Publisher<? extends T>> handler = (Function<? super Throwable, Publisher<? extends T>>)fallback;
        return this.onErrorResume(type::isInstance, handler);
    }
    
    public final Flux<T> onErrorResume(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Publisher<? extends T>> fallback) {
        Objects.requireNonNull(predicate, "predicate");
        return this.onErrorResume(e -> predicate.test(e) ? fallback.apply(e) : error(e));
    }
    
    public final Flux<T> onErrorReturn(final T fallbackValue) {
        Objects.requireNonNull(fallbackValue, "fallbackValue must not be null");
        return onAssembly(new FluxOnErrorReturn(this, null, fallbackValue));
    }
    
    public final <E extends Throwable> Flux<T> onErrorReturn(final Class<E> type, final T fallbackValue) {
        Objects.requireNonNull(type, "type must not be null");
        return this.onErrorReturn(type::isInstance, fallbackValue);
    }
    
    public final Flux<T> onErrorReturn(final Predicate<? super Throwable> predicate, final T fallbackValue) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        Objects.requireNonNull(fallbackValue, "fallbackValue must not be null");
        return onAssembly(new FluxOnErrorReturn(this, predicate, fallbackValue));
    }
    
    public final Flux<T> onTerminateDetach() {
        return (Flux<T>)new FluxDetach(this);
    }
    
    public final Flux<T> or(final Publisher<? extends T> other) {
        if (this instanceof FluxFirstWithSignal) {
            final FluxFirstWithSignal<T> orPublisher = (FluxFirstWithSignal<T>)this;
            final FluxFirstWithSignal<T> result = orPublisher.orAdditionalSource(other);
            if (result != null) {
                return result;
            }
        }
        return firstWithSignal(this, other);
    }
    
    public final ParallelFlux<T> parallel() {
        return this.parallel(Schedulers.DEFAULT_POOL_SIZE);
    }
    
    public final ParallelFlux<T> parallel(final int parallelism) {
        return this.parallel(parallelism, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final ParallelFlux<T> parallel(final int parallelism, final int prefetch) {
        return ParallelFlux.from((Publisher<? extends T>)this, parallelism, prefetch, Queues.get(prefetch));
    }
    
    public final ConnectableFlux<T> publish() {
        return this.publish(Queues.SMALL_BUFFER_SIZE);
    }
    
    public final ConnectableFlux<T> publish(final int prefetch) {
        return onAssembly(new FluxPublish<T>((Flux<? extends T>)this, prefetch, (Supplier<? extends Queue<T>>)Queues.get(prefetch), true));
    }
    
    public final <R> Flux<R> publish(final Function<? super Flux<T>, ? extends Publisher<? extends R>> transform) {
        return this.publish(transform, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> Flux<R> publish(final Function<? super Flux<T>, ? extends Publisher<? extends R>> transform, final int prefetch) {
        return onAssembly((Flux<R>)new FluxPublishMulticast(this, (Function<? super Flux<Object>, ? extends Publisher<?>>)transform, prefetch, Queues.get(prefetch)));
    }
    
    @Deprecated
    public final Mono<T> publishNext() {
        return this.shareNext();
    }
    
    public final Flux<T> publishOn(final Scheduler scheduler) {
        return this.publishOn(scheduler, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> publishOn(final Scheduler scheduler, final int prefetch) {
        return this.publishOn(scheduler, true, prefetch);
    }
    
    public final Flux<T> publishOn(final Scheduler scheduler, final boolean delayError, final int prefetch) {
        return this.publishOn(scheduler, delayError, prefetch, prefetch);
    }
    
    final Flux<T> publishOn(final Scheduler scheduler, final boolean delayError, final int prefetch, final int lowTide) {
        if (this instanceof Callable) {
            if (this instanceof Fuseable.ScalarCallable) {
                final Fuseable.ScalarCallable<T> s = (Fuseable.ScalarCallable<T>)this;
                try {
                    return onAssembly(new FluxSubscribeOnValue<T>(s.call(), scheduler));
                }
                catch (final Exception ex) {}
            }
            final Callable<T> c = (Callable<T>)this;
            return onAssembly(new FluxSubscribeOnCallable<T>((Callable<? extends T>)c, scheduler));
        }
        return onAssembly(new FluxPublishOn(this, scheduler, delayError, prefetch, lowTide, Queues.get(prefetch)));
    }
    
    public final Mono<T> reduce(final BiFunction<T, T, T> aggregator) {
        if (this instanceof Callable) {
            final Callable<T> thiz = (Callable<T>)this;
            return Mono.onAssembly((Mono<T>)wrapToMono((Callable<T>)thiz));
        }
        return Mono.onAssembly(new MonoReduce(this, (BiFunction<Object, Object, Object>)aggregator));
    }
    
    public final <A> Mono<A> reduce(final A initial, final BiFunction<A, ? super T, A> accumulator) {
        return this.reduceWith(() -> initial, accumulator);
    }
    
    public final <A> Mono<A> reduceWith(final Supplier<A> initial, final BiFunction<A, ? super T, A> accumulator) {
        return Mono.onAssembly((Mono<A>)new MonoReduceSeed(this, (Supplier<Object>)initial, (BiFunction<Object, ? super Object, Object>)accumulator));
    }
    
    public final Flux<T> repeat() {
        return this.repeat(Flux.ALWAYS_BOOLEAN_SUPPLIER);
    }
    
    public final Flux<T> repeat(final BooleanSupplier predicate) {
        return onAssembly(new FluxRepeatPredicate(this, predicate));
    }
    
    public final Flux<T> repeat(final long numRepeat) {
        if (numRepeat == 0L) {
            return this;
        }
        return onAssembly(new FluxRepeat(this, numRepeat));
    }
    
    public final Flux<T> repeat(final long numRepeat, final BooleanSupplier predicate) {
        if (numRepeat < 0L) {
            throw new IllegalArgumentException("numRepeat >= 0 required");
        }
        if (numRepeat == 0L) {
            return this;
        }
        return defer(() -> this.repeat(countingBooleanSupplier(predicate, numRepeat)));
    }
    
    public final Flux<T> repeatWhen(final Function<Flux<Long>, ? extends Publisher<?>> repeatFactory) {
        return onAssembly(new FluxRepeatWhen(this, repeatFactory));
    }
    
    public final ConnectableFlux<T> replay() {
        return this.replay(Integer.MAX_VALUE);
    }
    
    public final ConnectableFlux<T> replay(final int history) {
        if (history == 0) {
            return onAssembly(new FluxPublish<T>((Flux<? extends T>)this, Queues.SMALL_BUFFER_SIZE, (Supplier<? extends Queue<T>>)Queues.get(Queues.SMALL_BUFFER_SIZE), false));
        }
        return onAssembly(new FluxReplay<T>(this, history, 0L, null));
    }
    
    public final ConnectableFlux<T> replay(final Duration ttl) {
        return this.replay(Integer.MAX_VALUE, ttl);
    }
    
    public final ConnectableFlux<T> replay(final int history, final Duration ttl) {
        return this.replay(history, ttl, Schedulers.parallel());
    }
    
    public final ConnectableFlux<T> replay(final Duration ttl, final Scheduler timer) {
        return this.replay(Integer.MAX_VALUE, ttl, timer);
    }
    
    public final ConnectableFlux<T> replay(final int history, final Duration ttl, final Scheduler timer) {
        Objects.requireNonNull(timer, "timer");
        if (history == 0) {
            return onAssembly(new FluxPublish<T>((Flux<? extends T>)this, Queues.SMALL_BUFFER_SIZE, (Supplier<? extends Queue<T>>)Queues.get(Queues.SMALL_BUFFER_SIZE), true));
        }
        return onAssembly(new FluxReplay<T>(this, history, ttl.toNanos(), timer));
    }
    
    public final Flux<T> retry() {
        return this.retry(Long.MAX_VALUE);
    }
    
    public final Flux<T> retry(final long numRetries) {
        return onAssembly(new FluxRetry(this, numRetries));
    }
    
    public final Flux<T> retryWhen(final Retry retrySpec) {
        return onAssembly(new FluxRetryWhen(this, retrySpec));
    }
    
    public final Flux<T> sample(final Duration timespan) {
        return this.sample(interval(timespan));
    }
    
    public final <U> Flux<T> sample(final Publisher<U> sampler) {
        return onAssembly((Flux<T>)new FluxSample(this, (Publisher<Object>)sampler));
    }
    
    public final Flux<T> sampleFirst(final Duration timespan) {
        return this.sampleFirst(t -> Mono.delay(timespan));
    }
    
    public final <U> Flux<T> sampleFirst(final Function<? super T, ? extends Publisher<U>> samplerFactory) {
        return onAssembly((Flux<T>)new FluxSampleFirst(this, (Function<? super Object, ? extends Publisher<Object>>)samplerFactory));
    }
    
    public final <U> Flux<T> sampleTimeout(final Function<? super T, ? extends Publisher<U>> throttlerFactory) {
        return this.sampleTimeout((Function<? super T, ? extends Publisher<Object>>)throttlerFactory, Queues.XS_BUFFER_SIZE);
    }
    
    public final <U> Flux<T> sampleTimeout(final Function<? super T, ? extends Publisher<U>> throttlerFactory, final int maxConcurrency) {
        return onAssembly((Flux<T>)new FluxSampleTimeout(this, (Function<? super Object, ? extends Publisher<Object>>)throttlerFactory, Queues.get(maxConcurrency)));
    }
    
    public final Flux<T> scan(final BiFunction<T, T, T> accumulator) {
        return onAssembly(new FluxScan(this, (BiFunction<Object, ? super Object, Object>)accumulator));
    }
    
    public final <A> Flux<A> scan(final A initial, final BiFunction<A, ? super T, A> accumulator) {
        Objects.requireNonNull(initial, "seed");
        return this.scanWith(() -> initial, accumulator);
    }
    
    public final <A> Flux<A> scanWith(final Supplier<A> initial, final BiFunction<A, ? super T, A> accumulator) {
        return onAssembly((Flux<A>)new FluxScanSeed(this, (Supplier<Object>)initial, (BiFunction<Object, ? super Object, Object>)accumulator));
    }
    
    public final Flux<T> share() {
        return onAssembly(new FluxRefCount<T>((ConnectableFlux<? extends T>)new FluxPublish<T>((Flux<? extends T>)this, Queues.SMALL_BUFFER_SIZE, (Supplier<? extends Queue<? extends T>>)Queues.small(), true), 1));
    }
    
    public final Mono<T> shareNext() {
        final NextProcessor<T> nextProcessor = new NextProcessor<T>((CorePublisher<? extends T>)this);
        return Mono.onAssembly(nextProcessor);
    }
    
    public final Mono<T> single() {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoSingle(this));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            final Callable<T> thiz = (Callable<T>)this;
            return Mono.onAssembly(new MonoSingleCallable<T>((Callable<? extends T>)thiz));
        }
        final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable<T>)this;
        T v;
        try {
            v = scalarCallable.call();
        }
        catch (final Exception e) {
            return Mono.error(Exceptions.unwrap(e));
        }
        if (v == null) {
            return Mono.error(new NoSuchElementException("Source was a (constant) empty"));
        }
        return Mono.just(v);
    }
    
    public final Mono<T> single(final T defaultValue) {
        if (!(this instanceof Callable)) {
            return Mono.onAssembly(new MonoSingle(this, defaultValue, false));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            final Callable<T> thiz = (Callable<T>)this;
            return Mono.onAssembly(new MonoSingleCallable<T>((Callable<? extends T>)thiz, defaultValue));
        }
        final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable<T>)this;
        T v;
        try {
            v = scalarCallable.call();
        }
        catch (final Exception e) {
            return Mono.error(Exceptions.unwrap(e));
        }
        if (v == null) {
            return Mono.just(defaultValue);
        }
        return Mono.just(v);
    }
    
    public final Mono<T> singleOrEmpty() {
        if (this instanceof Callable) {
            final Callable<T> thiz = (Callable<T>)this;
            return Mono.onAssembly((Mono<T>)wrapToMono((Callable<T>)thiz));
        }
        return Mono.onAssembly(new MonoSingle(this, null, true));
    }
    
    public final Flux<T> skip(final long skipped) {
        if (skipped == 0L) {
            return this;
        }
        return onAssembly(new FluxSkip(this, skipped));
    }
    
    public final Flux<T> skip(final Duration timespan) {
        return this.skip(timespan, Schedulers.parallel());
    }
    
    public final Flux<T> skip(final Duration timespan, final Scheduler timer) {
        if (!timespan.isZero()) {
            return this.skipUntilOther(Mono.delay(timespan, timer));
        }
        return this;
    }
    
    public final Flux<T> skipLast(final int n) {
        if (n == 0) {
            return this;
        }
        return onAssembly(new FluxSkipLast(this, n));
    }
    
    public final Flux<T> skipUntil(final Predicate<? super T> untilPredicate) {
        return onAssembly(new FluxSkipUntil(this, (Predicate<? super Object>)untilPredicate));
    }
    
    public final Flux<T> skipUntilOther(final Publisher<?> other) {
        return onAssembly((Flux<T>)new FluxSkipUntilOther(this, (Publisher<Object>)other));
    }
    
    public final Flux<T> skipWhile(final Predicate<? super T> skipPredicate) {
        return onAssembly(new FluxSkipWhile(this, (Predicate<? super Object>)skipPredicate));
    }
    
    public final Flux<T> sort() {
        return this.collectSortedList().flatMapIterable((Function<? super List<T>, ? extends Iterable<? extends T>>)identityFunction());
    }
    
    public final Flux<T> sort(final Comparator<? super T> sortFunction) {
        return this.collectSortedList(sortFunction).flatMapIterable((Function<? super List<T>, ? extends Iterable<? extends T>>)identityFunction());
    }
    
    public final Flux<T> startWith(final Iterable<? extends T> iterable) {
        return this.startWith((Publisher<? extends T>)fromIterable((Iterable<?>)iterable));
    }
    
    @SafeVarargs
    public final Flux<T> startWith(final T... values) {
        return this.startWith((Publisher<? extends T>)just(values));
    }
    
    public final Flux<T> startWith(final Publisher<? extends T> publisher) {
        if (this instanceof FluxConcatArray) {
            final FluxConcatArray<T> fluxConcatArray = (FluxConcatArray<T>)this;
            return fluxConcatArray.concatAdditionalSourceFirst(publisher);
        }
        return concat(publisher, this);
    }
    
    public final Disposable subscribe() {
        return this.subscribe(null, null, null);
    }
    
    public final Disposable subscribe(final Consumer<? super T> consumer) {
        Objects.requireNonNull(consumer, "consumer");
        return this.subscribe(consumer, null, null);
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, final Consumer<? super Throwable> errorConsumer) {
        Objects.requireNonNull(errorConsumer, "errorConsumer");
        return this.subscribe(consumer, errorConsumer, null);
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer) {
        return this.subscribe(consumer, errorConsumer, completeConsumer, (Context)null);
    }
    
    @Deprecated
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Consumer<? super Subscription> subscriptionConsumer) {
        return this.subscribeWith(new LambdaSubscriber(consumer, errorConsumer, completeConsumer, subscriptionConsumer, null));
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Context initialContext) {
        return this.subscribeWith(new LambdaSubscriber(consumer, errorConsumer, completeConsumer, null, initialContext));
    }
    
    @Override
    public final void subscribe(final Subscriber<? super T> actual) {
        CorePublisher publisher = Operators.onLastAssembly((CorePublisher<Object>)this);
        CoreSubscriber subscriber = Operators.toCoreSubscriber((Subscriber<? super Object>)actual);
        if (subscriber instanceof Fuseable.QueueSubscription && this != publisher && this instanceof Fuseable && !(publisher instanceof Fuseable)) {
            subscriber = new FluxHide.SuppressFuseableSubscriber(subscriber);
        }
        try {
            if (publisher instanceof OptimizableOperator) {
                OptimizableOperator operator = (OptimizableOperator)publisher;
                while (true) {
                    subscriber = operator.subscribeOrReturn(subscriber);
                    if (subscriber == null) {
                        return;
                    }
                    final OptimizableOperator newSource = operator.nextOptimizableSource();
                    if (newSource == null) {
                        publisher = operator.source();
                        break;
                    }
                    operator = newSource;
                }
            }
            subscriber = Operators.restoreContextOnSubscriberIfPublisherNonInternal(publisher, (CoreSubscriber<Object>)subscriber);
            publisher.subscribe(subscriber);
        }
        catch (final Throwable e) {
            Operators.reportThrowInSubscribe(subscriber, e);
        }
    }
    
    @Override
    public abstract void subscribe(final CoreSubscriber<? super T> p0);
    
    public final Flux<T> subscribeOn(final Scheduler scheduler) {
        return this.subscribeOn(scheduler, true);
    }
    
    public final Flux<T> subscribeOn(final Scheduler scheduler, final boolean requestOnSeparateThread) {
        if (this instanceof Callable) {
            if (this instanceof Fuseable.ScalarCallable) {
                try {
                    final T value = (T)((Fuseable.ScalarCallable)this).call();
                    return onAssembly(new FluxSubscribeOnValue<T>(value, scheduler));
                }
                catch (final Exception ex) {}
            }
            final Callable<T> c = (Callable<T>)this;
            return onAssembly(new FluxSubscribeOnCallable<T>((Callable<? extends T>)c, scheduler));
        }
        return onAssembly(new FluxSubscribeOn(this, scheduler, requestOnSeparateThread));
    }
    
    public final <E extends Subscriber<? super T>> E subscribeWith(final E subscriber) {
        this.subscribe(subscriber);
        return subscriber;
    }
    
    public final <V> Flux<V> switchOnFirst(final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends V>> transformer) {
        return this.switchOnFirst(transformer, true);
    }
    
    public final <V> Flux<V> switchOnFirst(final BiFunction<Signal<? extends T>, Flux<T>, Publisher<? extends V>> transformer, final boolean cancelSourceOnComplete) {
        return onAssembly((Flux<V>)new FluxSwitchOnFirst(this, (BiFunction<Signal<?>, Flux<Object>, Publisher<?>>)transformer, cancelSourceOnComplete));
    }
    
    public final Flux<T> switchIfEmpty(final Publisher<? extends T> alternate) {
        return onAssembly(new FluxSwitchIfEmpty(this, alternate));
    }
    
    public final <V> Flux<V> switchMap(final Function<? super T, Publisher<? extends V>> fn) {
        return onAssembly((Flux<V>)new FluxSwitchMapNoPrefetch(this, (Function<? super Object, ? extends Publisher<?>>)fn));
    }
    
    @Deprecated
    public final <V> Flux<V> switchMap(final Function<? super T, Publisher<? extends V>> fn, final int prefetch) {
        if (prefetch == 0) {
            return onAssembly((Flux<V>)new FluxSwitchMapNoPrefetch(this, (Function<? super Object, ? extends Publisher<?>>)fn));
        }
        return onAssembly((Flux<V>)new FluxSwitchMap(this, (Function<? super Object, ? extends Publisher<?>>)fn, Queues.unbounded(prefetch), prefetch));
    }
    
    public final Flux<T> tag(final String key, final String value) {
        return FluxName.createOrAppend(this, key, value);
    }
    
    public final Flux<T> take(final long n) {
        return this.take(n, true);
    }
    
    public final Flux<T> take(final long n, final boolean limitRequest) {
        if (limitRequest) {
            return onAssembly(new FluxLimitRequest((Flux<Object>)this, n));
        }
        if (this instanceof Fuseable) {
            return onAssembly(new FluxTakeFuseable(this, n));
        }
        return onAssembly(new FluxTake(this, n));
    }
    
    public final Flux<T> take(final Duration timespan) {
        return this.take(timespan, Schedulers.parallel());
    }
    
    public final Flux<T> take(final Duration timespan, final Scheduler timer) {
        if (!timespan.isZero()) {
            return this.takeUntilOther(Mono.delay(timespan, timer));
        }
        return this.take(0L, false);
    }
    
    public final Flux<T> takeLast(final int n) {
        if (n == 1) {
            return onAssembly(new FluxTakeLastOne(this));
        }
        return onAssembly(new FluxTakeLast(this, n));
    }
    
    public final Flux<T> takeUntil(final Predicate<? super T> predicate) {
        return onAssembly(new FluxTakeUntil(this, (Predicate<? super Object>)predicate));
    }
    
    public final Flux<T> takeUntilOther(final Publisher<?> other) {
        return onAssembly((Flux<T>)new FluxTakeUntilOther(this, (Publisher<Object>)other));
    }
    
    public final Flux<T> takeWhile(final Predicate<? super T> continuePredicate) {
        return onAssembly(new FluxTakeWhile(this, (Predicate<? super Object>)continuePredicate));
    }
    
    public final Flux<T> tap(final Supplier<SignalListener<T>> simpleListenerGenerator) {
        return this.tap(new SignalListenerFactory<T, Void>() {
            @Override
            public Void initializePublisherState(final Publisher<? extends T> ignored) {
                return null;
            }
            
            @Override
            public SignalListener<T> createListener(final Publisher<? extends T> ignored1, final ContextView ignored2, final Void ignored3) {
                return simpleListenerGenerator.get();
            }
        });
    }
    
    public final Flux<T> tap(final Function<ContextView, SignalListener<T>> listenerGenerator) {
        return this.tap(new SignalListenerFactory<T, Void>() {
            @Override
            public Void initializePublisherState(final Publisher<? extends T> ignored) {
                return null;
            }
            
            @Override
            public SignalListener<T> createListener(final Publisher<? extends T> ignored1, final ContextView listenerContext, final Void ignored2) {
                return listenerGenerator.apply(listenerContext);
            }
        });
    }
    
    public final Flux<T> tap(final SignalListenerFactory<T, ?> listenerFactory) {
        if (ContextPropagationSupport.shouldPropagateContextToThreadLocals()) {
            return onAssembly((Flux<T>)new FluxTapRestoringThreadLocals(this, (SignalListenerFactory<Object, Object>)listenerFactory));
        }
        if (this instanceof Fuseable) {
            return onAssembly((Flux<T>)new FluxTapFuseable(this, (SignalListenerFactory<Object, Object>)listenerFactory));
        }
        return onAssembly((Flux<T>)new FluxTap(this, (SignalListenerFactory<Object, Object>)listenerFactory));
    }
    
    public final Mono<Void> then() {
        final Mono<Void> then = (Mono<Void>)new MonoIgnoreElements(this);
        return Mono.onAssembly(then);
    }
    
    public final <V> Mono<V> then(final Mono<V> other) {
        return Mono.onAssembly(new MonoIgnoreThen<V>(new Publisher[] { this }, other));
    }
    
    public final Mono<Void> thenEmpty(final Publisher<Void> other) {
        return this.then(Mono.fromDirect((Publisher<? extends Void>)other));
    }
    
    public final <V> Flux<V> thenMany(final Publisher<V> other) {
        if (this instanceof FluxConcatArray) {
            final FluxConcatArray<T> fluxConcatArray = (FluxConcatArray<T>)this;
            return (Flux<V>)fluxConcatArray.concatAdditionalIgnoredLast((Publisher<?>)other);
        }
        final Flux<V> concat = concat(this.ignoreElements(), other);
        return concat;
    }
    
    public final Flux<Timed<T>> timed() {
        return this.timed(Schedulers.parallel());
    }
    
    public final Flux<Timed<T>> timed(final Scheduler clock) {
        return onAssembly(new FluxTimed(this, clock));
    }
    
    public final Flux<T> timeout(final Duration timeout) {
        return this.timeout(timeout, null, Schedulers.parallel());
    }
    
    public final Flux<T> timeout(final Duration timeout, @Nullable final Publisher<? extends T> fallback) {
        return this.timeout(timeout, fallback, Schedulers.parallel());
    }
    
    public final Flux<T> timeout(final Duration timeout, final Scheduler timer) {
        return this.timeout(timeout, null, timer);
    }
    
    public final Flux<T> timeout(final Duration timeout, @Nullable final Publisher<? extends T> fallback, final Scheduler timer) {
        final Mono<Long> _timer = Mono.delay(timeout, timer).onErrorReturn(0L);
        final Function<T, Publisher<Long>> rest = (Function<T, Publisher<Long>>)(o -> _timer);
        if (fallback == null) {
            return this.timeout((Publisher<Long>)_timer, (Function<? super T, ? extends Publisher<Object>>)rest, timeout.toMillis() + "ms");
        }
        return this.timeout((Publisher<Long>)_timer, (Function<? super T, ? extends Publisher<Object>>)rest, fallback);
    }
    
    public final <U> Flux<T> timeout(final Publisher<U> firstTimeout) {
        return this.timeout(firstTimeout, t -> never());
    }
    
    public final <U, V> Flux<T> timeout(final Publisher<U> firstTimeout, final Function<? super T, ? extends Publisher<V>> nextTimeoutFactory) {
        return this.timeout(firstTimeout, (Function<? super T, ? extends Publisher<Object>>)nextTimeoutFactory, "first signal from a Publisher");
    }
    
    private <U, V> Flux<T> timeout(final Publisher<U> firstTimeout, final Function<? super T, ? extends Publisher<V>> nextTimeoutFactory, final String timeoutDescription) {
        return onAssembly((Flux<T>)new FluxTimeout(this, (Publisher<Object>)firstTimeout, (Function<? super Object, ? extends Publisher<Object>>)nextTimeoutFactory, timeoutDescription));
    }
    
    public final <U, V> Flux<T> timeout(final Publisher<U> firstTimeout, final Function<? super T, ? extends Publisher<V>> nextTimeoutFactory, final Publisher<? extends T> fallback) {
        return onAssembly((Flux<T>)new FluxTimeout(this, (Publisher<Object>)firstTimeout, (Function<? super Object, ? extends Publisher<Object>>)nextTimeoutFactory, fallback));
    }
    
    public final Flux<Tuple2<Long, T>> timestamp() {
        return this.timestamp(Schedulers.parallel());
    }
    
    public final Flux<Tuple2<Long, T>> timestamp(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return this.map(d -> Tuples.of(scheduler.now(TimeUnit.MILLISECONDS), d));
    }
    
    public final Iterable<T> toIterable() {
        return this.toIterable(Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Iterable<T> toIterable(final int batchSize) {
        return this.toIterable(batchSize, null);
    }
    
    public final Iterable<T> toIterable(final int batchSize, @Nullable final Supplier<Queue<T>> queueProvider) {
        Supplier<Queue<T>> provider;
        if (queueProvider == null) {
            provider = Queues.get(batchSize);
        }
        else {
            provider = (Supplier<Queue<T>>)(() -> Hooks.wrapQueue(queueProvider.get()));
        }
        final Supplier<Context> contextSupplier = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation::contextCaptureToEmpty : Context::empty;
        return new BlockingIterable<T>((CorePublisher<? extends T>)this, batchSize, provider, contextSupplier);
    }
    
    public final Stream<T> toStream() {
        return this.toStream(Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Stream<T> toStream(final int batchSize) {
        final Supplier<Queue<T>> provider = Queues.get(batchSize);
        final Supplier<Context> contextSupplier = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation::contextCaptureToEmpty : Context::empty;
        return new BlockingIterable<T>((CorePublisher<? extends T>)this, batchSize, provider, contextSupplier).stream();
    }
    
    public final <V> Flux<V> transform(Function<? super Flux<T>, ? extends Publisher<V>> transformer) {
        if (Hooks.DETECT_CONTEXT_LOSS) {
            transformer = (Function<? super Flux<T>, ? extends Publisher<V>>)new ContextTrackingFunctionWrapper((Function<? super Publisher<Object>, ? extends Publisher<Object>>)transformer);
        }
        return onAssembly(from((Publisher<? extends V>)transformer.apply(this)));
    }
    
    public final <V> Flux<V> transformDeferred(final Function<? super Flux<T>, ? extends Publisher<V>> transformer) {
        return defer(() -> {
            if (Hooks.DETECT_CONTEXT_LOSS) {
                final ContextTrackingFunctionWrapper<T, Object> wrapper = new ContextTrackingFunctionWrapper<T, Object>(transformer);
                return wrapper.apply((Publisher<T>)this);
            }
            else {
                return (Publisher)transformer.apply(this);
            }
        });
    }
    
    public final <V> Flux<V> transformDeferredContextual(final BiFunction<? super Flux<T>, ? super ContextView, ? extends Publisher<V>> transformer) {
        return deferContextual(ctxView -> {
            if (Hooks.DETECT_CONTEXT_LOSS) {
                final ContextTrackingFunctionWrapper<T, Object> wrapper = new ContextTrackingFunctionWrapper<T, Object>(publisher -> transformer.apply(wrap((Publisher<?>)publisher), ctxView), transformer.toString());
                return wrapper.apply((Publisher<T>)this);
            }
            else {
                return (Publisher)transformer.apply(this, ctxView);
            }
        });
    }
    
    public final Flux<Flux<T>> window(final int maxSize) {
        return onAssembly(new FluxWindow(this, maxSize, Queues.get(maxSize)));
    }
    
    public final Flux<Flux<T>> window(final int maxSize, final int skip) {
        return onAssembly(new FluxWindow(this, maxSize, skip, Queues.unbounded(Queues.XS_BUFFER_SIZE), (Supplier<? extends Queue<Sinks.Many<Object>>>)Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }
    
    public final Flux<Flux<T>> window(final Publisher<?> boundary) {
        return onAssembly((Flux<Flux<T>>)new FluxWindowBoundary(this, (Publisher<Object>)boundary, Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }
    
    public final Flux<Flux<T>> window(final Duration windowingTimespan) {
        return this.window(windowingTimespan, Schedulers.parallel());
    }
    
    public final Flux<Flux<T>> window(final Duration windowingTimespan, final Duration openWindowEvery) {
        return this.window(windowingTimespan, openWindowEvery, Schedulers.parallel());
    }
    
    public final Flux<Flux<T>> window(final Duration windowingTimespan, final Scheduler timer) {
        return this.window(interval(windowingTimespan, timer));
    }
    
    public final Flux<Flux<T>> window(final Duration windowingTimespan, final Duration openWindowEvery, final Scheduler timer) {
        if (openWindowEvery.equals(windowingTimespan)) {
            return this.window(windowingTimespan);
        }
        return this.windowWhen((Publisher<Long>)interval(Duration.ZERO, openWindowEvery, timer), aLong -> Mono.delay(windowingTimespan, timer));
    }
    
    public final Flux<Flux<T>> windowTimeout(final int maxSize, final Duration maxTime) {
        return this.windowTimeout(maxSize, maxTime, Schedulers.parallel());
    }
    
    public final Flux<Flux<T>> windowTimeout(final int maxSize, final Duration maxTime, final boolean fairBackpressure) {
        return this.windowTimeout(maxSize, maxTime, Schedulers.parallel(), fairBackpressure);
    }
    
    public final Flux<Flux<T>> windowTimeout(final int maxSize, final Duration maxTime, final Scheduler timer) {
        return this.windowTimeout(maxSize, maxTime, timer, false);
    }
    
    public final Flux<Flux<T>> windowTimeout(final int maxSize, final Duration maxTime, final Scheduler timer, final boolean fairBackpressure) {
        return onAssembly(new FluxWindowTimeout((Flux<Object>)this, maxSize, maxTime.toNanos(), TimeUnit.NANOSECONDS, timer, fairBackpressure));
    }
    
    public final Flux<Flux<T>> windowUntil(final Predicate<T> boundaryTrigger) {
        return this.windowUntil(boundaryTrigger, false);
    }
    
    public final Flux<Flux<T>> windowUntil(final Predicate<T> boundaryTrigger, final boolean cutBefore) {
        return this.windowUntil(boundaryTrigger, cutBefore, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<Flux<T>> windowUntil(final Predicate<T> boundaryTrigger, final boolean cutBefore, final int prefetch) {
        return onAssembly(new FluxWindowPredicate(this, (Supplier<? extends Queue<Flux<Object>>>)Queues.unbounded(prefetch), Queues.unbounded(prefetch), prefetch, (Predicate<? super Object>)boundaryTrigger, cutBefore ? FluxBufferPredicate.Mode.UNTIL_CUT_BEFORE : FluxBufferPredicate.Mode.UNTIL));
    }
    
    public final Flux<Flux<T>> windowUntilChanged() {
        return this.windowUntilChanged(identityFunction());
    }
    
    public final <V> Flux<Flux<T>> windowUntilChanged(final Function<? super T, ? super V> keySelector) {
        return this.windowUntilChanged((Function<? super T, ?>)keySelector, equalPredicate());
    }
    
    public final <V> Flux<Flux<T>> windowUntilChanged(final Function<? super T, ? extends V> keySelector, final BiPredicate<? super V, ? super V> keyComparator) {
        return defer(() -> this.windowUntil(new FluxBufferPredicate.ChangedPredicate<T, Object>(keySelector, keyComparator), true));
    }
    
    public final Flux<Flux<T>> windowWhile(final Predicate<T> inclusionPredicate) {
        return this.windowWhile(inclusionPredicate, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<Flux<T>> windowWhile(final Predicate<T> inclusionPredicate, final int prefetch) {
        return onAssembly(new FluxWindowPredicate(this, (Supplier<? extends Queue<Flux<Object>>>)Queues.unbounded(prefetch), Queues.unbounded(prefetch), prefetch, (Predicate<? super Object>)inclusionPredicate, FluxBufferPredicate.Mode.WHILE));
    }
    
    public final <U, V> Flux<Flux<T>> windowWhen(final Publisher<U> bucketOpening, final Function<? super U, ? extends Publisher<V>> closeSelector) {
        return onAssembly((Flux<Flux<T>>)new FluxWindowWhen(this, (Publisher<Object>)bucketOpening, (Function<? super Object, ? extends Publisher<Object>>)closeSelector, Queues.unbounded(Queues.XS_BUFFER_SIZE)));
    }
    
    public final <U, R> Flux<R> withLatestFrom(final Publisher<? extends U> other, final BiFunction<? super T, ? super U, ? extends R> resultSelector) {
        return onAssembly((Flux<R>)new FluxWithLatestFrom(this, other, (BiFunction<? super Object, ? super Object, ?>)resultSelector));
    }
    
    public final <T2> Flux<Tuple2<T, T2>> zipWith(final Publisher<? extends T2> source2) {
        return this.zipWith((Publisher<?>)source2, (BiFunction<? super T, ? super Object, ? extends Tuple2<T, T2>>)tuple2Function());
    }
    
    public final <T2, V> Flux<V> zipWith(final Publisher<? extends T2> source2, final BiFunction<? super T, ? super T2, ? extends V> combinator) {
        if (this instanceof FluxZip) {
            final FluxZip<T, V> o = (FluxZip<T, V>)this;
            final Flux<V> result = (Flux<V>)o.zipAdditionalSource(source2, combinator);
            if (result != null) {
                return result;
            }
        }
        return zip((Publisher<?>)this, (Publisher<?>)source2, (BiFunction<? super Object, ? super Object, ? extends V>)combinator);
    }
    
    public final <T2, V> Flux<V> zipWith(final Publisher<? extends T2> source2, final int prefetch, final BiFunction<? super T, ? super T2, ? extends V> combinator) {
        return zip(objects -> combinator.apply(objects[0], objects[1]), prefetch, (Publisher<?>[])new Publisher[] { this, source2 });
    }
    
    public final <T2> Flux<Tuple2<T, T2>> zipWith(final Publisher<? extends T2> source2, final int prefetch) {
        return this.zipWith((Publisher<?>)source2, prefetch, (BiFunction<? super T, ? super Object, ? extends Tuple2<T, T2>>)tuple2Function());
    }
    
    public final <T2> Flux<Tuple2<T, T2>> zipWithIterable(final Iterable<? extends T2> iterable) {
        return this.zipWithIterable((Iterable<?>)iterable, (BiFunction<? super T, ? super Object, ? extends Tuple2<T, T2>>)tuple2Function());
    }
    
    public final <T2, V> Flux<V> zipWithIterable(final Iterable<? extends T2> iterable, final BiFunction<? super T, ? super T2, ? extends V> zipper) {
        return onAssembly((Flux<V>)new FluxZipIterable(this, iterable, (BiFunction<? super Object, ? super Object, ?>)zipper));
    }
    
    protected static <T> Flux<T> onAssembly(Flux<T> source) {
        final Function<Publisher, Publisher> hook = Hooks.onEachOperatorHook;
        if (hook != null) {
            source = hook.apply(source);
        }
        if (Hooks.GLOBAL_TRACE) {
            final FluxOnAssembly.AssemblySnapshot stacktrace = new FluxOnAssembly.AssemblySnapshot(null, Traces.callSiteSupplierFactory.get());
            source = (Flux)Hooks.addAssemblyInfo(source, stacktrace);
        }
        return source;
    }
    
    protected static <T> ConnectableFlux<T> onAssembly(ConnectableFlux<T> source) {
        final Function<Publisher, Publisher> hook = Hooks.onEachOperatorHook;
        if (hook != null) {
            source = hook.apply(source);
        }
        if (Hooks.GLOBAL_TRACE) {
            final FluxOnAssembly.AssemblySnapshot stacktrace = new FluxOnAssembly.AssemblySnapshot(null, Traces.callSiteSupplierFactory.get());
            source = (ConnectableFlux)Hooks.addAssemblyInfo(source, stacktrace);
        }
        return source;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    final <V> Flux<V> flatMap(final Function<? super T, ? extends Publisher<? extends V>> mapper, final boolean delayError, final int concurrency, final int prefetch) {
        return onAssembly((Flux<V>)new FluxFlatMap(this, (Function<? super Object, ? extends Publisher<?>>)mapper, delayError, concurrency, Queues.get(concurrency), prefetch, Queues.get(prefetch)));
    }
    
    final <R> Flux<R> flatMapSequential(final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency, final int prefetch) {
        return onAssembly((Flux<R>)new FluxMergeSequential(this, (Function<? super Object, ? extends Publisher<?>>)mapper, maxConcurrency, prefetch, delayError ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    static <T> Flux<T> doOnSignal(final Flux<T> source, @Nullable final Consumer<? super Subscription> onSubscribe, @Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Runnable onAfterTerminate, @Nullable final LongConsumer onRequest, @Nullable final Runnable onCancel) {
        if (source instanceof Fuseable) {
            return onAssembly(new FluxPeekFuseable(source, onSubscribe, (Consumer<? super Object>)onNext, onError, onComplete, onAfterTerminate, onRequest, onCancel));
        }
        return onAssembly(new FluxPeek(source, onSubscribe, (Consumer<? super Object>)onNext, onError, onComplete, onAfterTerminate, onRequest, onCancel));
    }
    
    static <T> Mono<T> wrapToMono(final Callable<T> supplier) {
        if (!(supplier instanceof Fuseable.ScalarCallable)) {
            return new MonoCallable<T>((Callable<? extends T>)supplier);
        }
        final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable)supplier;
        T v;
        try {
            v = scalarCallable.call();
        }
        catch (final Exception e) {
            return new MonoError<T>(Exceptions.unwrap(e));
        }
        if (v == null) {
            return MonoEmpty.instance();
        }
        return new MonoJust<T>(v);
    }
    
    @SafeVarargs
    static <I> Flux<I> merge(final int prefetch, final boolean delayError, final Publisher<? extends I>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly(new FluxMerge<I>(sources, delayError, sources.length, (Supplier<? extends Queue<I>>)Queues.get(sources.length), prefetch, (Supplier<? extends Queue<I>>)Queues.get(prefetch)));
    }
    
    @SafeVarargs
    static <I> Flux<I> mergeSequential(final int prefetch, final boolean delayError, final Publisher<? extends I>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return from(sources[0]);
        }
        return onAssembly((Flux<I>)new FluxMergeSequential(new FluxArray<Object>((Object[])sources), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), sources.length, prefetch, delayError ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    static <T> Flux<T> mergeSequential(final Publisher<? extends Publisher<? extends T>> sources, final boolean delayError, final int maxConcurrency, final int prefetch) {
        return onAssembly((Flux<T>)new FluxMergeSequential(from((Publisher<?>)sources), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), maxConcurrency, prefetch, delayError ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    static <I> Flux<I> mergeSequential(final Iterable<? extends Publisher<? extends I>> sources, final boolean delayError, final int maxConcurrency, final int prefetch) {
        return onAssembly((Flux<I>)new FluxMergeSequential(new FluxIterable<Object>(sources), (Function<? super Object, ? extends Publisher<?>>)identityFunction(), maxConcurrency, prefetch, delayError ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.IMMEDIATE));
    }
    
    static BooleanSupplier countingBooleanSupplier(final BooleanSupplier predicate, final long max) {
        if (max <= 0L) {
            return predicate;
        }
        return new BooleanSupplier() {
            long n;
            
            @Override
            public boolean getAsBoolean() {
                return this.n++ < max && predicate.getAsBoolean();
            }
        };
    }
    
    static <O> Predicate<O> countingPredicate(final Predicate<O> predicate, final long max) {
        if (max == 0L) {
            return predicate;
        }
        return new Predicate<O>() {
            long n;
            
            @Override
            public boolean test(final O o) {
                return this.n++ < max && predicate.test(o);
            }
        };
    }
    
    static <O> Supplier<Set<O>> hashSetSupplier() {
        return Flux.SET_SUPPLIER;
    }
    
    static <O> Supplier<List<O>> listSupplier() {
        return Flux.LIST_SUPPLIER;
    }
    
    static <U, V> BiPredicate<U, V> equalPredicate() {
        return Flux.OBJECT_EQUAL;
    }
    
    static <T> Function<T, T> identityFunction() {
        return Flux.IDENTITY_FUNCTION;
    }
    
    static <A, B> BiFunction<A, B, Tuple2<A, B>> tuple2Function() {
        return Flux.TUPLE2_BIFUNCTION;
    }
    
    static <I> Flux<I> wrap(final Publisher<? extends I> source) {
        final boolean shouldWrap = ContextPropagationSupport.shouldWrapPublisher(source);
        if (source instanceof Flux) {
            if (!shouldWrap) {
                return (Flux)source;
            }
            return ContextPropagation.fluxRestoreThreadLocals((Flux<? extends I>)(Flux)source);
        }
        else {
            if (source instanceof Fuseable.ScalarCallable) {
                try {
                    final I t = (I)((Fuseable.ScalarCallable)source).call();
                    if (t != null) {
                        return new FluxJust<I>(t);
                    }
                    return FluxEmpty.instance();
                }
                catch (final Exception e) {
                    return new FluxError<I>(Exceptions.unwrap(e));
                }
            }
            Flux<I> target;
            if (source instanceof Mono) {
                if (source instanceof Fuseable) {
                    target = (Flux<I>)new FluxSourceMonoFuseable((Mono)source);
                }
                else {
                    target = (Flux<I>)new FluxSourceMono((Mono)source);
                }
            }
            else if (source instanceof Fuseable) {
                target = new FluxSourceFuseable<I>(source);
            }
            else {
                target = new FluxSource<I>(source);
            }
            if (shouldWrap) {
                return ContextPropagation.fluxRestoreThreadLocals((Flux<? extends I>)target);
            }
            return target;
        }
    }
    
    static {
        TUPLE2_BIFUNCTION = Tuples::of;
        LIST_SUPPLIER = ArrayList::new;
        SET_SUPPLIER = HashSet::new;
        ALWAYS_BOOLEAN_SUPPLIER = (() -> true);
        OBJECT_EQUAL = Object::equals;
        IDENTITY_FUNCTION = Function.identity();
    }
}
