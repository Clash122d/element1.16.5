// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.CompletionStageConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.CompletableFromCompletionStage;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.TestObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDisposeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableToSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.FutureMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableTimeout;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableTakeUntilCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableSubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DisposableAutoReleaseMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.CallbackCompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.EmptyCompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableHide;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.SafeCompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDetach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableOnErrorReturn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableResumeNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableOnErrorComplete;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableObserveOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMaterialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableLift;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDoFinally;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletablePeek;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDoOnEvent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDelay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableCache;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingDisposableMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableAndThenCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDelayWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelayWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.CompletableAndThenPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.CompletableAndThenObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableUsing;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapCompletablePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableTimer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableNever;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMergeDelayErrorIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMergeArrayDelayError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMerge;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMergeIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableMergeArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromRunnable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeIgnoreElementCompletable;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromCallable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromAction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableErrorSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableDefer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromUnsafeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableConcat;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableConcatIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableConcatArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableAmb;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public abstract class Completable implements CompletableSource
{
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static Completable ambArray(@NonNull final CompletableSource... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        if (sources.length == 1) {
            return wrap(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new CompletableAmb(sources, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable amb(@NonNull final Iterable<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableAmb(null, sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable complete() {
        return RxJavaPlugins.onAssembly(CompletableEmpty.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static Completable concatArray(@NonNull final CompletableSource... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        if (sources.length == 1) {
            return wrap(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new CompletableConcatArray(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static Completable concatArrayDelayError(@NonNull final CompletableSource... sources) {
        return Flowable.fromArray(sources).concatMapCompletableDelayError(Functions.identity(), true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable concat(@NonNull final Iterable<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableConcatIterable(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable concat(@NonNull final Publisher<? extends CompletableSource> sources) {
        return concat(sources, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable concat(@NonNull final Publisher<? extends CompletableSource> sources, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new CompletableConcat(sources, prefetch));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable concatDelayError(@NonNull final Iterable<? extends CompletableSource> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapCompletableDelayError((Function<? super Object, ? extends CompletableSource>)Functions.identity());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable concatDelayError(@NonNull final Publisher<? extends CompletableSource> sources) {
        return concatDelayError(sources, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable concatDelayError(@NonNull final Publisher<? extends CompletableSource> sources, final int prefetch) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapCompletableDelayError((Function<? super Object, ? extends CompletableSource>)Functions.identity(), true, prefetch);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable create(@NonNull final CompletableOnSubscribe source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new CompletableCreate(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Single<Boolean> sequenceEqual(@NonNull final CompletableSource source1, @NonNull final CompletableSource source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArrayDelayError(source1, source2).andThen(Single.just(true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable unsafeCreate(@NonNull final CompletableSource onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof Completable) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return RxJavaPlugins.onAssembly(new CompletableFromUnsafeSource(onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable defer(@NonNull final Supplier<? extends CompletableSource> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new CompletableDefer(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable error(@NonNull final Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new CompletableErrorSupplier(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable error(@NonNull final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return RxJavaPlugins.onAssembly(new CompletableError(throwable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromAction(@NonNull final Action action) {
        Objects.requireNonNull(action, "action is null");
        return RxJavaPlugins.onAssembly(new CompletableFromAction(action));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromCallable(@NonNull final Callable<?> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return RxJavaPlugins.onAssembly(new CompletableFromCallable(callable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromFuture(@NonNull final Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return fromAction(Functions.futureAction(future));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Completable fromMaybe(@NonNull final MaybeSource<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return RxJavaPlugins.onAssembly(new MaybeIgnoreElementCompletable<Object>(maybe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromRunnable(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return RxJavaPlugins.onAssembly(new CompletableFromRunnable(run));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Completable fromObservable(@NonNull final ObservableSource<T> observable) {
        Objects.requireNonNull(observable, "observable is null");
        return RxJavaPlugins.onAssembly(new CompletableFromObservable<Object>(observable));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Completable fromPublisher(@NonNull final Publisher<T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return RxJavaPlugins.onAssembly(new CompletableFromPublisher<Object>(publisher));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Completable fromSingle(@NonNull final SingleSource<T> single) {
        Objects.requireNonNull(single, "single is null");
        return RxJavaPlugins.onAssembly(new CompletableFromSingle<Object>(single));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromSupplier(@NonNull final Supplier<?> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new CompletableFromSupplier(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static Completable mergeArray(@NonNull final CompletableSource... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return complete();
        }
        if (sources.length == 1) {
            return wrap(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new CompletableMergeArray(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable merge(@NonNull final Iterable<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableMergeIterable(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public static Completable merge(@NonNull final Publisher<? extends CompletableSource> sources) {
        return merge0(sources, Integer.MAX_VALUE, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable merge(@NonNull final Publisher<? extends CompletableSource> sources, final int maxConcurrency) {
        return merge0(sources, maxConcurrency, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    private static Completable merge0(@NonNull final Publisher<? extends CompletableSource> sources, final int maxConcurrency, final boolean delayErrors) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly(new CompletableMerge(sources, maxConcurrency, delayErrors));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static Completable mergeArrayDelayError(@NonNull final CompletableSource... sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableMergeArrayDelayError(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable mergeDelayError(@NonNull final Iterable<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new CompletableMergeDelayErrorIterable(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public static Completable mergeDelayError(@NonNull final Publisher<? extends CompletableSource> sources) {
        return merge0(sources, Integer.MAX_VALUE, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static Completable mergeDelayError(@NonNull final Publisher<? extends CompletableSource> sources, final int maxConcurrency) {
        return merge0(sources, maxConcurrency, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable never() {
        return RxJavaPlugins.onAssembly(CompletableNever.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Completable timer(final long delay, @NonNull final TimeUnit unit) {
        return timer(delay, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Completable timer(final long delay, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableTimer(delay, unit, scheduler));
    }
    
    private static NullPointerException toNpe(final Throwable ex) {
        final NullPointerException npe = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        npe.initCause(ex);
        return npe;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public static Completable switchOnNext(@NonNull final Publisher<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableSwitchMapCompletablePublisher<Object>(sources, (Function<?, ? extends CompletableSource>)Functions.identity(), false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public static Completable switchOnNextDelayError(@NonNull final Publisher<? extends CompletableSource> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableSwitchMapCompletablePublisher<Object>(sources, (Function<?, ? extends CompletableSource>)Functions.identity(), true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <R> Completable using(@NonNull final Supplier<R> resourceSupplier, @NonNull final Function<? super R, ? extends CompletableSource> sourceSupplier, @NonNull final Consumer<? super R> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <R> Completable using(@NonNull final Supplier<R> resourceSupplier, @NonNull final Function<? super R, ? extends CompletableSource> sourceSupplier, @NonNull final Consumer<? super R> resourceCleanup, final boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return RxJavaPlugins.onAssembly(new CompletableUsing<Object>(resourceSupplier, sourceSupplier, resourceCleanup, eager));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable wrap(@NonNull final CompletableSource source) {
        Objects.requireNonNull(source, "source is null");
        if (source instanceof Completable) {
            return RxJavaPlugins.onAssembly((Completable)source);
        }
        return RxJavaPlugins.onAssembly(new CompletableFromUnsafeSource(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable ambWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Observable<T> andThen(@NonNull final ObservableSource<T> next) {
        Objects.requireNonNull(next, "next is null");
        return RxJavaPlugins.onAssembly(new CompletableAndThenObservable<T>(this, (ObservableSource<? extends T>)next));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <T> Flowable<T> andThen(@NonNull final Publisher<T> next) {
        Objects.requireNonNull(next, "next is null");
        return RxJavaPlugins.onAssembly(new CompletableAndThenPublisher<T>(this, (Publisher<? extends T>)next));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Single<T> andThen(@NonNull final SingleSource<T> next) {
        Objects.requireNonNull(next, "next is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithCompletable<T>(next, this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Maybe<T> andThen(@NonNull final MaybeSource<T> next) {
        Objects.requireNonNull(next, "next is null");
        return RxJavaPlugins.onAssembly(new MaybeDelayWithCompletable<T>(next, this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable andThen(@NonNull final CompletableSource next) {
        Objects.requireNonNull(next, "next is null");
        return RxJavaPlugins.onAssembly(new CompletableAndThenCompletable(this, next));
    }
    
    @SchedulerSupport("none")
    public final void blockingAwait() {
        final BlockingMultiObserver<Void> observer = new BlockingMultiObserver<Void>();
        this.subscribe(observer);
        observer.blockingGet();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    public final boolean blockingAwait(final long timeout, @NonNull final TimeUnit unit) {
        Objects.requireNonNull(unit, "unit is null");
        final BlockingMultiObserver<Void> observer = new BlockingMultiObserver<Void>();
        this.subscribe(observer);
        return observer.blockingAwait(timeout, unit);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        this.blockingSubscribe(Functions.EMPTY_ACTION, Functions.ERROR_CONSUMER);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Action onComplete) {
        this.blockingSubscribe(onComplete, Functions.ERROR_CONSUMER);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Action onComplete, @NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onError, "onError is null");
        final BlockingMultiObserver<Void> observer = new BlockingMultiObserver<Void>();
        this.subscribe(observer);
        observer.blockingConsume(Functions.emptyConsumer(), onError, onComplete);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final CompletableObserver observer) {
        Objects.requireNonNull(observer, "observer is null");
        final BlockingDisposableMultiObserver<Void> blockingObserver = new BlockingDisposableMultiObserver<Void>();
        observer.onSubscribe(blockingObserver);
        this.subscribe(blockingObserver);
        blockingObserver.blockingConsume(observer);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable cache() {
        return RxJavaPlugins.onAssembly(new CompletableCache(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable compose(@NonNull final CompletableTransformer transformer) {
        return wrap(Objects.requireNonNull(transformer, "transformer is null").apply(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new CompletableAndThenCompletable(this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Completable delay(final long time, @NonNull final TimeUnit unit) {
        return this.delay(time, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delay(time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableDelay(this, time, unit, scheduler, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Completable delaySubscription(final long time, @NonNull final TimeUnit unit) {
        return this.delaySubscription(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable delaySubscription(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return timer(time, unit, scheduler).andThen(this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnComplete(@NonNull final Action onComplete) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.emptyConsumer(), onComplete, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnDispose(@NonNull final Action onDispose) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, onDispose);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnError(@NonNull final Consumer<? super Throwable> onError) {
        return this.doOnLifecycle(Functions.emptyConsumer(), onError, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnEvent(@NonNull final Consumer<? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return RxJavaPlugins.onAssembly(new CompletableDoOnEvent(this, onEvent));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnLifecycle(@NonNull final Consumer<? super Disposable> onSubscribe, @NonNull final Action onDispose) {
        return this.doOnLifecycle(onSubscribe, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, onDispose);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    private Completable doOnLifecycle(final Consumer<? super Disposable> onSubscribe, final Consumer<? super Throwable> onError, final Action onComplete, final Action onTerminate, final Action onAfterTerminate, final Action onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return RxJavaPlugins.onAssembly(new CompletablePeek(this, onSubscribe, onError, onComplete, onTerminate, onAfterTerminate, onDispose));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnSubscribe(@NonNull final Consumer<? super Disposable> onSubscribe) {
        return this.doOnLifecycle(onSubscribe, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doOnTerminate(@NonNull final Action onTerminate) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, onTerminate, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doAfterTerminate(@NonNull final Action onAfterTerminate) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, onAfterTerminate, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable doFinally(@NonNull final Action onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return RxJavaPlugins.onAssembly(new CompletableDoFinally(this, onFinally));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable lift(@NonNull final CompletableOperator onLift) {
        Objects.requireNonNull(onLift, "onLift is null");
        return RxJavaPlugins.onAssembly(new CompletableLift(this, onLift));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Single<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new CompletableMaterialize(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable mergeWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return mergeArray(this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable observeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableObserveOn(this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable onErrorComplete() {
        return this.onErrorComplete(Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable onErrorComplete(@NonNull final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new CompletableOnErrorComplete(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable onErrorResumeNext(@NonNull final Function<? super Throwable, ? extends CompletableSource> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return RxJavaPlugins.onAssembly(new CompletableResumeNext(this, fallbackSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable onErrorResumeWith(@NonNull final CompletableSource fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.onErrorResumeNext(Functions.justFunction(fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Maybe<T> onErrorReturn(@NonNull final Function<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return RxJavaPlugins.onAssembly(new CompletableOnErrorReturn<T>(this, itemSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Maybe<T> onErrorReturnItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return this.onErrorReturn((Function<? super Throwable, ? extends T>)Functions.justFunction(item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new CompletableDetach(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable repeat() {
        return fromPublisher(this.toFlowable().repeat());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable repeat(final long times) {
        return fromPublisher(this.toFlowable().repeat(times));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable repeatUntil(@NonNull final BooleanSupplier stop) {
        return fromPublisher(this.toFlowable().repeatUntil(stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable repeatWhen(@NonNull final Function<? super Flowable<Object>, ? extends Publisher<?>> handler) {
        return fromPublisher(this.toFlowable().repeatWhen(handler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retry() {
        return fromPublisher(this.toFlowable().retry());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retry(@NonNull final BiPredicate<? super Integer, ? super Throwable> predicate) {
        return fromPublisher(this.toFlowable().retry(predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retry(final long times) {
        return fromPublisher(this.toFlowable().retry(times));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retry(final long times, @NonNull final Predicate<? super Throwable> predicate) {
        return fromPublisher(this.toFlowable().retry(times, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retry(@NonNull final Predicate<? super Throwable> predicate) {
        return fromPublisher(this.toFlowable().retry(predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retryUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return this.retry(Long.MAX_VALUE, Functions.predicateReverseFor(stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable retryWhen(@NonNull final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler) {
        return fromPublisher(this.toFlowable().retryWhen(handler));
    }
    
    @SchedulerSupport("none")
    public final void safeSubscribe(@NonNull final CompletableObserver observer) {
        Objects.requireNonNull(observer, "observer is null");
        this.subscribe(new SafeCompletableObserver(observer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable startWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final <T> Flowable<T> startWith(@NonNull final SingleSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)Single.wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final <T> Flowable<T> startWith(@NonNull final MaybeSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)Maybe.wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Observable<T> startWith(@NonNull final ObservableSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Observable.wrap(other).concatWith((ObservableSource<? extends T>)this.toObservable());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <T> Flowable<T> startWith(@NonNull final Publisher<T> other) {
        Objects.requireNonNull(other, "other is null");
        return this.toFlowable().startWith((Publisher<? extends T>)other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable hide() {
        return RxJavaPlugins.onAssembly(new CompletableHide(this));
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe() {
        final EmptyCompletableObserver observer = new EmptyCompletableObserver();
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @Override
    public final void subscribe(@NonNull CompletableObserver observer) {
        Objects.requireNonNull(observer, "observer is null");
        try {
            observer = RxJavaPlugins.onSubscribe(this, observer);
            Objects.requireNonNull(observer, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            this.subscribeActual(observer);
        }
        catch (final NullPointerException ex) {
            throw ex;
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            RxJavaPlugins.onError(ex2);
            throw toNpe(ex2);
        }
    }
    
    protected abstract void subscribeActual(@NonNull final CompletableObserver observer);
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E extends CompletableObserver> E subscribeWith(final E observer) {
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Action onComplete, @NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final CallbackCompletableObserver observer = new CallbackCompletableObserver(onError, onComplete);
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Action onComplete, @NonNull final Consumer<? super Throwable> onError, @NonNull final DisposableContainer container) {
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(container, "container is null");
        final DisposableAutoReleaseMultiObserver<Void> observer = new DisposableAutoReleaseMultiObserver<Void>(container, Functions.emptyConsumer(), onError, onComplete);
        container.add(observer);
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Action onComplete) {
        return this.subscribe(onComplete, Functions.ON_ERROR_MISSING);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable subscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableSubscribeOn(this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable takeUntil(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new CompletableTakeUntilCompletable(this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Completable timeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.timeout0(timeout, unit, Schedulers.computation(), null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Completable timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final CompletableSource fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, Schedulers.computation(), fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.timeout0(timeout, unit, scheduler, null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final CompletableSource fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, scheduler, fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    private Completable timeout0(final long timeout, final TimeUnit unit, final Scheduler scheduler, final CompletableSource fallback) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableTimeout(this, timeout, unit, scheduler, fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R to(@NonNull final CompletableConverter<? extends R> converter) {
        return (R)Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <T> Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable)this).fuseToFlowable();
        }
        return RxJavaPlugins.onAssembly(new CompletableToFlowable<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Future<Void> toFuture() {
        return this.subscribeWith(new FutureMultiObserver());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Maybe<T> toMaybe() {
        if (this instanceof FuseToMaybe) {
            return ((FuseToMaybe)this).fuseToMaybe();
        }
        return RxJavaPlugins.onAssembly(new MaybeFromCompletable<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable)this).fuseToObservable();
        }
        return RxJavaPlugins.onAssembly(new CompletableToObservable<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Single<T> toSingle(@NonNull final Supplier<? extends T> completionValueSupplier) {
        Objects.requireNonNull(completionValueSupplier, "completionValueSupplier is null");
        return RxJavaPlugins.onAssembly(new CompletableToSingle<T>(this, completionValueSupplier, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> Single<T> toSingleDefault(final T completionValue) {
        Objects.requireNonNull(completionValue, "completionValue is null");
        return RxJavaPlugins.onAssembly(new CompletableToSingle<T>(this, null, completionValue));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Completable unsubscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new CompletableDisposeOn(this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final TestObserver<Void> test() {
        final TestObserver<Void> to = new TestObserver<Void>();
        this.subscribe(to);
        return to;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final TestObserver<Void> test(final boolean dispose) {
        final TestObserver<Void> to = new TestObserver<Void>();
        if (dispose) {
            to.dispose();
        }
        this.subscribe(to);
        return to;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Completable fromCompletionStage(@NonNull final CompletionStage<?> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return RxJavaPlugins.onAssembly(new CompletableFromCompletionStage<Object>(stage));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T> CompletionStage<T> toCompletionStage(final T defaultItem) {
        return this.subscribeWith(new CompletionStageConsumer(true, defaultItem));
    }
}
