// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.logging.Level;
import java.util.function.Predicate;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.Objects;
import java.util.Queue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.util.concurrent.Queues;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Schedulers;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;

public abstract class ParallelFlux<T> implements CorePublisher<T>
{
    static <T> ParallelFlux<T> from(final ParallelFlux<T> source) {
        if (ContextPropagationSupport.shouldWrapPublisher(source)) {
            return new ParallelFluxRestoringThreadLocals<T>((ParallelFlux<? extends T>)source);
        }
        return source;
    }
    
    public static <T> ParallelFlux<T> from(final Publisher<? extends T> source) {
        return from(source, Schedulers.DEFAULT_POOL_SIZE, Queues.SMALL_BUFFER_SIZE, Queues.small());
    }
    
    public static <T> ParallelFlux<T> from(final Publisher<? extends T> source, final int parallelism) {
        return from(source, parallelism, Queues.SMALL_BUFFER_SIZE, Queues.small());
    }
    
    public static <T> ParallelFlux<T> from(final Publisher<? extends T> source, final int parallelism, final int prefetch, final Supplier<Queue<T>> queueSupplier) {
        Objects.requireNonNull(queueSupplier, "queueSupplier");
        Objects.requireNonNull(source, "source");
        return onAssembly(new ParallelSource<T>(source, parallelism, prefetch, queueSupplier));
    }
    
    @SafeVarargs
    public static <T> ParallelFlux<T> from(final Publisher<T>... publishers) {
        return onAssembly(new ParallelArraySource<T>(publishers));
    }
    
    public final <U> U as(final Function<? super ParallelFlux<T>, U> converter) {
        return converter.apply(this);
    }
    
    public final ParallelFlux<T> checkpoint() {
        final FluxOnAssembly.AssemblySnapshot stacktrace = new FluxOnAssembly.CheckpointHeavySnapshot(null, Traces.callSiteSupplierFactory.get());
        return new ParallelFluxOnAssembly<T>(this, stacktrace);
    }
    
    public final ParallelFlux<T> checkpoint(final String description) {
        return new ParallelFluxOnAssembly<T>(this, new FluxOnAssembly.CheckpointLightSnapshot(description));
    }
    
    public final ParallelFlux<T> checkpoint(final String description, final boolean forceStackTrace) {
        FluxOnAssembly.AssemblySnapshot stacktrace;
        if (!forceStackTrace) {
            stacktrace = new FluxOnAssembly.CheckpointLightSnapshot(description);
        }
        else {
            stacktrace = new FluxOnAssembly.CheckpointHeavySnapshot(description, Traces.callSiteSupplierFactory.get());
        }
        return new ParallelFluxOnAssembly<T>(this, stacktrace);
    }
    
    public final <C> ParallelFlux<C> collect(final Supplier<? extends C> collectionSupplier, final BiConsumer<? super C, ? super T> collector) {
        return onAssembly((ParallelFlux<C>)new ParallelCollect(this, collectionSupplier, (BiConsumer<? super Object, ? super Object>)collector));
    }
    
    public final Mono<List<T>> collectSortedList(final Comparator<? super T> comparator) {
        return this.collectSortedList(comparator, 16);
    }
    
    public final Mono<List<T>> collectSortedList(final Comparator<? super T> comparator, final int capacityHint) {
        final int ch = capacityHint / this.parallelism() + 1;
        final ParallelFlux<List<T>> railReduced = this.reduce(() -> new ArrayList(ch), (a, b) -> {
            a.add(b);
            return a;
        });
        final ParallelFlux<List<T>> railSorted = (ParallelFlux<List<T>>)railReduced.map(list -> {
            list.sort(comparator);
            return list;
        });
        final Mono<List<T>> merged = (Mono<List<T>>)railSorted.reduce((a, b) -> sortedMerger(a, (List<Object>)b, comparator));
        return merged;
    }
    
