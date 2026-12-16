// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListenerFactory;
import ru.elementcraft.commons.__libraries__.reactor.core.observability.SignalListener;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.retry.Retry;
import java.util.function.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.reactor.util.Metrics;
import ru.elementcraft.commons.__libraries__.reactor.util.Logger;
import java.util.logging.Level;
import java.util.function.BiConsumer;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.function.Predicate;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple8;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple7;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple6;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple5;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple4;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuples;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple3;
import ru.elementcraft.commons.__libraries__.reactor.util.function.Tuple2;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Consumer;
import java.util.function.BiPredicate;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;

public abstract class Mono<T> implements CorePublisher<T>
{
    static final BiPredicate EQUALS_BIPREDICATE;
    
    public static <T> Mono<T> create(final Consumer<MonoSink<T>> callback) {
        return onAssembly(new MonoCreate<T>(callback));
    }
    
    public static <T> Mono<T> defer(final Supplier<? extends Mono<? extends T>> supplier) {
        return onAssembly(new MonoDefer<T>(supplier));
    }
    
    public static <T> Mono<T> deferContextual(final Function<ContextView, ? extends Mono<? extends T>> contextualMonoFactory) {
        return onAssembly(new MonoDeferContextual<T>(contextualMonoFactory));
    }
    
    public static Mono<Long> delay(final Duration duration) {
        return delay(duration, Schedulers.parallel());
    }
    
    public static Mono<Long> delay(final Duration duration, final Scheduler timer) {
        return onAssembly((Mono<Long>)new MonoDelay(duration.toNanos(), TimeUnit.NANOSECONDS, timer));
    }
    
    public static <T> Mono<T> empty() {
        return MonoEmpty.instance();
    }
    
    public static <T> Mono<T> error(final Throwable error) {
        return onAssembly(new MonoError<T>(error));
    }
    
    public static <T> Mono<T> error(final Supplier<? extends Throwable> errorSupplier) {
        return onAssembly(new MonoErrorSupplied<T>(errorSupplier));
    }
    
    @SafeVarargs
    @Deprecated
    public static <T> Mono<T> first(final Mono<? extends T>... monos) {
        return (Mono<T>)firstWithSignal((Mono<?>[])monos);
    }
    
    @Deprecated
    public static <T> Mono<T> first(final Iterable<? extends Mono<? extends T>> monos) {
        return (Mono<T>)firstWithSignal((Iterable<? extends Mono<?>>)monos);
    }
    
    @SafeVarargs
    public static <T> Mono<T> firstWithSignal(final Mono<? extends T>... monos) {
        return onAssembly(new MonoFirstWithSignal<T>(monos));
    }
    
    public static <T> Mono<T> firstWithSignal(final Iterable<? extends Mono<? extends T>> monos) {
        return onAssembly(new MonoFirstWithSignal<T>(monos));
    }
    
    public static <T> Mono<T> firstWithValue(final Iterable<? extends Mono<? extends T>> monos) {
        return onAssembly(new MonoFirstWithValue<T>(monos));
    }
    
    @SafeVarargs
    public static <T> Mono<T> firstWithValue(final Mono<? extends T> first, final Mono<? extends T>... others) {
        if (first instanceof MonoFirstWithValue) {
            final MonoFirstWithValue<T> a = (MonoFirstWithValue)first;
            final Mono<T> result = a.firstValuedAdditionalSources(others);
            if (result != null) {
                return result;
            }
        }
        return onAssembly(new MonoFirstWithValue<T>(first, others));
    }
    
    public static <T> Mono<T> from(final Publisher<? extends T> source) {
        final boolean shouldWrap = ContextPropagationSupport.shouldWrapPublisher(source);
        if (source instanceof Mono && !shouldWrap) {
            final Mono<T> casted = (Mono)source;
            return casted;
        }
        if (!(source instanceof FluxSourceMono) && !(source instanceof FluxSourceMonoFuseable)) {
            final Publisher<T> downcasted = (Publisher<T>)source;
            return onAssembly((Mono<T>)wrap((Publisher<T>)downcasted, true));
        }
        final FluxFromMonoOperator<T, T> wrapper = (FluxFromMonoOperator)source;
        final Mono<T> extracted = (Mono<T>)wrapper.source;
        final boolean shouldWrapExtracted = ContextPropagationSupport.shouldWrapPublisher(extracted);
        if (!shouldWrapExtracted) {
            return extracted;
        }
        return wrap(extracted, false);
    }
    
    public static <T> Mono<T> fromCallable(final Callable<? extends T> supplier) {
        return onAssembly(new MonoCallable<T>(supplier));
    }
    
    public static <T> Mono<T> fromCompletionStage(final CompletionStage<? extends T> completionStage) {
        return onAssembly(new MonoCompletionStage<T>(completionStage, false));
    }
    
    public static <T> Mono<T> fromCompletionStage(final Supplier<? extends CompletionStage<? extends T>> stageSupplier) {
        return (Mono<T>)defer(() -> onAssembly(new MonoCompletionStage<Object>(stageSupplier.get(), false)));
    }
    
    public static <I> Mono<I> fromDirect(final Publisher<? extends I> source) {
        final boolean shouldWrap = ContextPropagationSupport.shouldWrapPublisher(source);
        if (source instanceof Mono && !shouldWrap) {
            final Mono<I> m = (Mono)source;
            return m;
        }
        if (!(source instanceof FluxSourceMono) && !(source instanceof FluxSourceMonoFuseable)) {
            final Publisher<I> downcasted = (Publisher<I>)source;
            return onAssembly((Mono<I>)wrap((Publisher<T>)downcasted, false));
        }
        final FluxFromMonoOperator<I, I> wrapper = (FluxFromMonoOperator)source;
        final Mono<I> extracted = (Mono<I>)wrapper.source;
        final boolean shouldWrapExtracted = ContextPropagationSupport.shouldWrapPublisher(extracted);
        if (!shouldWrapExtracted) {
            return extracted;
        }
        return wrap(extracted, false);
    }
    
    public static <T> Mono<T> fromFuture(final CompletableFuture<? extends T> future) {
        return fromFuture(future, false);
    }
    
    public static <T> Mono<T> fromFuture(final CompletableFuture<? extends T> future, final boolean suppressCancel) {
        return onAssembly(new MonoCompletionStage<T>(future, suppressCancel));
    }
    
    public static <T> Mono<T> fromFuture(final Supplier<? extends CompletableFuture<? extends T>> futureSupplier) {
        return fromFuture(futureSupplier, false);
    }
    
    public static <T> Mono<T> fromFuture(final Supplier<? extends CompletableFuture<? extends T>> futureSupplier, final boolean suppressCancel) {
        return defer(() -> onAssembly(new MonoCompletionStage<Object>(futureSupplier.get(), suppressCancel)));
    }
    
    public static <T> Mono<T> fromRunnable(final Runnable runnable) {
        return onAssembly(new MonoRunnable<T>(runnable));
    }
    
    public static <T> Mono<T> fromSupplier(final Supplier<? extends T> supplier) {
        return onAssembly(new MonoSupplier<T>(supplier));
    }
    
