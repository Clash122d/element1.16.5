// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.SingleFlattenStreamAsObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.SingleFlattenStreamAsFlowable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.CompletionStageConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.SingleMapOptional;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.SingleFromCompletionStage;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSingleSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.TestObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleUnsubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.FutureMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableFromSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleTimeout;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleTakeUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.completable.CompletableToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleTimeInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleSubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DisposableAutoReleaseMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.ConsumerSingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BiConsumerSingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.SafeSingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDetach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleResumeNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleOnErrorComplete;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleOnErrorReturn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleObserveOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleContains;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleMaterialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleLift;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingDisposableMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.SingleFlatMapObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapIterableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapIterableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapNotification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMapBiSelector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFilterSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnDispose;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnEvent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnSuccess;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnTerminate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoOnLifecycle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoFinally;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoAfterTerminate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDoAfterSuccess;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDematerialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelayWithPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelayWithObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelayWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelayWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDelay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleCache;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleHide;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleZipArray;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function9;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function8;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function7;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function6;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function5;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function4;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function3;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleZipIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleUsing;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFromUnsafeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSinglePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleEquals;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleTimer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleNever;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFlatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapSinglePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleJust;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFromSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSingleSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFromPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToSingle;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleFromCallable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleDefer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableConcatMapSinglePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableConcatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleInternalHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleAmb;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public abstract class Single<T> implements SingleSource<T>
{
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> amb(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new SingleAmb<T>(null, sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Single<T> ambArray(@NonNull final SingleSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return error(SingleInternalHelper.emptyThrower());
        }
        if (sources.length == 1) {
            final SingleSource<T> source = (SingleSource<T>)sources[0];
            return wrap(source);
        }
        return RxJavaPlugins.onAssembly(new SingleAmb<T>(sources, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapSingleDelayError((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableConcatMapSingle((ObservableSource<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), ErrorMode.IMMEDIATE, 2));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        return concat(sources, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends SingleSource<? extends T>> sources, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapSinglePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), ErrorMode.IMMEDIATE, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return Flowable.fromArray(source1, source2).concatMapSingleDelayError((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return Flowable.fromArray(source1, source2, source3).concatMapSingleDelayError((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3, @NonNull final SingleSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return Flowable.fromArray(source1, source2, source3, source4).concatMapSingleDelayError((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArray(@NonNull final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapSingleDelayError((Function<? super SingleSource<? extends T>, ? extends SingleSource<? extends T>>)Functions.identity(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayDelayError(@NonNull final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapSingleDelayError((Function<? super SingleSource<? extends T>, ? extends SingleSource<? extends T>>)Functions.identity(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEager(@NonNull final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapEager((Function<? super SingleSource<? extends T>, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEagerDelayError(@NonNull final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapEagerDelayError((Function<? super SingleSource<? extends T>, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapSingleDelayError((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapSingleDelayError((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources, final int prefetch) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapSingleDelayError((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity(), true, prefetch);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), false);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends SingleSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), false, maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEager((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends SingleSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEager((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends SingleSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), true, maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)SingleInternalHelper.toFlowable(), true, maxConcurrency, 1);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> create(@NonNull final SingleOnSubscribe<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new SingleCreate<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> defer(@NonNull final Supplier<? extends SingleSource<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new SingleDefer<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> error(@NonNull final Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new SingleError<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> error(@NonNull final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error(Functions.justSupplier(throwable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromCallable(@NonNull final Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return RxJavaPlugins.onAssembly(new SingleFromCallable<T>(callable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromFuture(@NonNull final Future<? extends T> future) {
        return toSingle(Flowable.fromFuture(future));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromFuture(@NonNull final Future<? extends T> future, final long timeout, @NonNull final TimeUnit unit) {
        return toSingle(Flowable.fromFuture(future, timeout, unit));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromMaybe(@NonNull final MaybeSource<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return RxJavaPlugins.onAssembly(new MaybeToSingle<T>(maybe, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromMaybe(@NonNull final MaybeSource<T> maybe, @NonNull final T defaultItem) {
        Objects.requireNonNull(maybe, "maybe is null");
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new MaybeToSingle<T>(maybe, defaultItem));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromPublisher(@NonNull final Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return RxJavaPlugins.onAssembly(new SingleFromPublisher<T>(publisher));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromObservable(@NonNull final ObservableSource<? extends T> observable) {
        Objects.requireNonNull(observable, "observable is null");
        return RxJavaPlugins.onAssembly(new ObservableSingleSingle<T>(observable, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromSupplier(@NonNull final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new SingleFromSupplier<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> just(final T item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly(new SingleJust<T>(item));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).flatMapSingle((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableFlatMapSinglePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), false, Integer.MAX_VALUE));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> merge(@NonNull final SingleSource<? extends SingleSource<? extends T>> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleFlatMap(source, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity()));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return Flowable.fromArray(source1, source2).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return Flowable.fromArray(source1, source2, source3).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3, @NonNull final SingleSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return Flowable.fromArray(source1, source2, source3, source4).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), false, Integer.MAX_VALUE);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArray(final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).flatMapSingle((Function<? super SingleSource<? extends T>, ? extends SingleSource<? extends T>>)Functions.identity(), false, Math.max(1, sources.length));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArrayDelayError(@NonNull final SingleSource<? extends T>... sources) {
        return Flowable.fromArray(sources).flatMapSingle((Function<? super SingleSource<? extends T>, ? extends SingleSource<? extends T>>)Functions.identity(), true, Math.max(1, sources.length));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Iterable<? extends SingleSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).flatMapSingle((Function<? super Object, ? extends SingleSource<? extends T>>)Functions.identity(), true, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableFlatMapSinglePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), true, Integer.MAX_VALUE));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return Flowable.fromArray(source1, source2).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), true, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return Flowable.fromArray(source1, source2, source3).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), true, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2, @NonNull final SingleSource<? extends T> source3, @NonNull final SingleSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return Flowable.fromArray(source1, source2, source3, source4).flatMapSingle((Function<? super SingleSource, ? extends SingleSource<? extends T>>)Functions.identity(), true, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> never() {
        return RxJavaPlugins.onAssembly((Single<T>)SingleNever.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Single<Long> timer(final long delay, @NonNull final TimeUnit unit) {
        return timer(delay, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Single<Long> timer(final long delay, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Single<Long>)new SingleTimer(delay, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final SingleSource<? extends T> source1, @NonNull final SingleSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new SingleEquals<Object>(source1, source2));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNext(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableSwitchMapSinglePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), false));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNextDelayError(@NonNull final Publisher<? extends SingleSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableSwitchMapSinglePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends SingleSource<?>>)Functions.identity(), true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> unsafeCreate(@NonNull final SingleSource<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof Single) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return RxJavaPlugins.onAssembly(new SingleFromUnsafeSource<T>(onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, U> Single<T> using(@NonNull final Supplier<U> resourceSupplier, @NonNull final Function<? super U, ? extends SingleSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super U> resourceCleanup) {
        return using(resourceSupplier, sourceSupplier, resourceCleanup, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, U> Single<T> using(@NonNull final Supplier<U> resourceSupplier, @NonNull final Function<? super U, ? extends SingleSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super U> resourceCleanup, final boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleUsing((Supplier<Object>)resourceSupplier, (Function<? super Object, ? extends SingleSource<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> wrap(@NonNull final SingleSource<T> source) {
        Objects.requireNonNull(source, "source is null");
        if (source instanceof Single) {
            return RxJavaPlugins.onAssembly((Single<T>)(Single)source);
        }
        return RxJavaPlugins.onAssembly(new SingleFromUnsafeSource<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Single<R> zip(@NonNull final Iterable<? extends SingleSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleZipIterable(sources, zipper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), (SingleSource<?>[])new SingleSource[] { source1, source2 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final SingleSource<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4, source5 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final SingleSource<? extends T5> source5, @NonNull final SingleSource<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4, source5, source6 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final SingleSource<? extends T5> source5, @NonNull final SingleSource<? extends T6> source6, @NonNull final SingleSource<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4, source5, source6, source7 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final SingleSource<? extends T5> source5, @NonNull final SingleSource<? extends T6> source6, @NonNull final SingleSource<? extends T7> source7, @NonNull final SingleSource<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4, source5, source6, source7, source8 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Single<R> zip(@NonNull final SingleSource<? extends T1> source1, @NonNull final SingleSource<? extends T2> source2, @NonNull final SingleSource<? extends T3> source3, @NonNull final SingleSource<? extends T4> source4, @NonNull final SingleSource<? extends T5> source5, @NonNull final SingleSource<? extends T6> source6, @NonNull final SingleSource<? extends T7> source7, @NonNull final SingleSource<? extends T8> source8, @NonNull final SingleSource<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(source9, "source9 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (SingleSource<?>[])new SingleSource[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T, R> Single<R> zipArray(@NonNull final Function<? super Object[], ? extends R> zipper, @NonNull final SingleSource<? extends T>... sources) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return error(new NoSuchElementException());
        }
        return RxJavaPlugins.onAssembly((Single<R>)new SingleZipArray(sources, zipper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> ambWith(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> hide() {
        return RxJavaPlugins.onAssembly(new SingleHide<T>((SingleSource<? extends T>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> compose(@NonNull final SingleTransformer<? super T, ? extends R> transformer) {
        return wrap((SingleSource<R>)Objects.requireNonNull(transformer, "transformer is null").apply(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> cache() {
        return RxJavaPlugins.onAssembly(new SingleCache<T>((SingleSource<? extends T>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<U> cast(@NonNull final Class<? extends U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return this.map((Function<? super T, ? extends U>)Functions.castFunction((Class<? extends R>)clazz));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> concatMap(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleFlatMap(this, (Function<? super Object, ? extends SingleSource<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.flatMapCompletable(mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> concatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return (Maybe<R>)this.flatMapMaybe((Function<? super T, ? extends MaybeSource<?>>)mapper);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final SingleSource<? extends T> other) {
        return concat((SingleSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<T> delay(final long time, @NonNull final TimeUnit unit) {
        return this.delay(time, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<T> delay(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.delay(time, unit, Schedulers.computation(), delayError);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delay(time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleDelay<T>((SingleSource<? extends T>)this, time, unit, scheduler, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> delaySubscription(@NonNull final CompletableSource subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithCompletable<T>(this, subscriptionIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<T> delaySubscription(@NonNull final SingleSource<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleDelayWithSingle((SingleSource<Object>)this, (SingleSource<Object>)subscriptionIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<T> delaySubscription(@NonNull final ObservableSource<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleDelayWithObservable((SingleSource<Object>)this, (ObservableSource<Object>)subscriptionIndicator));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<T> delaySubscription(@NonNull final Publisher<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleDelayWithPublisher((SingleSource<Object>)this, (Publisher<Object>)subscriptionIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<T> delaySubscription(final long time, @NonNull final TimeUnit unit) {
        return this.delaySubscription(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> delaySubscription(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delaySubscription(Observable.timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> dematerialize(@NonNull final Function<? super T, Notification<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new SingleDematerialize((Single<Object>)this, (Function<? super Object, Notification<Object>>)selector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doAfterSuccess(@NonNull final Consumer<? super T> onAfterSuccess) {
        Objects.requireNonNull(onAfterSuccess, "onAfterSuccess is null");
        return RxJavaPlugins.onAssembly(new SingleDoAfterSuccess<T>(this, onAfterSuccess));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doAfterTerminate(@NonNull final Action onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new SingleDoAfterTerminate<T>(this, onAfterTerminate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doFinally(@NonNull final Action onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return RxJavaPlugins.onAssembly(new SingleDoFinally<T>(this, onFinally));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnLifecycle(@NonNull final Consumer<? super Disposable> onSubscribe, @NonNull final Action onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnLifecycle<T>(this, onSubscribe, onDispose));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnSubscribe(@NonNull final Consumer<? super Disposable> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnSubscribe<T>(this, onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnTerminate(@NonNull final Action onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnTerminate<T>(this, onTerminate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnSuccess(@NonNull final Consumer<? super T> onSuccess) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnSuccess<T>(this, onSuccess));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnEvent(@NonNull final BiConsumer<? super T, ? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnEvent<T>(this, onEvent));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnError(@NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onError, "onError is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnError<T>(this, onError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> doOnDispose(@NonNull final Action onDispose) {
        Objects.requireNonNull(onDispose, "onDispose is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnDispose<T>(this, onDispose));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> filter(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new MaybeFilterSingle<T>(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> flatMap(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleFlatMap(this, (Function<? super Object, ? extends SingleSource<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Single<R> flatMap(@NonNull final Function<? super T, ? extends SingleSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleFlatMapBiSelector((SingleSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, (BiFunction<? super Object, ? super Object, ?>)combiner));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> flatMap(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> onSuccessMapper, @NonNull final Function<? super Throwable, ? extends SingleSource<? extends R>> onErrorMapper) {
        Objects.requireNonNull(onSuccessMapper, "onSuccessMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleFlatMapNotification((SingleSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)onSuccessMapper, onErrorMapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> flatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new SingleFlatMapMaybe(this, (Function<? super Object, ? extends MaybeSource<?>>)mapper));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapPublisher(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new SingleFlatMapPublisher((SingleSource<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> flattenAsFlowable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new SingleFlatMapIterableFlowable((SingleSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> flattenAsObservable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new SingleFlatMapIterableObservable((SingleSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapObservable(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new SingleFlatMapObservable((SingleSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapCompletable<Object>(this, mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingGet() {
        final BlockingMultiObserver<T> observer = new BlockingMultiObserver<T>();
        this.subscribe(observer);
        return observer.blockingGet();
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        this.blockingSubscribe(Functions.emptyConsumer(), Functions.ERROR_CONSUMER);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onSuccess) {
        this.blockingSubscribe(onSuccess, Functions.ERROR_CONSUMER);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        final BlockingMultiObserver<T> observer = new BlockingMultiObserver<T>();
        this.subscribe(observer);
        observer.blockingConsume(onSuccess, onError, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final SingleObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        final BlockingDisposableMultiObserver<T> blockingObserver = new BlockingDisposableMultiObserver<T>();
        observer.onSubscribe(blockingObserver);
        this.subscribe(blockingObserver);
        blockingObserver.blockingConsume(observer);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> lift(@NonNull final SingleOperator<? extends R, ? super T> lift) {
        Objects.requireNonNull(lift, "lift is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleLift((SingleSource<Object>)this, (SingleOperator<?, ? super Object>)lift));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> map(@NonNull final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Single<R>)new SingleMap(this, (Function<? super Object, ?>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new SingleMaterialize((Single<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> contains(@NonNull final Object item) {
        return this.contains(item, ObjectHelper.equalsPredicate());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> contains(@NonNull final Object item, @NonNull final BiPredicate<Object, Object> comparer) {
        Objects.requireNonNull(item, "item is null");
        Objects.requireNonNull(comparer, "comparer is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new SingleContains<Object>(this, item, comparer));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final SingleSource<? extends T> other) {
        return merge((SingleSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<U> ofType(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return this.filter(Functions.isInstanceOf(clazz)).cast((Class<? extends U>)clazz);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> observeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleObserveOn<T>(this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> onErrorReturn(@NonNull final Function<Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return RxJavaPlugins.onAssembly(new SingleOnErrorReturn<T>((SingleSource<? extends T>)this, itemSupplier, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> onErrorReturnItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly(new SingleOnErrorReturn<T>((SingleSource<? extends T>)this, null, item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> onErrorResumeWith(@NonNull final SingleSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.onErrorResumeNext(Functions.justFunction(fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorComplete() {
        return this.onErrorComplete(Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorComplete(@NonNull final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new SingleOnErrorComplete<T>(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> onErrorResumeNext(@NonNull final Function<? super Throwable, ? extends SingleSource<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return RxJavaPlugins.onAssembly(new SingleResumeNext<T>((SingleSource<? extends T>)this, fallbackSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new SingleDetach<T>(this));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeat() {
        return this.toFlowable().repeat();
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeat(final long times) {
        return this.toFlowable().repeat(times);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeatWhen(@NonNull final Function<? super Flowable<Object>, ? extends Publisher<?>> handler) {
        return this.toFlowable().repeatWhen(handler);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeatUntil(@NonNull final BooleanSupplier stop) {
        return this.toFlowable().repeatUntil(stop);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retry() {
        return toSingle(this.toFlowable().retry());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retry(final long times) {
        return toSingle(this.toFlowable().retry(times));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retry(@NonNull final BiPredicate<? super Integer, ? super Throwable> predicate) {
        return toSingle(this.toFlowable().retry(predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retry(final long times, @NonNull final Predicate<? super Throwable> predicate) {
        return toSingle(this.toFlowable().retry(times, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retry(@NonNull final Predicate<? super Throwable> predicate) {
        return toSingle(this.toFlowable().retry(predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retryUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return this.retry(Long.MAX_VALUE, Functions.predicateReverseFor(stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> retryWhen(@NonNull final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler) {
        return toSingle(this.toFlowable().retryWhen(handler));
    }
    
    @SchedulerSupport("none")
    public final void safeSubscribe(@NonNull final SingleObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        this.subscribe(new SafeSingleObserver<Object>(observer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)Completable.wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final SingleSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final MaybeSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)Maybe.wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWith(@NonNull final ObservableSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Observable.wrap(other).concatWith((ObservableSource<? extends T>)this.toObservable());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> startWith(@NonNull final Publisher<T> other) {
        Objects.requireNonNull(other, "other is null");
        return this.toFlowable().startWith((Publisher<? extends T>)other);
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe() {
        return this.subscribe(Functions.emptyConsumer(), Functions.ON_ERROR_MISSING);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final BiConsumer<? super T, ? super Throwable> onCallback) {
        Objects.requireNonNull(onCallback, "onCallback is null");
        final BiConsumerSingleObserver<T> observer = new BiConsumerSingleObserver<T>(onCallback);
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess) {
        return this.subscribe(onSuccess, Functions.ON_ERROR_MISSING);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        final ConsumerSingleObserver<T> observer = new ConsumerSingleObserver<T>(onSuccess, onError);
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError, @NonNull final DisposableContainer container) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(container, "container is null");
        final DisposableAutoReleaseMultiObserver<T> observer = new DisposableAutoReleaseMultiObserver<T>(container, onSuccess, onError, Functions.EMPTY_ACTION);
        container.add(observer);
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @Override
    public final void subscribe(@NonNull SingleObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        observer = RxJavaPlugins.onSubscribe((Single<Object>)this, (SingleObserver<? super Object>)observer);
        Objects.requireNonNull(observer, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            this.subscribeActual(observer);
        }
        catch (final NullPointerException ex) {
            throw ex;
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            final NullPointerException npe = new NullPointerException("subscribeActual failed");
            npe.initCause(ex2);
            throw npe;
        }
    }
    
    protected abstract void subscribeActual(@NonNull final SingleObserver<? super T> observer);
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E extends SingleObserver<? super T>> E subscribeWith(final E observer) {
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> subscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleSubscribeOn<T>((SingleSource<? extends T>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<Timed<T>> timeInterval() {
        return this.timeInterval(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<Timed<T>> timeInterval(@NonNull final Scheduler scheduler) {
        return this.timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<Timed<T>> timeInterval(@NonNull final TimeUnit unit) {
        return this.timeInterval(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<Timed<T>> timeInterval(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleTimeInterval((SingleSource<Object>)this, unit, scheduler, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<Timed<T>> timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<Timed<T>> timestamp(@NonNull final Scheduler scheduler) {
        return this.timestamp(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<Timed<T>> timestamp(@NonNull final TimeUnit unit) {
        return this.timestamp(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<Timed<T>> timestamp(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleTimeInterval((SingleSource<Object>)this, unit, scheduler, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> takeUntil(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return this.takeUntil(new CompletableToFlowable<Object>(other));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E> Single<T> takeUntil(@NonNull final Publisher<E> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Single<T>)new SingleTakeUntil((SingleSource<Object>)this, (Publisher<Object>)other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E> Single<T> takeUntil(@NonNull final SingleSource<? extends E> other) {
        Objects.requireNonNull(other, "other is null");
        return this.takeUntil(new SingleToFlowable<Object>(other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<T> timeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.timeout0(timeout, unit, Schedulers.computation(), null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.timeout0(timeout, unit, scheduler, null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final SingleSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, scheduler, fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Single<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final SingleSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, Schedulers.computation(), fallback);
    }
    
    private Single<T> timeout0(final long timeout, final TimeUnit unit, final Scheduler scheduler, final SingleSource<? extends T> fallback) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleTimeout<T>(this, timeout, unit, scheduler, fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R to(@NonNull final SingleConverter<T, ? extends R> converter) {
        return (R)Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable ignoreElement() {
        return RxJavaPlugins.onAssembly(new CompletableFromSingle<Object>(this));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable)this).fuseToFlowable();
        }
        return RxJavaPlugins.onAssembly(new SingleToFlowable<T>((SingleSource<? extends T>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Future<T> toFuture() {
        return this.subscribeWith(new FutureMultiObserver());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> toMaybe() {
        if (this instanceof FuseToMaybe) {
            return ((FuseToMaybe)this).fuseToMaybe();
        }
        return RxJavaPlugins.onAssembly(new MaybeFromSingle<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable)this).fuseToObservable();
        }
        return RxJavaPlugins.onAssembly(new SingleToObservable<T>((SingleSource<? extends T>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Single<T> unsubscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleUnsubscribeOn<T>(this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Single<R> zipWith(@NonNull final SingleSource<U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        return zip((SingleSource<?>)this, (SingleSource<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final TestObserver<T> test() {
        final TestObserver<T> to = new TestObserver<T>();
        this.subscribe(to);
        return to;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final TestObserver<T> test(final boolean dispose) {
        final TestObserver<T> to = new TestObserver<T>();
        if (dispose) {
            to.dispose();
        }
        this.subscribe(to);
        return to;
    }
    
    @NonNull
    private static <T> Single<T> toSingle(@NonNull final Flowable<T> source) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle<T>(source, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<T> fromCompletionStage(@NonNull final CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return RxJavaPlugins.onAssembly(new SingleFromCompletionStage<T>(stage));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new SingleMapOptional((Single<Object>)this, (Function<? super Object, Optional<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> toCompletionStage() {
        return this.subscribeWith(new CompletionStageConsumer(false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final <R> Flowable<R> flattenStreamAsFlowable(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new SingleFlattenStreamAsFlowable((Single<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flattenStreamAsObservable(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new SingleFlattenStreamAsObservable((Single<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper));
    }
}