    public final <R> ParallelFlux<R> concatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMap(mapper, 2, FluxConcatMap.ErrorMode.IMMEDIATE);
    }
    
    public final <R> ParallelFlux<R> concatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
        return this.concatMap(mapper, prefetch, FluxConcatMap.ErrorMode.IMMEDIATE);
    }
    
    public final <R> ParallelFlux<R> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMap(mapper, 2, FluxConcatMap.ErrorMode.END);
    }
    
    public final ParallelFlux<T> doAfterTerminate(final Runnable afterTerminate) {
        Objects.requireNonNull(afterTerminate, "afterTerminate");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, afterTerminate, (Consumer<? super Subscription>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnCancel(final Runnable onCancel) {
        Objects.requireNonNull(onCancel, "onCancel");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (Consumer<? super Subscription>)null, (LongConsumer)null, onCancel);
    }
    
    public final ParallelFlux<T> doOnComplete(final Runnable onComplete) {
        Objects.requireNonNull(onComplete, "onComplete");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, onComplete, (Runnable)null, (Consumer<? super Subscription>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnEach(final Consumer<? super Signal<T>> signalConsumer) {
        Objects.requireNonNull(signalConsumer, "signalConsumer");
        return onAssembly(new ParallelDoOnEach<T>(this, (ctx, v) -> signalConsumer.accept(Signal.next(v, ctx)), (ctx, e) -> signalConsumer.accept(Signal.error(e, ctx)), ctx -> signalConsumer.accept(Signal.complete(ctx))));
    }
    
    public final ParallelFlux<T> doOnError(final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, onError, (Runnable)null, (Runnable)null, (Consumer<? super Subscription>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnSubscribe(final Consumer<? super Subscription> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, onSubscribe, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnNext(final Consumer<? super T> onNext) {
        Objects.requireNonNull(onNext, "onNext");
        return doOnSignal(this, onNext, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (Consumer<? super Subscription>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnRequest(final LongConsumer onRequest) {
        Objects.requireNonNull(onRequest, "onRequest");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, (Consumer<? super Throwable>)null, (Runnable)null, (Runnable)null, (Consumer<? super Subscription>)null, onRequest, (Runnable)null);
    }
    
    public final ParallelFlux<T> doOnTerminate(final Runnable onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate");
        return doOnSignal(this, (Consumer<? super T>)null, (Consumer<? super T>)null, e -> onTerminate.run(), onTerminate, (Runnable)null, (Consumer<? super Subscription>)null, (LongConsumer)null, (Runnable)null);
    }
    
    public final ParallelFlux<T> filter(final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate");
        return onAssembly(new ParallelFilter<T>(this, predicate));
    }
    
    public final <R> ParallelFlux<R> flatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.flatMap(mapper, false, Integer.MAX_VALUE, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> ParallelFlux<R> flatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError) {
        return this.flatMap(mapper, delayError, Integer.MAX_VALUE, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> ParallelFlux<R> flatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency) {
        return this.flatMap(mapper, delayError, maxConcurrency, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final <R> ParallelFlux<R> flatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayError, final int maxConcurrency, final int prefetch) {
        return onAssembly((ParallelFlux<R>)new ParallelFlatMap((ParallelFlux<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, delayError, maxConcurrency, Queues.get(maxConcurrency), prefetch, Queues.get(prefetch)));
    }
    
    public final Flux<GroupedFlux<Integer, T>> groups() {
        return Flux.onAssembly(new ParallelGroup(this));
    }
    
    public final ParallelFlux<T> hide() {
        return new ParallelFluxHide<T>(this);
    }
    
    public final ParallelFlux<T> log() {
        return this.log(null, Level.INFO, new SignalType[0]);
    }
    
    public final ParallelFlux<T> log(@Nullable final String category) {
        return this.log(category, Level.INFO, new SignalType[0]);
    }
    
    public final ParallelFlux<T> log(@Nullable final String category, final Level level, final SignalType... options) {
        return this.log(category, level, false, options);
    }
    
    public final ParallelFlux<T> log(@Nullable final String category, final Level level, final boolean showOperatorLine, final SignalType... options) {
        return onAssembly(new ParallelLog<T>(this, new SignalLogger<T>(this, category, level, showOperatorLine, options)));
    }
    
    public final <U> ParallelFlux<U> map(final Function<? super T, ? extends U> mapper) {
        Objects.requireNonNull(mapper, "mapper");
        return onAssembly((ParallelFlux<U>)new ParallelMap((ParallelFlux<Object>)this, (Function<? super Object, ?>)mapper));
    }
    
    public final ParallelFlux<T> name(final String name) {
        return ParallelFluxName.createOrAppend(this, name);
    }
    
    public final Flux<T> ordered(final Comparator<? super T> comparator) {
        return this.ordered(comparator, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> ordered(final Comparator<? super T> comparator, final int prefetch) {
        return new ParallelMergeOrdered<T>((ParallelFlux<? extends T>)this, prefetch, comparator);
    }
    
    public abstract int parallelism();
    
    public final Mono<T> reduce(final BiFunction<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer");
        return Mono.onAssembly(new ParallelMergeReduce<T>((ParallelFlux<? extends T>)this, reducer));
    }
    
    public final <R> ParallelFlux<R> reduce(final Supplier<R> initialSupplier, final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(initialSupplier, "initialSupplier");
        Objects.requireNonNull(reducer, "reducer");
        return onAssembly((ParallelFlux<R>)new ParallelReduceSeed(this, (Supplier<Object>)initialSupplier, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    public final ParallelFlux<T> runOn(final Scheduler scheduler) {
        return this.runOn(scheduler, Queues.SMALL_BUFFER_SIZE);
    }
    
    public final ParallelFlux<T> runOn(final Scheduler scheduler, final int prefetch) {
        Objects.requireNonNull(scheduler, "scheduler");
        return onAssembly(new ParallelRunOn<T>((ParallelFlux<? extends T>)this, scheduler, prefetch, Queues.get(prefetch)));
    }
    
    public final Flux<T> sequential() {
        return this.sequential(Queues.SMALL_BUFFER_SIZE);
    }
    
    public final Flux<T> sequential(final int prefetch) {
        return Flux.onAssembly(new ParallelMergeSequential<T>((ParallelFlux<? extends T>)this, prefetch, Queues.get(prefetch)));
    }
    
    public final Flux<T> sorted(final Comparator<? super T> comparator) {
        return this.sorted(comparator, 16);
    }
    
    public final Flux<T> sorted(final Comparator<? super T> comparator, final int capacityHint) {
        final int ch = capacityHint / this.parallelism() + 1;
        final ParallelFlux<List<T>> railReduced = this.reduce(() -> new ArrayList(ch), (a, b) -> {
            a.add(b);
            return a;
        });
        final ParallelFlux<List<T>> railSorted = (ParallelFlux<List<T>>)railReduced.map(list -> {
            list.sort(comparator);
            return list;
        });
        return Flux.onAssembly(new ParallelMergeSort<T>(railSorted, comparator));
    }
    
    public abstract void subscribe(final CoreSubscriber<? super T>[] p0);
    
    public final Disposable subscribe() {
        return this.subscribe(null, null, null);
    }
    
    public final Disposable subscribe(final Consumer<? super T> onNext) {
        return this.subscribe(onNext, null, null);
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> onNext, final Consumer<? super Throwable> onError) {
        return this.subscribe(onNext, onError, null);
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete) {
        return this.subscribe(onNext, onError, onComplete, null, null);
    }
    
    @Override
    public final void subscribe(final CoreSubscriber<? super T> s) {
        final FluxHide.SuppressFuseableSubscriber<T> subscriber = new FluxHide.SuppressFuseableSubscriber<T>(Operators.toCoreSubscriber((Subscriber<? super Object>)s));
        this.sequential().subscribe(Operators.toCoreSubscriber((Subscriber<? super Object>)subscriber));
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Consumer<? super Subscription> onSubscribe) {
        return this.subscribe(onNext, onError, onComplete, onSubscribe, null);
    }
    
    public final Disposable subscribe(@Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Context initialContext) {
        return this.subscribe(onNext, onError, onComplete, null, initialContext);
    }
    
    final Disposable subscribe(@Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Consumer<? super Subscription> onSubscribe, @Nullable final Context initialContext) {
        final CorePublisher<T> publisher = Operators.onLastAssembly((CorePublisher<T>)this);
        if (publisher instanceof ParallelFlux) {
            final LambdaSubscriber<? super T>[] subscribers = new LambdaSubscriber[this.parallelism()];
            for (int i = 0; i < subscribers.length; subscribers[i++] = new LambdaSubscriber<Object>(onNext, onError, onComplete, onSubscribe, initialContext)) {}
            ((ParallelFlux)publisher).subscribe(subscribers);
            return Disposables.composite((Disposable[])subscribers);
        }
        final LambdaSubscriber<? super T> subscriber = new LambdaSubscriber<Object>(onNext, onError, onComplete, onSubscribe, initialContext);
        publisher.subscribe(Operators.toCoreSubscriber(new FluxHide.SuppressFuseableSubscriber<Object>((CoreSubscriber<? super Object>)subscriber)));
        return subscriber;
    }
    
    @Override
    public final void subscribe(final Subscriber<? super T> s) {
        final FluxHide.SuppressFuseableSubscriber<T> subscriber = new FluxHide.SuppressFuseableSubscriber<T>(Operators.toCoreSubscriber((Subscriber<? super Object>)s));
        Operators.onLastAssembly(this.sequential()).subscribe(Operators.toCoreSubscriber((Subscriber<? super Object>)subscriber));
    }
    
    public final ParallelFlux<T> tag(final String key, final String value) {
        return ParallelFluxName.createOrAppend(this, key, value);
    }
    
    public final Mono<Void> then() {
        return Mono.onAssembly((Mono<Void>)new ParallelThen(this));
    }
    
    public final <U> ParallelFlux<U> transform(final Function<? super ParallelFlux<T>, ParallelFlux<U>> composer) {
        return onAssembly((ParallelFlux<U>)this.as((Function<? super ParallelFlux<T>, ParallelFlux<T>>)composer));
    }
    
    public final <U> ParallelFlux<U> transformGroups(final Function<? super GroupedFlux<Integer, T>, ? extends Publisher<? extends U>> composer) {
        if (this.getPrefetch() > -1) {
            return from((Publisher<? extends U>)this.groups().flatMap((Function<? super GroupedFlux<Integer, T>, ? extends Publisher<?>>)composer::apply), this.parallelism(), this.getPrefetch(), Queues.small());
        }
        return from((Publisher<? extends U>)this.groups().flatMap((Function<? super GroupedFlux<Integer, T>, ? extends Publisher<?>>)composer::apply), this.parallelism());
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    protected final boolean validate(final Subscriber<?>[] subscribers) {
        final int p = this.parallelism();
        if (subscribers.length != p) {
            final IllegalArgumentException iae = new IllegalArgumentException("parallelism = " + p + ", subscribers = " + subscribers.length);
            for (final Subscriber<?> s : subscribers) {
                Operators.error(s, iae);
            }
            return false;
        }
        return true;
    }
    
    final <R> ParallelFlux<R> concatMap(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, final FluxConcatMap.ErrorMode errorMode) {
        return onAssembly((ParallelFlux<R>)new ParallelConcatMap((ParallelFlux<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, Queues.get(prefetch), prefetch, errorMode));
    }
    
    final <R> ParallelFlux<R> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayUntilEnd, final int prefetch) {
        return this.concatMap(mapper, prefetch, delayUntilEnd ? FluxConcatMap.ErrorMode.END : FluxConcatMap.ErrorMode.BOUNDARY);
    }
    
    final <R> ParallelFlux<R> concatMapDelayError(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
        return this.concatMap(mapper, prefetch, FluxConcatMap.ErrorMode.END);
    }
    
    public int getPrefetch() {
        return -1;
    }
    
    protected static <T> ParallelFlux<T> onAssembly(ParallelFlux<T> source) {
        final Function<Publisher, Publisher> hook = Hooks.onEachOperatorHook;
        if (hook != null) {
            source = hook.apply(source);
        }
        if (Hooks.GLOBAL_TRACE) {
            final FluxOnAssembly.AssemblySnapshot stacktrace = new FluxOnAssembly.AssemblySnapshot(null, Traces.callSiteSupplierFactory.get());
            source = (ParallelFlux)Hooks.addAssemblyInfo(source, stacktrace);
        }
        return source;
    }
    
    static <T> ParallelFlux<T> doOnSignal(final ParallelFlux<T> source, @Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super T> onAfterNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Runnable onAfterTerminate, @Nullable final Consumer<? super Subscription> onSubscribe, @Nullable final LongConsumer onRequest, @Nullable final Runnable onCancel) {
        return onAssembly(new ParallelPeek<T>(source, onNext, onAfterNext, onError, onComplete, onAfterTerminate, onSubscribe, onRequest, onCancel));
    }
    
    static final <T> List<T> sortedMerger(final List<T> a, final List<T> b, final Comparator<? super T> comparator) {
        final int n = a.size() + b.size();
        if (n == 0) {
            return new ArrayList<T>();
        }
        final List<T> both = new ArrayList<T>(n);
        final Iterator<T> at = a.iterator();
        final Iterator<T> bt = b.iterator();
        T s1 = at.hasNext() ? at.next() : null;
        T s2 = bt.hasNext() ? bt.next() : null;
        while (s1 != null && s2 != null) {
            if (comparator.compare((Object)s1, (Object)s2) < 0) {
                both.add(s1);
                s1 = (at.hasNext() ? at.next() : null);
            }
            else {
                both.add(s2);
                s2 = (bt.hasNext() ? bt.next() : null);
            }
        }
        if (s1 != null) {
            both.add(s1);
            while (at.hasNext()) {
                both.add(at.next());
            }
        }
        else if (s2 != null) {
            both.add(s2);
            while (bt.hasNext()) {
                both.add(bt.next());
            }
        }
        return both;
    }
}