    public static <T> Mono<T> ignoreElements(final Publisher<T> source) {
        return onAssembly(new MonoIgnorePublisher<T>((Publisher<? extends T>)source));
    }
    
    public static <T> Mono<T> just(final T data) {
        return onAssembly(new MonoJust<T>(data));
    }
    
    public static <T> Mono<T> justOrEmpty(@Nullable final Optional<? extends T> data) {
        return (Mono<T>)((data != null && data.isPresent()) ? just(data.get()) : empty());
    }
    
    public static <T> Mono<T> justOrEmpty(@Nullable final T data) {
        return (Mono<T>)((data != null) ? just((Object)data) : empty());
    }
    
    public static <T> Mono<T> never() {
        return MonoNever.instance();
    }
    
    public static <T> Mono<Boolean> sequenceEqual(final Publisher<? extends T> source1, final Publisher<? extends T> source2) {
        return sequenceEqual((Publisher<?>)source1, (Publisher<?>)source2, equalsBiPredicate(), Queues.SMALL_BUFFER_SIZE);
    }
    
    public static <T> Mono<Boolean> sequenceEqual(final Publisher<? extends T> source1, final Publisher<? extends T> source2, final BiPredicate<? super T, ? super T> isEqual) {
        return sequenceEqual((Publisher<?>)source1, (Publisher<?>)source2, (BiPredicate<? super Object, ? super Object>)isEqual, Queues.SMALL_BUFFER_SIZE);
    }
    
    public static <T> Mono<Boolean> sequenceEqual(final Publisher<? extends T> source1, final Publisher<? extends T> source2, final BiPredicate<? super T, ? super T> isEqual, final int prefetch) {
        return onAssembly((Mono<Boolean>)new MonoSequenceEqual<Object>(source1, source2, isEqual, prefetch));
    }
    
