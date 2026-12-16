// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.MaybeFlattenStreamAsObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.MaybeFlattenStreamAsFlowable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.CompletionStageConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.MaybeMapOptional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.MaybeFromCompletionStage;
import java.util.concurrent.CompletionStage;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.TestObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeUnsubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTimeoutPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTimeoutMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTimeInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTakeUntilPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTakeUntilMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeSwitchIfEmptySingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeSwitchIfEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeSubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DisposableAutoReleaseMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeCallbackObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.SafeMaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDetach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeOnErrorReturn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeOnErrorNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeOnErrorComplete;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.FutureMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeObserveOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeMaterialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeLift;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeIsEmptySingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeIgnoreElementCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeHide;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.MaybeFlatMapPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.MaybeFlatMapObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapIterableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapBiSelector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatMapNotification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFilter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDoOnTerminate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDoOnLifecycle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDoOnEvent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDoFinally;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybePeek;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDoAfterSuccess;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDelayOtherPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDelay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDematerialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeCount;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeContains;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeCache;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingDisposableMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingMultiObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeZipArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function9;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function8;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function7;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function6;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function5;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function4;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function3;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeZipIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeUsing;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeUnsafeCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeTimer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapMaybePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeEqualSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeNever;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeMergeArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatten;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapMaybePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeJust;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromRunnable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableElementAtMaybePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableElementAtMaybe;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromFuture;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromCallable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeFromAction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeErrorCallable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeDefer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeConcatArrayDelayError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeConcatArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableConcatMapMaybePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeConcatIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeAmb;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public abstract class Maybe<T> implements MaybeSource<T>
{
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> amb(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new MaybeAmb<T>(null, sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Maybe<T> ambArray(@NonNull final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            final MaybeSource<T> source = (MaybeSource<T>)sources[0];
            return wrap(source);
        }
        return RxJavaPlugins.onAssembly(new MaybeAmb<T>(sources, null));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new MaybeConcatIterable<T>(sources));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3, @NonNull final MaybeSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return concat(sources, 2);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapMaybePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity(), ErrorMode.IMMEDIATE, prefetch));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArray(@NonNull final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return Flowable.empty();
        }
        if (sources.length == 1) {
            final MaybeSource<T> source = (MaybeSource<T>)sources[0];
            return RxJavaPlugins.onAssembly(new MaybeToFlowable<T>(source));
        }
        return RxJavaPlugins.onAssembly(new MaybeConcatArray<T>(sources));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayDelayError(@NonNull final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return Flowable.empty();
        }
        if (sources.length == 1) {
            final MaybeSource<T> source = (MaybeSource<T>)sources[0];
            return RxJavaPlugins.onAssembly(new MaybeToFlowable<T>(source));
        }
        return RxJavaPlugins.onAssembly(new MaybeConcatArrayDelayError<T>(sources));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEager(@NonNull final MaybeSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapEager((Function<? super MaybeSource<? extends T>, ? extends Publisher<? extends T>>)MaybeToPublisher.instance());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEagerDelayError(@NonNull final MaybeSource<? extends T>... sources) {
        return Flowable.fromArray(sources).concatMapEagerDelayError((Function<? super MaybeSource<? extends T>, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapMaybeDelayError((Function<? super Object, ? extends MaybeSource<? extends T>>)Functions.identity());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapMaybeDelayError((Function<? super Object, ? extends MaybeSource<? extends T>>)Functions.identity());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int prefetch) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapMaybeDelayError((Function<? super Object, ? extends MaybeSource<? extends T>>)Functions.identity(), true, prefetch);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), false);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), false, maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEager((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEager((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), true, maxConcurrency, 1);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), true);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        return Flowable.fromPublisher((Publisher<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends Publisher<? extends T>>)MaybeToPublisher.instance(), true, maxConcurrency, 1);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> create(@NonNull final MaybeOnSubscribe<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new MaybeCreate<T>(onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> defer(@NonNull final Supplier<? extends MaybeSource<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new MaybeDefer<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> empty() {
        return RxJavaPlugins.onAssembly((Maybe<T>)MaybeEmpty.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> error(@NonNull final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return RxJavaPlugins.onAssembly(new MaybeError<T>(throwable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> error(@NonNull final Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new MaybeErrorCallable<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromAction(@NonNull final Action action) {
        Objects.requireNonNull(action, "action is null");
        return RxJavaPlugins.onAssembly(new MaybeFromAction<T>(action));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromCompletable(@NonNull final CompletableSource completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return RxJavaPlugins.onAssembly(new MaybeFromCompletable<T>(completableSource));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromSingle(@NonNull final SingleSource<T> single) {
        Objects.requireNonNull(single, "single is null");
        return RxJavaPlugins.onAssembly(new MaybeFromSingle<T>(single));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromCallable(@NonNull final Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return RxJavaPlugins.onAssembly(new MaybeFromCallable<T>(callable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromFuture(@NonNull final Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return RxJavaPlugins.onAssembly(new MaybeFromFuture<T>(future, 0L, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromFuture(@NonNull final Future<? extends T> future, final long timeout, @NonNull final TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return RxJavaPlugins.onAssembly(new MaybeFromFuture<T>(future, timeout, unit));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromObservable(@NonNull final ObservableSource<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new ObservableElementAtMaybe<T>(source, 0L));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public static <T> Maybe<T> fromPublisher(@NonNull final Publisher<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new FlowableElementAtMaybePublisher<T>(source, 0L));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromRunnable(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return RxJavaPlugins.onAssembly(new MaybeFromRunnable<T>(run));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromSupplier(@NonNull final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new MaybeFromSupplier<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> just(final T item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly(new MaybeJust<T>(item));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).flatMapMaybe((Function<? super Object, ? extends MaybeSource<? extends T>>)Functions.identity(), false, Integer.MAX_VALUE);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return merge(sources, Integer.MAX_VALUE);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableFlatMapMaybePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity(), false, maxConcurrency));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> merge(@NonNull final MaybeSource<? extends MaybeSource<? extends T>> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeFlatten((MaybeSource<Object>)source, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity()));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArray(source1, source2);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return mergeArray(source1, source2, source3);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3, @NonNull final MaybeSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return mergeArray(source1, source2, source3, source4);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArray(final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return Flowable.empty();
        }
        if (sources.length == 1) {
            final MaybeSource<T> source = (MaybeSource<T>)sources[0];
            return RxJavaPlugins.onAssembly(new MaybeToFlowable<T>(source));
        }
        return RxJavaPlugins.onAssembly(new MaybeMergeArray<T>(sources));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArrayDelayError(@NonNull final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        return Flowable.fromArray(sources).flatMapMaybe((Function<? super MaybeSource<? extends T>, ? extends MaybeSource<? extends T>>)Functions.identity(), true, Math.max(1, sources.length));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources) {
        return Flowable.fromIterable((Iterable<?>)sources).flatMapMaybe((Function<? super Object, ? extends MaybeSource<? extends T>>)Functions.identity(), true, Integer.MAX_VALUE);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        return mergeDelayError(sources, Integer.MAX_VALUE);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources, final int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableFlatMapMaybePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity(), true, maxConcurrency));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return mergeArrayDelayError(source1, source2);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return mergeArrayDelayError(source1, source2, source3);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final MaybeSource<? extends T> source3, @NonNull final MaybeSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return mergeArrayDelayError(source1, source2, source3, source4);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> never() {
        return RxJavaPlugins.onAssembly((Maybe<T>)MaybeNever.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2) {
        return sequenceEqual((MaybeSource<?>)source1, (MaybeSource<?>)source2, (BiPredicate<? super Object, ? super Object>)ObjectHelper.equalsPredicate());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final MaybeSource<? extends T> source1, @NonNull final MaybeSource<? extends T> source2, @NonNull final BiPredicate<? super T, ? super T> isEqual) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new MaybeEqualSingle<Object>(source1, source2, isEqual));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNext(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableSwitchMapMaybePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity(), false));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNextDelayError(@NonNull final Publisher<? extends MaybeSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableSwitchMapMaybePublisher((Publisher<Object>)sources, (Function<? super Object, ? extends MaybeSource<?>>)Functions.identity(), true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Maybe<Long> timer(final long delay, @NonNull final TimeUnit unit) {
        return timer(delay, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Maybe<Long> timer(final long delay, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Maybe<Long>)new MaybeTimer(Math.max(0L, delay), unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> unsafeCreate(@NonNull final MaybeSource<T> onSubscribe) {
        if (onSubscribe instanceof Maybe) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new MaybeUnsafeCreate((MaybeSource<Object>)onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Maybe<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends MaybeSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup) {
        return using((Supplier<?>)resourceSupplier, (Function<? super Object, ? extends MaybeSource<? extends T>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Maybe<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends MaybeSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup, final boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeUsing(resourceSupplier, (Function<? super Object, ? extends MaybeSource<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> wrap(@NonNull final MaybeSource<T> source) {
        if (source instanceof Maybe) {
            return RxJavaPlugins.onAssembly((Maybe<T>)(Maybe)source);
        }
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new MaybeUnsafeCreate((MaybeSource<Object>)source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Maybe<R> zip(@NonNull final Iterable<? extends MaybeSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeZipIterable(sources, zipper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final MaybeSource<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4, source5 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final MaybeSource<? extends T5> source5, @NonNull final MaybeSource<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4, source5, source6 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final MaybeSource<? extends T5> source5, @NonNull final MaybeSource<? extends T6> source6, @NonNull final MaybeSource<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4, source5, source6, source7 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final MaybeSource<? extends T5> source5, @NonNull final MaybeSource<? extends T6> source6, @NonNull final MaybeSource<? extends T7> source7, @NonNull final MaybeSource<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4, source5, source6, source7, source8 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Maybe<R> zip(@NonNull final MaybeSource<? extends T1> source1, @NonNull final MaybeSource<? extends T2> source2, @NonNull final MaybeSource<? extends T3> source3, @NonNull final MaybeSource<? extends T4> source4, @NonNull final MaybeSource<? extends T5> source5, @NonNull final MaybeSource<? extends T6> source6, @NonNull final MaybeSource<? extends T7> source7, @NonNull final MaybeSource<? extends T8> source8, @NonNull final MaybeSource<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), (MaybeSource<?>[])new MaybeSource[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T, R> Maybe<R> zipArray(@NonNull final Function<? super Object[], ? extends R> zipper, @NonNull final MaybeSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeZipArray(sources, zipper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> ambWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @Nullable
    public final T blockingGet() {
        final BlockingMultiObserver<T> observer = new BlockingMultiObserver<T>();
        this.subscribe(observer);
        return observer.blockingGet();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingGet(@NonNull final T defaultValue) {
        Objects.requireNonNull(defaultValue, "defaultValue is null");
        final BlockingMultiObserver<T> observer = new BlockingMultiObserver<T>();
        this.subscribe(observer);
        return observer.blockingGet(defaultValue);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        this.blockingSubscribe(Functions.emptyConsumer(), Functions.ERROR_CONSUMER, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onSuccess) {
        this.blockingSubscribe(onSuccess, Functions.ERROR_CONSUMER, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError) {
        this.blockingSubscribe(onSuccess, onError, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final BlockingMultiObserver<T> observer = new BlockingMultiObserver<T>();
        this.subscribe(observer);
        observer.blockingConsume(onSuccess, onError, onComplete);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final MaybeObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        final BlockingDisposableMultiObserver<T> blockingObserver = new BlockingDisposableMultiObserver<T>();
        observer.onSubscribe(blockingObserver);
        this.subscribe(blockingObserver);
        blockingObserver.blockingConsume(observer);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> cache() {
        return RxJavaPlugins.onAssembly(new MaybeCache<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<U> cast(@NonNull final Class<? extends U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return this.map((Function<? super T, ? extends U>)Functions.castFunction((Class<? extends R>)clazz));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> compose(@NonNull final MaybeTransformer<? super T, ? extends R> transformer) {
        return wrap((MaybeSource<R>)Objects.requireNonNull(transformer, "transformer is null").apply(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> concatMap(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return (Maybe<R>)this.flatMap((Function<? super T, ? extends MaybeSource<?>>)mapper);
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
    public final <R> Maybe<R> concatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return (Maybe<R>)this.flatMapSingle((Function<? super T, ? extends SingleSource<?>>)mapper);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((MaybeSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> contains(@NonNull final Object item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new MaybeContains<Object>(this, item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Long> count() {
        return RxJavaPlugins.onAssembly((Single<Long>)new MaybeCount<Object>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> defaultIfEmpty(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new MaybeToSingle<T>(this, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> dematerialize(@NonNull final Function<? super T, Notification<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeDematerialize((Maybe<Object>)this, (Function<? super Object, Notification<Object>>)selector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<T> delay(final long time, @NonNull final TimeUnit unit) {
        return this.delay(time, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<T> delay(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.delay(time, unit, Schedulers.computation(), delayError);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delay(time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeDelay((MaybeSource<Object>)this, Math.max(0L, time), unit, scheduler, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @NonNull
    public final <U> Maybe<T> delay(@NonNull final Publisher<U> delayIndicator) {
        Objects.requireNonNull(delayIndicator, "delayIndicator is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeDelayOtherPublisher((MaybeSource<Object>)this, (Publisher<Object>)delayIndicator));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> delaySubscription(@NonNull final Publisher<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeDelaySubscriptionOtherPublisher((MaybeSource<Object>)this, (Publisher<Object>)subscriptionIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<T> delaySubscription(final long time, @NonNull final TimeUnit unit) {
        return this.delaySubscription(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> delaySubscription(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delaySubscription(Flowable.timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doAfterSuccess(@NonNull final Consumer<? super T> onAfterSuccess) {
        Objects.requireNonNull(onAfterSuccess, "onAfterSuccess is null");
        return RxJavaPlugins.onAssembly(new MaybeDoAfterSuccess((MaybeSource<Object>)this, (Consumer<? super Object>)onAfterSuccess));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doAfterTerminate(@NonNull final Action onAfterTerminate) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null"), Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doFinally(@NonNull final Action onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return RxJavaPlugins.onAssembly(new MaybeDoFinally((MaybeSource<Object>)this, onFinally));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnDispose(@NonNull final Action onDispose) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Objects.requireNonNull(onDispose, "onDispose is null")));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnComplete(@NonNull final Action onComplete) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Objects.requireNonNull(onComplete, "onComplete is null"), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnError(@NonNull final Consumer<? super Throwable> onError) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Functions.emptyConsumer(), Functions.emptyConsumer(), Objects.requireNonNull(onError, "onError is null"), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnEvent(@NonNull final BiConsumer<? super T, ? super Throwable> onEvent) {
        Objects.requireNonNull(onEvent, "onEvent is null");
        return RxJavaPlugins.onAssembly(new MaybeDoOnEvent((MaybeSource<Object>)this, (BiConsumer<? super Object, ? super Throwable>)onEvent));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnLifecycle(@NonNull final Consumer<? super Disposable> onSubscribe, @NonNull final Action onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return RxJavaPlugins.onAssembly(new MaybeDoOnLifecycle((Maybe<Object>)this, onSubscribe, onDispose));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnSubscribe(@NonNull final Consumer<? super Disposable> onSubscribe) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Objects.requireNonNull(onSubscribe, "onSubscribe is null"), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnTerminate(@NonNull final Action onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return RxJavaPlugins.onAssembly(new MaybeDoOnTerminate<T>(this, onTerminate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> doOnSuccess(@NonNull final Consumer<? super T> onSuccess) {
        return RxJavaPlugins.onAssembly(new MaybePeek((MaybeSource<Object>)this, Functions.emptyConsumer(), Objects.requireNonNull(onSuccess, "onSuccess is null"), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> filter(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new MaybeFilter((MaybeSource<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> flatMap(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeFlatten((MaybeSource<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> flatMap(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> onSuccessMapper, @NonNull final Function<? super Throwable, ? extends MaybeSource<? extends R>> onErrorMapper, @NonNull final Supplier<? extends MaybeSource<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onSuccessMapper, "onSuccessMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeFlatMapNotification((MaybeSource<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)onSuccessMapper, onErrorMapper, onCompleteSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Maybe<R> flatMap(@NonNull final Function<? super T, ? extends MaybeSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeFlatMapBiSelector((MaybeSource<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, (BiFunction<? super Object, ? super Object, ?>)combiner));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> flattenAsFlowable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new MaybeFlatMapIterableFlowable((MaybeSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> flattenAsObservable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new MaybeFlatMapIterableObservable((MaybeSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapObservable(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new MaybeFlatMapObservable((MaybeSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapPublisher(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new MaybeFlatMapPublisher((MaybeSource<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> flatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeFlatMapSingle((MaybeSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new MaybeFlatMapCompletable<Object>(this, mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> hide() {
        return RxJavaPlugins.onAssembly(new MaybeHide((MaybeSource<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable ignoreElement() {
        return RxJavaPlugins.onAssembly(new MaybeIgnoreElementCompletable<Object>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> isEmpty() {
        return RxJavaPlugins.onAssembly((Single<Boolean>)new MaybeIsEmptySingle<Object>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> lift(@NonNull final MaybeOperator<? extends R, ? super T> lift) {
        Objects.requireNonNull(lift, "lift is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeLift((MaybeSource<Object>)this, (MaybeOperator<?, ? super Object>)lift));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> map(@NonNull final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeMap((MaybeSource<Object>)this, (Function<? super Object, ?>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new MaybeMaterialize((Maybe<Object>)this));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge((MaybeSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> observeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeObserveOn((MaybeSource<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<U> ofType(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return (Maybe<U>)this.filter(Functions.isInstanceOf(clazz)).cast((Class<?>)clazz);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    public final <R> R to(@NonNull final MaybeConverter<T, ? extends R> converter) {
        return (R)Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> toFlowable() {
        if (this instanceof FuseToFlowable) {
            return ((FuseToFlowable)this).fuseToFlowable();
        }
        return RxJavaPlugins.onAssembly(new MaybeToFlowable<T>(this));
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
    public final Observable<T> toObservable() {
        if (this instanceof FuseToObservable) {
            return ((FuseToObservable)this).fuseToObservable();
        }
        return RxJavaPlugins.onAssembly(new MaybeToObservable<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> toSingle() {
        return RxJavaPlugins.onAssembly(new MaybeToSingle<T>(this, null));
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
        return RxJavaPlugins.onAssembly(new MaybeOnErrorComplete((MaybeSource<Object>)this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorResumeWith(@NonNull final MaybeSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.onErrorResumeNext(Functions.justFunction(fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorResumeNext(@NonNull final Function<? super Throwable, ? extends MaybeSource<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return RxJavaPlugins.onAssembly(new MaybeOnErrorNext((MaybeSource<Object>)this, fallbackSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorReturn(@NonNull final Function<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return RxJavaPlugins.onAssembly(new MaybeOnErrorReturn((MaybeSource<Object>)this, itemSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onErrorReturnItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return this.onErrorReturn(Functions.justFunction(item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new MaybeDetach((MaybeSource<Object>)this));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeat() {
        return this.repeat(Long.MAX_VALUE);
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
    public final Flowable<T> repeatUntil(@NonNull final BooleanSupplier stop) {
        return this.toFlowable().repeatUntil(stop);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeatWhen(@NonNull final Function<? super Flowable<Object>, ? extends Publisher<?>> handler) {
        return this.toFlowable().repeatWhen(handler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retry() {
        return this.retry(Long.MAX_VALUE, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retry(@NonNull final BiPredicate<? super Integer, ? super Throwable> predicate) {
        return this.toFlowable().retry(predicate).singleElement();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retry(final long times) {
        return this.retry(times, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retry(final long times, @NonNull final Predicate<? super Throwable> predicate) {
        return this.toFlowable().retry(times, predicate).singleElement();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retry(@NonNull final Predicate<? super Throwable> predicate) {
        return this.retry(Long.MAX_VALUE, predicate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retryUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return this.retry(Long.MAX_VALUE, Functions.predicateReverseFor(stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> retryWhen(@NonNull final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler) {
        return this.toFlowable().retryWhen(handler).singleElement();
    }
    
    @SchedulerSupport("none")
    public final void safeSubscribe(@NonNull final MaybeObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        this.subscribe(new SafeMaybeObserver<Object>(observer));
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
        return Flowable.concat((Publisher<? extends T>)Single.wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final MaybeSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return Flowable.concat((Publisher<? extends T>)wrap(other).toFlowable(), (Publisher<? extends T>)this.toFlowable());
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
        return this.subscribe(Functions.emptyConsumer(), Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess) {
        return this.subscribe(onSuccess, Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError) {
        return this.subscribe(onSuccess, onError, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        return this.subscribeWith(new MaybeCallbackObserver(onSuccess, onError, onComplete));
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onSuccess, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete, @NonNull final DisposableContainer container) {
        Objects.requireNonNull(onSuccess, "onSuccess is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        final DisposableAutoReleaseMultiObserver<T> observer = new DisposableAutoReleaseMultiObserver<T>(container, onSuccess, onError, onComplete);
        container.add(observer);
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @Override
    public final void subscribe(@NonNull MaybeObserver<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        observer = RxJavaPlugins.onSubscribe((Maybe<Object>)this, (MaybeObserver<? super Object>)observer);
        Objects.requireNonNull(observer, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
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
    
    protected abstract void subscribeActual(@NonNull final MaybeObserver<? super T> observer);
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> subscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeSubscribeOn((MaybeSource<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E extends MaybeObserver<? super T>> E subscribeWith(final E observer) {
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> switchIfEmpty(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new MaybeSwitchIfEmpty((MaybeSource<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> switchIfEmpty(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new MaybeSwitchIfEmptySingle<T>(this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> takeUntil(@NonNull final MaybeSource<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTakeUntilMaybe((MaybeSource<Object>)this, (MaybeSource<Object>)other));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> takeUntil(@NonNull final Publisher<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTakeUntilPublisher((MaybeSource<Object>)this, (Publisher<Object>)other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<Timed<T>> timeInterval() {
        return this.timeInterval(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<Timed<T>> timeInterval(@NonNull final Scheduler scheduler) {
        return this.timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<Timed<T>> timeInterval(@NonNull final TimeUnit unit) {
        return this.timeInterval(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<Timed<T>> timeInterval(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeTimeInterval((MaybeSource<Object>)this, unit, scheduler, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<Timed<T>> timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<Timed<T>> timestamp(@NonNull final Scheduler scheduler) {
        return this.timestamp(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<Timed<T>> timestamp(@NonNull final TimeUnit unit) {
        return this.timestamp(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<Timed<T>> timestamp(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeTimeInterval((MaybeSource<Object>)this, unit, scheduler, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<T> timeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.timeout(timeout, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Maybe<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final MaybeSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout(timeout, unit, Schedulers.computation(), fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final MaybeSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout(timer(timeout, unit, scheduler), fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.timeout(timer(timeout, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> timeout(@NonNull final MaybeSource<U> timeoutIndicator) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTimeoutMaybe((MaybeSource<Object>)this, (MaybeSource<Object>)timeoutIndicator, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> timeout(@NonNull final MaybeSource<U> timeoutIndicator, @NonNull final MaybeSource<? extends T> fallback) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTimeoutMaybe((MaybeSource<Object>)this, (MaybeSource<Object>)timeoutIndicator, fallback));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> timeout(@NonNull final Publisher<U> timeoutIndicator) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTimeoutPublisher((MaybeSource<Object>)this, (Publisher<Object>)timeoutIndicator, null));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Maybe<T> timeout(@NonNull final Publisher<U> timeoutIndicator, @NonNull final MaybeSource<? extends T> fallback) {
        Objects.requireNonNull(timeoutIndicator, "timeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return RxJavaPlugins.onAssembly((Maybe<T>)new MaybeTimeoutPublisher((MaybeSource<Object>)this, (Publisher<Object>)timeoutIndicator, fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Maybe<T> unsubscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new MaybeUnsubscribeOn((MaybeSource<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Maybe<R> zipWith(@NonNull final MaybeSource<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip((MaybeSource<?>)this, (MaybeSource<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper);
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
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromOptional(@NonNull final Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return optional.map((java.util.function.Function<? super T, ? extends Maybe<T>>)Maybe::just).orElseGet(Maybe::empty);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Maybe<T> fromCompletionStage(@NonNull final CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return RxJavaPlugins.onAssembly(new MaybeFromCompletionStage<T>(stage));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Maybe<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Maybe<R>)new MaybeMapOptional((Maybe<Object>)this, (Function<? super Object, Optional<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> toCompletionStage() {
        return this.subscribeWith(new CompletionStageConsumer(false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> toCompletionStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new CompletionStageConsumer(true, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final <R> Flowable<R> flattenStreamAsFlowable(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new MaybeFlattenStreamAsFlowable((Maybe<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flattenStreamAsObservable(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new MaybeFlattenStreamAsObservable((Maybe<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper));
    }
}