    public static <T, D> Mono<T> using(final Callable<? extends D> resourceSupplier, final Function<? super D, ? extends Mono<? extends T>> sourceSupplier, final Consumer<? super D> resourceCleanup, final boolean eager) {
        return onAssembly((Mono<T>)new MonoUsing((Callable<Object>)resourceSupplier, (Function<? super Object, ? extends Mono<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    public static <T, D> Mono<T> using(final Callable<? extends D> resourceSupplier, final Function<? super D, ? extends Mono<? extends T>> sourceSupplier, final Consumer<? super D> resourceCleanup) {
        return using((Callable<?>)resourceSupplier, (Function<? super Object, ? extends Mono<? extends T>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, true);
    }
    
    public static <T, D> Mono<T> usingWhen(final Publisher<D> resourceSupplier, final Function<? super D, ? extends Mono<? extends T>> resourceClosure, final Function<? super D, ? extends Publisher<?>> asyncCleanup) {
        return usingWhen(resourceSupplier, resourceClosure, asyncCleanup, (res, error) -> asyncCleanup.apply(res), asyncCleanup);
    }
    
    public static <T, D> Mono<T> usingWhen(final Publisher<D> resourceSupplier, final Function<? super D, ? extends Mono<? extends T>> resourceClosure, final Function<? super D, ? extends Publisher<?>> asyncComplete, final BiFunction<? super D, ? super Throwable, ? extends Publisher<?>> asyncError, final Function<? super D, ? extends Publisher<?>> asyncCancel) {
        return onAssembly((Mono<T>)new MonoUsingWhen((Publisher<Object>)resourceSupplier, (Function<? super Object, ? extends Mono<?>>)resourceClosure, (Function<? super Object, ? extends Publisher<?>>)asyncComplete, (BiFunction<? super Object, ? super Throwable, ? extends Publisher<?>>)asyncError, (Function<? super Object, ? extends Publisher<?>>)asyncCancel));
    }
    
    public static Mono<Void> when(final Publisher<?>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return empty(sources[0]);
        }
        return onAssembly((Mono<Void>)new MonoWhen(false, sources));
    }
    
    public static Mono<Void> when(final Iterable<? extends Publisher<?>> sources) {
        return onAssembly((Mono<Void>)new MonoWhen(false, sources));
    }
    
    public static Mono<Void> whenDelayError(final Iterable<? extends Publisher<?>> sources) {
        return onAssembly((Mono<Void>)new MonoWhen(true, sources));
    }
    
    public static Mono<Void> whenDelayError(final Publisher<?>... sources) {
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return empty(sources[0]);
        }
        return onAssembly((Mono<Void>)new MonoWhen(true, sources));
    }
    
    public static <T1, T2> Mono<Tuple2<T1, T2>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2) {
        return zip((Mono<?>)p1, (Mono<?>)p2, (BiFunction<? super Object, ? super Object, ? extends Tuple2<T1, T2>>)Flux.tuple2Function());
    }
    
    public static <T1, T2, O> Mono<O> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final BiFunction<? super T1, ? super T2, ? extends O> combinator) {
        return onAssembly((Mono<O>)new MonoZip(false, p1, (Mono<? extends U>)p2, (BiFunction<? super Object, ? super U, ?>)combinator));
    }
    
    public static <T1, T2, T3> Mono<Tuple3<T1, T2, T3>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3) {
        return onAssembly((Mono<Tuple3<T1, T2, T3>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3 }));
    }
    
    public static <T1, T2, T3, T4> Mono<Tuple4<T1, T2, T3, T4>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4) {
        return onAssembly((Mono<Tuple4<T1, T2, T3, T4>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4 }));
    }
    
    public static <T1, T2, T3, T4, T5> Mono<Tuple5<T1, T2, T3, T4, T5>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5) {
        return onAssembly((Mono<Tuple5<T1, T2, T3, T4, T5>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6> Mono<Tuple6<T1, T2, T3, T4, T5, T6>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6) {
        return onAssembly((Mono<Tuple6<T1, T2, T3, T4, T5, T6>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7> Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6, final Mono<? extends T7> p7) {
        return onAssembly((Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6, p7 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8> Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zip(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6, final Mono<? extends T7> p7, final Mono<? extends T8> p8) {
        return onAssembly((Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>>)new MonoZip(false, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6, p7, p8 }));
    }
    
    public static <R> Mono<R> zip(final Iterable<? extends Mono<?>> monos, final Function<? super Object[], ? extends R> combinator) {
        return onAssembly((Mono<R>)new MonoZip(false, combinator, monos));
    }
    
    public static <R> Mono<R> zip(final Function<? super Object[], ? extends R> combinator, final Mono<?>... monos) {
        if (monos.length == 0) {
            return empty();
        }
        if (monos.length == 1) {
            return monos[0].map(d -> combinator.apply(new Object[] { d }));
        }
        return onAssembly((Mono<R>)new MonoZip(false, combinator, monos));
    }
    
    public static <T1, T2> Mono<Tuple2<T1, T2>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2) {
        return onAssembly((Mono<Tuple2<T1, T2>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2 }));
    }
    
    public static <T1, T2, T3> Mono<Tuple3<T1, T2, T3>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3) {
        return onAssembly((Mono<Tuple3<T1, T2, T3>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3 }));
    }
    
    public static <T1, T2, T3, T4> Mono<Tuple4<T1, T2, T3, T4>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4) {
        return onAssembly((Mono<Tuple4<T1, T2, T3, T4>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4 }));
    }
    
    public static <T1, T2, T3, T4, T5> Mono<Tuple5<T1, T2, T3, T4, T5>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5) {
        return onAssembly((Mono<Tuple5<T1, T2, T3, T4, T5>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6> Mono<Tuple6<T1, T2, T3, T4, T5, T6>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6) {
        return onAssembly((Mono<Tuple6<T1, T2, T3, T4, T5, T6>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7> Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6, final Mono<? extends T7> p7) {
        return onAssembly((Mono<Tuple7<T1, T2, T3, T4, T5, T6, T7>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6, p7 }));
    }
    
    public static <T1, T2, T3, T4, T5, T6, T7, T8> Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>> zipDelayError(final Mono<? extends T1> p1, final Mono<? extends T2> p2, final Mono<? extends T3> p3, final Mono<? extends T4> p4, final Mono<? extends T5> p5, final Mono<? extends T6> p6, final Mono<? extends T7> p7, final Mono<? extends T8> p8) {
        return onAssembly((Mono<Tuple8<T1, T2, T3, T4, T5, T6, T7, T8>>)new MonoZip(true, a -> Tuples.fromArray((Object[])a), (Mono<?>[])new Mono[] { p1, p2, p3, p4, p5, p6, p7, p8 }));
    }
    
    public static <R> Mono<R> zipDelayError(final Iterable<? extends Mono<?>> monos, final Function<? super Object[], ? extends R> combinator) {
        return onAssembly((Mono<R>)new MonoZip(true, combinator, monos));
    }
    
    public static <R> Mono<R> zipDelayError(final Function<? super Object[], ? extends R> combinator, final Mono<?>... monos) {
        if (monos.length == 0) {
            return empty();
        }
        if (monos.length == 1) {
            return monos[0].map(d -> combinator.apply(new Object[] { d }));
        }
        return onAssembly((Mono<R>)new MonoZip(true, combinator, monos));
    }
    
    public final <P> P as(final Function<? super Mono<T>, P> transformer) {
        return transformer.apply(this);
    }
    
    public final Mono<Void> and(final Publisher<?> other) {
        if (this instanceof MonoWhen) {
            final MonoWhen o = (MonoWhen)this;
            final Mono<Void> result = o.whenAdditionalSource(other);
            if (result != null) {
                return result;
            }
        }
        return when(this, other);
    }
    
    @Nullable
    public T block() {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingMonoSubscriber<T> subscriber = new BlockingMonoSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet();
    }
    
    @Nullable
    public T block(final Duration timeout) {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingMonoSubscriber<T> subscriber = new BlockingMonoSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet(timeout.toNanos(), TimeUnit.NANOSECONDS);
    }
    
    public Optional<T> blockOptional() {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingOptionalMonoSubscriber<T> subscriber = new BlockingOptionalMonoSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet();
    }
    
    public Optional<T> blockOptional(final Duration timeout) {
        final Context context = ContextPropagationSupport.shouldPropagateContextToThreadLocals() ? ContextPropagation.contextCaptureToEmpty() : Context.empty();
        final BlockingOptionalMonoSubscriber<T> subscriber = new BlockingOptionalMonoSubscriber<T>(context);
        this.subscribe((Subscriber<? super T>)subscriber);
        return subscriber.blockingGet(timeout.toNanos(), TimeUnit.NANOSECONDS);
    }
    
    public final <E> Mono<E> cast(final Class<E> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        return this.map((Function<? super T, ? extends E>)clazz::cast);
    }
    
    public final Mono<T> cache() {
        return onAssembly(new MonoCacheTime(this));
    }
    
    public final Mono<T> cache(final Duration ttl) {
        return this.cache(ttl, Schedulers.parallel());
    }
    
    public final Mono<T> cache(final Duration ttl, final Scheduler timer) {
        return onAssembly(new MonoCacheTime(this, ttl, timer));
    }
    
    public final Mono<T> cache(final Function<? super T, Duration> ttlForValue, final Function<Throwable, Duration> ttlForError, final Supplier<Duration> ttlForEmpty) {
        return this.cache(ttlForValue, ttlForError, ttlForEmpty, Schedulers.parallel());
    }
    
    public final Mono<T> cache(final Function<? super T, Duration> ttlForValue, final Function<Throwable, Duration> ttlForError, final Supplier<Duration> ttlForEmpty, final Scheduler timer) {
        return onAssembly(new MonoCacheTime(this, (Function<? super Object, Duration>)ttlForValue, ttlForError, ttlForEmpty, timer));
    }
    
    public final Mono<T> cacheInvalidateIf(final Predicate<? super T> invalidationPredicate) {
        return onAssembly(new MonoCacheInvalidateIf((Mono<Object>)this, (Predicate<? super Object>)invalidationPredicate));
    }
    
    public final Mono<T> cacheInvalidateWhen(final Function<? super T, Mono<Void>> invalidationTriggerGenerator) {
        return onAssembly(new MonoCacheInvalidateWhen((Mono<Object>)this, (Function<? super Object, Mono<Void>>)invalidationTriggerGenerator, null));
    }
    
    public final Mono<T> cacheInvalidateWhen(final Function<? super T, Mono<Void>> invalidationTriggerGenerator, final Consumer<? super T> onInvalidate) {
        return onAssembly(new MonoCacheInvalidateWhen((Mono<Object>)this, (Function<? super Object, Mono<Void>>)invalidationTriggerGenerator, (Consumer<? super Object>)onInvalidate));
    }
    
    public final Mono<T> cancelOn(final Scheduler scheduler) {
        return onAssembly(new MonoCancelOn((Mono<Object>)this, scheduler));
    }
    
    public final Mono<T> checkpoint() {
        return this.checkpoint(null, true);
    }
    
    public final Mono<T> checkpoint(final String description) {
        return this.checkpoint(Objects.requireNonNull(description), false);
    }
    
    public final Mono<T> checkpoint(@Nullable final String description, final boolean forceStackTrace) {
        FluxOnAssembly.AssemblySnapshot stacktrace;
        if (!forceStackTrace) {
            stacktrace = new FluxOnAssembly.CheckpointLightSnapshot(description);
        }
        else {
            stacktrace = new FluxOnAssembly.CheckpointHeavySnapshot(description, Traces.callSiteSupplierFactory.get());
        }
        return (Mono<T>)new MonoOnAssembly(this, stacktrace);
    }
    
    public final Flux<T> concatWith(final Publisher<? extends T> other) {
        return Flux.concat(this, other);
    }
    
    public final Mono<T> contextCapture() {
        if (!ContextPropagationSupport.isContextPropagationAvailable()) {
            return this;
        }
        if (ContextPropagationSupport.propagateContextToThreadLocals) {
            return onAssembly(new MonoContextWriteRestoringThreadLocals(this, ContextPropagation.contextCapture()));
        }
        return onAssembly(new MonoContextWrite(this, ContextPropagation.contextCapture()));
    }
    
    public final Mono<T> contextWrite(final ContextView contextToAppend) {
        return this.contextWrite(c -> c.putAll(contextToAppend));
    }
    
    public final Mono<T> contextWrite(final Function<Context, Context> contextModifier) {
        if (ContextPropagationSupport.shouldPropagateContextToThreadLocals()) {
            return onAssembly(new MonoContextWriteRestoringThreadLocals(this, contextModifier));
        }
        return onAssembly(new MonoContextWrite(this, contextModifier));
    }
    
    public final Mono<T> defaultIfEmpty(final T defaultV) {
        if (this instanceof Fuseable.ScalarCallable) {
            try {
                final T v = this.block();
                if (v == null) {
                    return just(defaultV);
                }
            }
            catch (final Throwable t) {}
            return this;
        }
        return onAssembly(new MonoDefaultIfEmpty(this, defaultV));
    }
    
    public final Mono<T> delayElement(final Duration delay) {
        return this.delayElement(delay, Schedulers.parallel());
    }
    
    public final Mono<T> delayElement(final Duration delay, final Scheduler timer) {
        return onAssembly(new MonoDelayElement(this, delay.toNanos(), TimeUnit.NANOSECONDS, timer));
    }
    
    public final Mono<T> delayUntil(final Function<? super T, ? extends Publisher<?>> triggerProvider) {
        Objects.requireNonNull(triggerProvider, "triggerProvider required");
        if (this instanceof MonoDelayUntil) {
            return ((MonoDelayUntil)this).copyWithNewTriggerGenerator(false, triggerProvider);
        }
        return onAssembly(new MonoDelayUntil<T>(this, triggerProvider));
    }
    
    public final Mono<T> delaySubscription(final Duration delay) {
        return this.delaySubscription(delay, Schedulers.parallel());
    }
    
    public final Mono<T> delaySubscription(final Duration delay, final Scheduler timer) {
        return this.delaySubscription(delay(delay, timer));
    }
    
    public final <U> Mono<T> delaySubscription(final Publisher<U> subscriptionDelay) {
        return onAssembly((Mono<T>)new MonoDelaySubscription(this, (Publisher<Object>)subscriptionDelay));
    }
    
    public final <X> Mono<X> dematerialize() {
        final Mono<Signal<X>> thiz = (Mono<Signal<X>>)this;
        return onAssembly(new MonoDematerialize((Mono<Signal<Object>>)thiz));
    }
    
    public final Mono<T> doAfterTerminate(final Runnable afterTerminate) {
        Objects.requireNonNull(afterTerminate, "afterTerminate");
        return onAssembly(new MonoPeekTerminal(this, null, null, (s, e) -> afterTerminate.run()));
    }
    
    public final Mono<T> doFirst(final Runnable onFirst) {
        Objects.requireNonNull(onFirst, "onFirst");
        if (this instanceof Fuseable) {
            return onAssembly(new MonoDoFirstFuseable(this, onFirst));
        }
        return onAssembly(new MonoDoFirst(this, onFirst));
    }
    
    public final Mono<T> doFinally(final Consumer<SignalType> onFinally) {
        Objects.requireNonNull(onFinally, "onFinally");
        return onAssembly(new MonoDoFinally(this, onFinally));
    }
    
    public final Mono<T> doOnCancel(final Runnable onCancel) {
        Objects.requireNonNull(onCancel, "onCancel");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, (LongConsumer)null, onCancel);
    }
    
    public final <R> Mono<T> doOnDiscard(final Class<R> type, final Consumer<? super R> discardHook) {
        return this.contextWrite(Operators.discardLocalAdapter(type, discardHook));
    }
    
    public final Mono<T> doOnNext(final Consumer<? super T> onNext) {
        Objects.requireNonNull(onNext, "onNext");
        return doOnSignal(this, (Consumer<? super Subscription>)null, onNext, (LongConsumer)null, (Runnable)null);
    }
    
    public final Mono<T> doOnSuccess(final Consumer<? super T> onSuccess) {
        Objects.requireNonNull(onSuccess, "onSuccess");
        return doOnTerminalSignal(this, onSuccess, (Consumer<? super Throwable>)null, (BiConsumer<? super T, Throwable>)null);
    }
    
    public final Mono<T> doOnEach(final Consumer<? super Signal<T>> signalConsumer) {
        Objects.requireNonNull(signalConsumer, "signalConsumer");
        if (this instanceof Fuseable) {
            return onAssembly(new MonoDoOnEachFuseable(this, (Consumer<? super Signal<Object>>)signalConsumer));
        }
        return onAssembly(new MonoDoOnEach(this, (Consumer<? super Signal<Object>>)signalConsumer));
    }
    
    public final Mono<T> doOnError(final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError");
        return doOnTerminalSignal(this, (Consumer<? super T>)null, onError, (BiConsumer<? super T, Throwable>)null);
    }
    
    public final <E extends Throwable> Mono<T> doOnError(final Class<E> exceptionType, final Consumer<? super E> onError) {
        Objects.requireNonNull(exceptionType, "type");
        Objects.requireNonNull(onError, "onError");
        return doOnTerminalSignal(this, (Consumer<? super T>)null, error -> {
            if (exceptionType.isInstance(error)) {
                onError.accept(exceptionType.cast(error));
            }
        }, (BiConsumer<? super T, Throwable>)null);
    }
    
    public final Mono<T> doOnError(final Predicate<? super Throwable> predicate, final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(predicate, "predicate");
        Objects.requireNonNull(onError, "onError");
        return doOnTerminalSignal(this, (Consumer<? super T>)null, error -> {
            if (predicate.test(error)) {
                onError.accept(error);
            }
        }, (BiConsumer<? super T, Throwable>)null);
    }
    
    public final Mono<T> doOnRequest(final LongConsumer consumer) {
        Objects.requireNonNull(consumer, "consumer");
        return doOnSignal(this, (Consumer<? super Subscription>)null, (Consumer<? super T>)null, consumer, (Runnable)null);
    }
    
    public final Mono<T> doOnSubscribe(final Consumer<? super Subscription> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe");
        return doOnSignal(this, onSubscribe, (Consumer<? super T>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final Mono<T> doOnTerminate(final Runnable onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate");
        return doOnTerminalSignal(this, ignoreValue -> onTerminate.run(), ignoreError -> onTerminate.run(), (BiConsumer<? super T, Throwable>)null);
    }
    
    public final Mono<Tuple2<Long, T>> elapsed() {
        return this.elapsed(Schedulers.parallel());
    }
    
    public final Mono<Tuple2<Long, T>> elapsed(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return onAssembly(new MonoElapsed((Mono<Object>)this, scheduler));
    }
    
    public final Flux<T> expandDeep(final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
        return Flux.onAssembly(new MonoExpand((Mono<Object>)this, (Function<? super Object, ? extends Publisher<?>>)expander, false, capacityHint));
    }
    
    public final Flux<T> expandDeep(final Function<? super T, ? extends Publisher<? extends T>> expander) {
        return this.expandDeep(expander, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> expand(final Function<? super T, ? extends Publisher<? extends T>> expander, final int capacityHint) {
        return Flux.onAssembly(new MonoExpand((Mono<Object>)this, (Function<? super Object, ? extends Publisher<?>>)expander, true, capacityHint));
    }
    
    public final Flux<T> expand(final Function<? super T, ? extends Publisher<? extends T>> expander) {
        return this.expand(expander, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Mono<T> filter(final Predicate<? super T> tester) {
        if (this instanceof Fuseable) {
            return onAssembly(new MonoFilterFuseable(this, (Predicate<? super Object>)tester));
        }
        return onAssembly(new MonoFilter(this, (Predicate<? super Object>)tester));
    }
    
    public final Mono<T> filterWhen(final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate) {
        return onAssembly(new MonoFilterWhen((Mono<Object>)this, (Function<? super Object, ? extends Publisher<Boolean>>)asyncPredicate));
    }
    
    public final <R> Mono<R> flatMap(final Function<? super T, ? extends Mono<? extends R>> transformer) {
        return onAssembly((Mono<R>)new MonoFlatMap(this, (Function<? super Object, ? extends Mono<?>>)transformer));
    }
    
    public final <R> Flux<R> flatMapMany(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return Flux.onAssembly((Flux<R>)new MonoFlatMapMany(this, (Function<? super Object, ? extends Publisher<?>>)mapper));
    }
    
    public final <R> Flux<R> flatMapMany(final Function<? super T, ? extends Publisher<? extends R>> mapperOnNext, final Function<? super Throwable, ? extends Publisher<? extends R>> mapperOnError, final Supplier<? extends Publisher<? extends R>> mapperOnComplete) {
        return this.flux().flatMap(mapperOnNext, mapperOnError, mapperOnComplete);
    }
    
    public final <R> Flux<R> flatMapIterable(final Function<? super T, ? extends Iterable<? extends R>> mapper) {
        return Flux.onAssembly((Flux<R>)new MonoFlattenIterable(this, (Function<? super Object, ? extends Iterable<?>>)mapper, Integer.MAX_VALUE, Queues.one()));
    }
    
    public final Flux<T> flux() {
        if (this instanceof Callable && !(this instanceof Fuseable.ScalarCallable)) {
            final Callable<T> thiz = (Callable<T>)this;
            return Flux.onAssembly(new FluxCallable<T>(thiz));
        }
        return Flux.from((Publisher<? extends T>)this);
    }
    
    public final Mono<Boolean> hasElement() {
        return onAssembly(new MonoHasElement(this));
    }
    
    public final <R> Mono<R> handle(final BiConsumer<? super T, SynchronousSink<R>> handler) {
        if (this instanceof Fuseable) {
            return onAssembly((Mono<R>)new MonoHandleFuseable(this, (BiConsumer<? super Object, SynchronousSink<Object>>)handler));
        }
        return onAssembly((Mono<R>)new MonoHandle(this, (BiConsumer<? super Object, SynchronousSink<Object>>)handler));
    }
    
    public final Mono<T> hide() {
        return onAssembly(new MonoHide(this));
    }
    
    public final Mono<T> ignoreElement() {
        return onAssembly(new MonoIgnoreElement(this));
    }
    
    public final Mono<T> log() {
        return this.log(null, Level.INFO, new SignalType[0]);
    }
    
    public final Mono<T> log(@Nullable final String category) {
        return this.log(category, Level.INFO, new SignalType[0]);
    }
    
    public final Mono<T> log(@Nullable final String category, final Level level, final SignalType... options) {
        return this.log(category, level, false, options);
    }
    
    public final Mono<T> log(@Nullable final String category, final Level level, final boolean showOperatorLine, final SignalType... options) {
        final SignalLogger<T> log = new SignalLogger<T>(this, category, level, showOperatorLine, options);
        if (this instanceof Fuseable) {
            return onAssembly(new MonoLogFuseable(this, (SignalPeek<Object>)log));
        }
        return onAssembly(new MonoLog(this, (SignalPeek<Object>)log));
    }
    
    public final Mono<T> log(final Logger logger) {
        return this.log(logger, Level.INFO, false, new SignalType[0]);
    }
    
    public final Mono<T> log(final Logger logger, final Level level, final boolean showOperatorLine, final SignalType... options) {
        final SignalLogger<T> log = new SignalLogger<T>((CorePublisher<T>)this, "IGNORED", level, showOperatorLine, s -> logger, options);
        if (this instanceof Fuseable) {
            return onAssembly(new MonoLogFuseable(this, (SignalPeek<Object>)log));
        }
        return onAssembly(new MonoLog(this, (SignalPeek<Object>)log));
    }
    
    public final <R> Mono<R> map(final Function<? super T, ? extends R> mapper) {
        if (this instanceof Fuseable) {
            return onAssembly((Mono<R>)new MonoMapFuseable(this, (Function<? super Object, ?>)mapper));
        }
        return onAssembly((Mono<R>)new MonoMap(this, (Function<? super Object, ?>)mapper));
    }
    
    public final <R> Mono<R> mapNotNull(final Function<? super T, ? extends R> mapper) {
        return this.handle((t, sink) -> {
            final Object r = mapper.apply(t);
            if (r != null) {
                sink.next(r);
            }
        });
    }
    
    public final Mono<Signal<T>> materialize() {
        return onAssembly(new MonoMaterialize((Mono<Object>)this));
    }
    
    public final Flux<T> mergeWith(final Publisher<? extends T> other) {
        return Flux.merge(this, other);
    }
    
    @Deprecated
    public final Mono<T> metrics() {
        if (!Metrics.isInstrumentationAvailable()) {
            return this;
        }
        if (this instanceof Fuseable) {
            return onAssembly(new MonoMetricsFuseable(this));
        }
        return onAssembly(new MonoMetrics(this));
    }
    
    public final Mono<T> name(final String name) {
        return MonoName.createOrAppend(this, name);
    }
    
    public final Mono<T> or(final Mono<? extends T> other) {
        if (this instanceof MonoFirstWithSignal) {
            final MonoFirstWithSignal<T> a = (MonoFirstWithSignal<T>)this;
            final Mono<T> result = a.orAdditionalSource(other);
            if (result != null) {
                return result;
            }
        }
        return firstWithSignal(this, other);
    }
    
    public final <U> Mono<U> ofType(final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz");
        return this.filter(o -> clazz.isAssignableFrom(o.getClass())).cast(clazz);
    }
    
    public final Mono<T> onErrorComplete() {
        return onAssembly(new MonoOnErrorReturn(this, null, null));
    }
    
    public final Mono<T> onErrorComplete(final Class<? extends Throwable> type) {
        Objects.requireNonNull(type, "type must not be null");
        return this.onErrorComplete(type::isInstance);
    }
    
    public final Mono<T> onErrorComplete(final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        return onAssembly(new MonoOnErrorReturn(this, predicate, null));
    }
    
    public final Mono<T> onErrorContinue(final BiConsumer<Throwable, Object> errorConsumer) {
        final BiConsumer<Throwable, Object> genericConsumer = errorConsumer;
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.resume(genericConsumer)));
    }
    
    public final <E extends Throwable> Mono<T> onErrorContinue(final Class<E> type, final BiConsumer<Throwable, Object> errorConsumer) {
        return this.onErrorContinue(type::isInstance, errorConsumer);
    }
    
    public final <E extends Throwable> Mono<T> onErrorContinue(final Predicate<E> errorPredicate, final BiConsumer<Throwable, Object> errorConsumer) {
        final Predicate<Throwable> genericPredicate = (Predicate<Throwable>)errorPredicate;
        final BiConsumer<Throwable, Object> genericErrorConsumer = errorConsumer;
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.resumeIf(genericPredicate, genericErrorConsumer)));
    }
    
    public final Mono<T> onErrorStop() {
        return this.contextWrite(Context.of("ru.elementcraft.commons.__libraries__.reactor.onNextError.localStrategy", OnNextFailureStrategy.stop()));
    }
    
    public final Mono<T> onErrorMap(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Throwable> mapper) {
        return this.onErrorResume(predicate, e -> error(mapper.apply(e)));
    }
    
    public final Mono<T> onErrorMap(final Function<? super Throwable, ? extends Throwable> mapper) {
        return this.onErrorResume(e -> error(mapper.apply(e)));
    }
    
    public final <E extends Throwable> Mono<T> onErrorMap(final Class<E> type, final Function<? super E, ? extends Throwable> mapper) {
        final Function<Throwable, Throwable> handler = (Function<Throwable, Throwable>)mapper;
        return this.onErrorMap(type::isInstance, handler);
    }
    
    public final Mono<T> onErrorResume(final Function<? super Throwable, ? extends Mono<? extends T>> fallback) {
        return onAssembly(new MonoOnErrorResume(this, fallback));
    }
    
    public final <E extends Throwable> Mono<T> onErrorResume(final Class<E> type, final Function<? super E, ? extends Mono<? extends T>> fallback) {
        Objects.requireNonNull(type, "type");
        final Function<? super Throwable, Mono<? extends T>> handler = (Function<? super Throwable, Mono<? extends T>>)fallback;
        return this.onErrorResume(type::isInstance, handler);
    }
    
    public final Mono<T> onErrorResume(final Predicate<? super Throwable> predicate, final Function<? super Throwable, ? extends Mono<? extends T>> fallback) {
        Objects.requireNonNull(predicate, "predicate");
        return this.onErrorResume(e -> predicate.test(e) ? fallback.apply(e) : error(e));
    }
    
    public final Mono<T> onErrorReturn(final T fallbackValue) {
        Objects.requireNonNull(fallbackValue, "fallbackValue must not be null");
        return onAssembly(new MonoOnErrorReturn(this, null, fallbackValue));
    }
    
    public final <E extends Throwable> Mono<T> onErrorReturn(final Class<E> type, final T fallbackValue) {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(fallbackValue, "fallbackValue must not be null");
        return this.onErrorReturn(type::isInstance, fallbackValue);
    }
    
    public final Mono<T> onErrorReturn(final Predicate<? super Throwable> predicate, final T fallbackValue) {
        Objects.requireNonNull(predicate, "predicate must not be null");
        Objects.requireNonNull(fallbackValue, "fallbackValue must not be null");
        return onAssembly(new MonoOnErrorReturn(this, predicate, fallbackValue));
    }
    
    public final Mono<T> onTerminateDetach() {
        return (Mono<T>)new MonoDetach(this);
    }
    
    public final <R> Mono<R> publish(final Function<? super Mono<T>, ? extends Mono<? extends R>> transform) {
        return onAssembly((Mono<R>)new MonoPublishMulticast(this, (Function<? super Mono<Object>, ? extends Mono<?>>)transform));
    }
    
    public final Mono<T> publishOn(final Scheduler scheduler) {
        if (this instanceof Callable) {
            if (this instanceof Fuseable.ScalarCallable) {
                try {
                    final T value = this.block();
                    return onAssembly(new MonoSubscribeOnValue<T>(value, scheduler));
                }
                catch (final Throwable t) {}
            }
            final Callable<T> c = (Callable<T>)this;
            return onAssembly(new MonoSubscribeOnCallable<T>((Callable<? extends T>)c, scheduler));
        }
        return onAssembly(new MonoPublishOn(this, scheduler));
    }
    
    public final Flux<T> repeat() {
        return this.repeat(Flux.ALWAYS_BOOLEAN_SUPPLIER);
    }
    
    public final Flux<T> repeat(final BooleanSupplier predicate) {
        return Flux.onAssembly(new MonoRepeatPredicate(this, predicate));
    }
    
    public final Flux<T> repeat(final long numRepeat) {
        if (numRepeat == 0L) {
            return this.flux();
        }
        return Flux.onAssembly(new MonoRepeat(this, numRepeat));
    }
    
    public final Flux<T> repeat(final long numRepeat, final BooleanSupplier predicate) {
        if (numRepeat < 0L) {
            throw new IllegalArgumentException("numRepeat >= 0 required");
        }
        if (numRepeat == 0L) {
            return this.flux();
        }
        return Flux.defer(() -> this.repeat(Flux.countingBooleanSupplier(predicate, numRepeat)));
    }
    
    public final Flux<T> repeatWhen(final Function<Flux<Long>, ? extends Publisher<?>> repeatFactory) {
        return Flux.onAssembly(new MonoRepeatWhen(this, repeatFactory));
    }
    
    public final Mono<T> repeatWhenEmpty(final Function<Flux<Long>, ? extends Publisher<?>> repeatFactory) {
        return this.repeatWhenEmpty(Integer.MAX_VALUE, repeatFactory);
    }
    
    public final Mono<T> repeatWhenEmpty(final int maxRepeat, final Function<Flux<Long>, ? extends Publisher<?>> repeatFactory) {
        return defer(() -> this.repeatWhen(o -> {
            if (maxRepeat == Integer.MAX_VALUE) {
                return (Publisher<?>)repeatFactory.apply(o.index().map(Tuple2::getT1));
            }
            else {
                return (Publisher<?>)repeatFactory.apply(o.index().map(Tuple2::getT1).take(maxRepeat, false).concatWith(Flux.error(() -> new IllegalStateException("Exceeded maximum number of repeats"))));
            }
        }).next());
    }
    
    public final Mono<T> retry() {
        return this.retry(Long.MAX_VALUE);
    }
    
    public final Mono<T> retry(final long numRetries) {
        return onAssembly(new MonoRetry(this, numRetries));
    }
    
    public final Mono<T> retryWhen(final Retry retrySpec) {
        return onAssembly(new MonoRetryWhen(this, retrySpec));
    }
    
    public final Mono<T> share() {
        if (this instanceof Fuseable.ScalarCallable) {
            return this;
        }
        if (this instanceof NextProcessor && ((NextProcessor)this).isRefCounted) {
            return this;
        }
        return new NextProcessor<T>((CorePublisher<? extends T>)this, true);
    }
    
    public final Mono<T> single() {
        if (!(this instanceof Callable)) {
            return onAssembly(new MonoSingleMono(this));
        }
        if (!(this instanceof Fuseable.ScalarCallable)) {
            final Callable<T> thiz = (Callable<T>)this;
            return onAssembly(new MonoSingleCallable<T>((Callable<? extends T>)thiz));
        }
        final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable<T>)this;
        T v;
        try {
            v = scalarCallable.call();
        }
        catch (final Exception e) {
            return error(Exceptions.unwrap(e));
        }
        if (v == null) {
            return error(new NoSuchElementException("Source was a (constant) empty"));
        }
        return just(v);
    }
    
    public final Mono<Optional<T>> singleOptional() {
        if (!(this instanceof Callable)) {
            return onAssembly(new MonoSingleOptional(this));
        }
        if (this instanceof Fuseable.ScalarCallable) {
            final Fuseable.ScalarCallable<T> scalarCallable = (Fuseable.ScalarCallable<T>)this;
            T v;
            try {
                v = scalarCallable.call();
            }
            catch (final Exception e) {
                return error(Exceptions.unwrap(e));
            }
            return just(Optional.ofNullable(v));
        }
        final Callable<T> thiz = (Callable<T>)this;
        return onAssembly(new MonoSingleOptionalCallable(thiz));
    }
    
    public final Disposable subscribe() {
        if (this instanceof NextProcessor) {
            final NextProcessor<T> s = (NextProcessor<T>)this;
            if (s.source != null && !s.isRefCounted) {
                s.subscribe(new LambdaMonoSubscriber<Object>(null, null, null, null, null));
                s.connect();
                return s;
            }
        }
        return this.subscribeWith(new LambdaMonoSubscriber(null, null, null, null, null));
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
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Consumer<? super Subscription> subscriptionConsumer) {
        return this.subscribeWith(new LambdaMonoSubscriber(consumer, errorConsumer, completeConsumer, subscriptionConsumer, null));
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Context initialContext) {
        return this.subscribeWith(new LambdaMonoSubscriber(consumer, errorConsumer, completeConsumer, null, initialContext));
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
    
    public final Mono<T> subscribeOn(final Scheduler scheduler) {
        if (this instanceof Callable) {
            if (this instanceof Fuseable.ScalarCallable) {
                try {
                    final T value = this.block();
                    return onAssembly(new MonoSubscribeOnValue<T>(value, scheduler));
                }
                catch (final Throwable t) {}
            }
            final Callable<T> c = (Callable<T>)this;
            return onAssembly(new MonoSubscribeOnCallable<T>((Callable<? extends T>)c, scheduler));
        }
        return onAssembly(new MonoSubscribeOn(this, scheduler));
    }
    
    public final <E extends Subscriber<? super T>> E subscribeWith(final E subscriber) {
        this.subscribe(subscriber);
        return subscriber;
    }
    
    public final Mono<T> switchIfEmpty(final Mono<? extends T> alternate) {
        return onAssembly(new MonoSwitchIfEmpty(this, alternate));
    }
    
    public final Mono<T> tag(final String key, final String value) {
        return MonoName.createOrAppend(this, key, value);
    }
    
    public final Mono<T> take(final Duration duration) {
        return this.take(duration, Schedulers.parallel());
    }
    
    public final Mono<T> take(final Duration duration, final Scheduler timer) {
        return this.takeUntilOther(delay(duration, timer));
    }
    
    public final Mono<T> takeUntilOther(final Publisher<?> other) {
        return onAssembly((Mono<T>)new MonoTakeUntilOther(this, (Publisher<Object>)other));
    }
    
    public final Mono<T> tap(final Supplier<SignalListener<T>> simpleListenerGenerator) {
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
    
    public final Mono<T> tap(final Function<ContextView, SignalListener<T>> listenerGenerator) {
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
    
    public final Mono<T> tap(final SignalListenerFactory<T, ?> listenerFactory) {
        if (ContextPropagationSupport.shouldPropagateContextToThreadLocals()) {
            return onAssembly((Mono<T>)new MonoTapRestoringThreadLocals(this, (SignalListenerFactory<Object, Object>)listenerFactory));
        }
        if (this instanceof Fuseable) {
            return onAssembly((Mono<T>)new MonoTapFuseable(this, (SignalListenerFactory<Object, Object>)listenerFactory));
        }
        return onAssembly((Mono<T>)new MonoTap(this, (SignalListenerFactory<Object, Object>)listenerFactory));
    }
    
    public final Mono<Void> then() {
        return empty((Publisher<Object>)this);
    }
    
    public final <V> Mono<V> then(final Mono<V> other) {
        if (this instanceof MonoIgnoreThen) {
            final MonoIgnoreThen<T> a = (MonoIgnoreThen<T>)this;
            return a.shift(other);
        }
        return onAssembly(new MonoIgnoreThen<V>(new Publisher[] { this }, other));
    }
    
    public final <V> Mono<V> thenReturn(final V value) {
        return this.then((Mono<V>)just((V)value));
    }
    
    public final Mono<Void> thenEmpty(final Publisher<Void> other) {
        return this.then(fromDirect((Publisher<? extends Void>)other));
    }
    
    public final <V> Flux<V> thenMany(final Publisher<V> other) {
        final Flux<V> concat = Flux.concat(this.ignoreElement(), other);
        return Flux.onAssembly(concat);
    }
    
    public final Mono<Timed<T>> timed() {
        return this.timed(Schedulers.parallel());
    }
    
    public final Mono<Timed<T>> timed(final Scheduler clock) {
        return onAssembly(new MonoTimed(this, clock));
    }
    
    public final Mono<T> timeout(final Duration timeout) {
        return this.timeout(timeout, Schedulers.parallel());
    }
    
    public final Mono<T> timeout(final Duration timeout, final Mono<? extends T> fallback) {
        return this.timeout(timeout, fallback, Schedulers.parallel());
    }
    
    public final Mono<T> timeout(final Duration timeout, final Scheduler timer) {
        return this.timeout(timeout, null, timer);
    }
    
    public final Mono<T> timeout(final Duration timeout, @Nullable final Mono<? extends T> fallback, final Scheduler timer) {
        final Mono<Long> _timer = delay(timeout, timer).onErrorReturn(0L);
        if (fallback == null) {
            return onAssembly((Mono<T>)new MonoTimeout(this, (Publisher<Object>)_timer, timeout.toMillis() + "ms"));
        }
        return onAssembly((Mono<T>)new MonoTimeout(this, (Publisher<Object>)_timer, fallback));
    }
    
    public final <U> Mono<T> timeout(final Publisher<U> firstTimeout) {
        return onAssembly((Mono<T>)new MonoTimeout(this, (Publisher<Object>)firstTimeout, "first signal from a Publisher"));
    }
    
    public final <U> Mono<T> timeout(final Publisher<U> firstTimeout, final Mono<? extends T> fallback) {
        return onAssembly((Mono<T>)new MonoTimeout(this, (Publisher<Object>)firstTimeout, fallback));
    }
    
    public final Mono<Tuple2<Long, T>> timestamp() {
        return this.timestamp(Schedulers.parallel());
    }
    
    public final Mono<Tuple2<Long, T>> timestamp(final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler");
        return this.map(d -> Tuples.of(scheduler.now(TimeUnit.MILLISECONDS), d));
    }
    
    public final CompletableFuture<T> toFuture() {
        return this.subscribeWith(new MonoToCompletableFuture(false));
    }
    
    public final <V> Mono<V> transform(Function<? super Mono<T>, ? extends Publisher<V>> transformer) {
        if (Hooks.DETECT_CONTEXT_LOSS) {
            transformer = (Function<? super Mono<T>, ? extends Publisher<V>>)new ContextTrackingFunctionWrapper((Function<? super Publisher<Object>, ? extends Publisher<Object>>)transformer);
        }
        return onAssembly(from((Publisher<? extends V>)transformer.apply(this)));
    }
    
    public final <V> Mono<V> transformDeferred(final Function<? super Mono<T>, ? extends Publisher<V>> transformer) {
        return defer(() -> {
            if (Hooks.DETECT_CONTEXT_LOSS) {
                final Mono<Object> result = from((Publisher<?>)new ContextTrackingFunctionWrapper(transformer).apply((Publisher)this));
                return result;
            }
            else {
                return from((Publisher<?>)transformer.apply(this));
            }
        });
    }
    
    public final <V> Mono<V> transformDeferredContextual(final BiFunction<? super Mono<T>, ? super ContextView, ? extends Publisher<V>> transformer) {
        return deferContextual(ctxView -> {
            if (Hooks.DETECT_CONTEXT_LOSS) {
                final ContextTrackingFunctionWrapper<T, Object> wrapper = new ContextTrackingFunctionWrapper<T, Object>(publisher -> transformer.apply(wrap((Publisher<Object>)publisher, false), ctxView), transformer.toString());
                return wrap(wrapper.apply((Publisher<T>)this), true);
            }
            else {
                return from((Publisher<?>)transformer.apply(this, ctxView));
            }
        });
    }
    
    public final <T2> Mono<Tuple2<T, T2>> zipWhen(final Function<T, Mono<? extends T2>> rightGenerator) {
        return (Mono<Tuple2<T, T2>>)this.zipWhen((Function<T, Mono<?>>)rightGenerator, Tuples::of);
    }
    
    public final <T2, O> Mono<O> zipWhen(final Function<T, Mono<? extends T2>> rightGenerator, final BiFunction<T, T2, O> combinator) {
        Objects.requireNonNull(rightGenerator, "rightGenerator function is mandatory to get the right-hand side Mono");
        Objects.requireNonNull(combinator, "combinator function is mandatory to combine results from both Monos");
        return this.flatMap(t -> rightGenerator.apply(t).map(t2 -> combinator.apply(t, t2)));
    }
    
    public final <T2> Mono<Tuple2<T, T2>> zipWith(final Mono<? extends T2> other) {
        return this.zipWith((Mono<?>)other, (BiFunction<? super T, ? super Object, ? extends Tuple2<T, T2>>)Flux.tuple2Function());
    }
    
    public final <T2, O> Mono<O> zipWith(final Mono<? extends T2> other, final BiFunction<? super T, ? super T2, ? extends O> combinator) {
        if (this instanceof MonoZip) {
            final MonoZip<T, O> o = (MonoZip<T, O>)this;
            final Mono<O> result = o.zipAdditionalSource(other, combinator);
            if (result != null) {
                return result;
            }
        }
        return zip((Mono<?>)this, (Mono<?>)other, (BiFunction<? super Object, ? super Object, ? extends O>)combinator);
    }
    
    protected static <T> Mono<T> onAssembly(Mono<T> source) {
        final Function<Publisher, Publisher> hook = Hooks.onEachOperatorHook;
        if (hook != null) {
            source = hook.apply(source);
        }
        if (Hooks.GLOBAL_TRACE) {
            final FluxOnAssembly.AssemblySnapshot stacktrace = new FluxOnAssembly.AssemblySnapshot(null, Traces.callSiteSupplierFactory.get());
            source = (Mono)Hooks.addAssemblyInfo(source, stacktrace);
        }
        return source;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    static <T> Mono<Void> empty(final Publisher<T> source) {
        final Mono<Void> then = ignoreElements((Publisher<Void>)source);
        return then;
    }
    
    static <T> Mono<T> doOnSignal(final Mono<T> source, @Nullable final Consumer<? super Subscription> onSubscribe, @Nullable final Consumer<? super T> onNext, @Nullable final LongConsumer onRequest, @Nullable final Runnable onCancel) {
        if (source instanceof Fuseable) {
            return onAssembly(new MonoPeekFuseable(source, onSubscribe, (Consumer<? super Object>)onNext, onRequest, onCancel));
        }
        return onAssembly(new MonoPeek(source, onSubscribe, (Consumer<? super Object>)onNext, onRequest, onCancel));
    }
    
    static <T> Mono<T> doOnTerminalSignal(final Mono<T> source, @Nullable final Consumer<? super T> onSuccess, @Nullable final Consumer<? super Throwable> onError, @Nullable final BiConsumer<? super T, Throwable> onAfterTerminate) {
        return onAssembly(new MonoPeekTerminal(source, (Consumer<? super Object>)onSuccess, onError, (BiConsumer<? super Object, Throwable>)onAfterTerminate));
    }
    
    static <T> Mono<T> wrap(final Publisher<T> source, final boolean enforceMonoContract) {
        final boolean shouldWrap = ContextPropagationSupport.shouldWrapPublisher(source);
        if (source instanceof Mono) {
            if (!shouldWrap) {
                return (Mono)source;
            }
            return ContextPropagation.monoRestoreThreadLocals((Mono<? extends T>)(Mono)source);
        }
        else if (source instanceof FluxSourceMono || source instanceof FluxSourceMonoFuseable) {
            final Mono<T> extracted = (Mono<T>)((FluxFromMonoOperator)source).source;
            final boolean shouldWrapExtracted = ContextPropagationSupport.shouldWrapPublisher(extracted);
            if (!shouldWrapExtracted) {
                return extracted;
            }
            return ContextPropagation.monoRestoreThreadLocals((Mono<? extends T>)extracted);
        }
        else {
            if (source instanceof Flux && source instanceof Callable) {
                final Callable<T> m = (Callable)source;
                return Flux.wrapToMono(m);
            }
            Mono<T> target;
            if (enforceMonoContract) {
                if (source instanceof Flux) {
                    target = (Mono<T>)new MonoNext((Flux)source);
                }
                else {
                    target = new MonoFromPublisher<T>((Publisher<? extends T>)source);
                }
            }
            else if (source instanceof Flux && source instanceof Fuseable) {
                target = (Mono<T>)new MonoSourceFluxFuseable((Flux)source);
            }
            else if (source instanceof Flux) {
                target = (Mono<T>)new MonoSourceFlux((Flux)source);
            }
            else if (source instanceof Fuseable) {
                target = new MonoSourceFuseable<T>((Publisher<? extends T>)source);
            }
            else {
                target = new MonoSource<T>((Publisher<? extends T>)source);
            }
            if (shouldWrap) {
                return ContextPropagation.monoRestoreThreadLocals((Mono<? extends T>)target);
            }
            return target;
        }
    }
    
    static <T> BiPredicate<? super T, ? super T> equalsBiPredicate() {
        return Mono.EQUALS_BIPREDICATE;
    }
    
    static {
        EQUALS_BIPREDICATE = Object::equals;
    }
}
