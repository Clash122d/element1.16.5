// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableFlatMapStream;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableLastStageObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableSingleStageObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableFirstStageObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableCollectWithCollectorSingle;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableMapOptional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableFromStream;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.ObservableFromCompletionStage;
import java.util.concurrent.CompletionStage;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.TestObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableZipIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWithLatestFromMany;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWithLatestFrom;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWindowBoundarySelector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWindowBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableWindow;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableUnsubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HashMapSupplier;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableToListSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTimeout;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTimeoutTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTimeInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableThrottleLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableThrottleFirstTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeWhile;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeUntilPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeLastTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeLast;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTakeLastOne;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableIgnoreElements;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTake;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableSwitchMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableSwitchMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableSwitchMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchIfEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.DisposableAutoReleaseObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.LambdaObserver;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSkipWhile;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSkipUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSkipLastTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSkipLast;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSkip;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSingleSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSingleMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSerialized;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableScanSeed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableScan;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSampleWithObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSampleTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.SafeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRetryWhen;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRetryPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRetryBiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableReplay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRepeatWhen;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRepeatUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRepeat;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableReduceWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableReduceSeedSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableReduceMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservablePublishSelector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservablePublish;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDetach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableOnErrorReturn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableOnErrorNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableOnErrorComplete;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableObserveOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMergeWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMergeWithMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMergeWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMaterialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableLift;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableLastSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableLastMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableJoin;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableIgnoreElementsCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableHide;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableGroupJoin;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableGroupBy;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.GroupedObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.ForEachWhileObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableMapNotification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFilter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableElementAtSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableElementAtMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDoOnLifecycle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDoOnEach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDoFinally;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDoAfterNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDistinctUntilChanged;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDistinct;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDematerialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDelaySubscriptionOther;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDelay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Experimental;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDebounceTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDebounce;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableCountSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatWithMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableConcatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableConcatMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFlattenIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.ObservableConcatMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatMapEager;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatMapScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableScalarXMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableCollectSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableCache;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableBufferExactBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableBufferBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableBufferTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableBuffer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ArrayListSupplier;
import java.util.List;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableBlockingSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.FutureObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.BlockingObservableNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.BlockingObservableMostRecent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.BlockingObservableLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingLastObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.BlockingObservableIterable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BlockingFirstObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableAnySingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableAllSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableZip;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableUsing;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromUnsafeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableTimer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableSequenceEqualSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRangeLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRange;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableNever;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableJust;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableIntervalRange;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableGenerate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableInternalHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromRunnable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromPublisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromIterable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromFuture;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromCallable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromAction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableDefer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableConcatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function9;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function8;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function7;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function6;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function5;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function4;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function3;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableCombineLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableAmb;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public abstract class Observable<T> implements ObservableSource<T>
{
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> amb(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new ObservableAmb<T>(null, sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> ambArray(@NonNull final ObservableSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        final int len = sources.length;
        if (len == 0) {
            return empty();
        }
        if (len == 1) {
            return wrap((ObservableSource<T>)sources[0]);
        }
        return RxJavaPlugins.onAssembly(new ObservableAmb<T>(sources, null));
    }
    
    @CheckReturnValue
    public static int bufferSize() {
        return Flowable.bufferSize();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatest(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatest((Iterable<? extends ObservableSource<?>>)sources, combiner, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatest(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableCombineLatest(null, sources, combiner, s, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestArray(@NonNull final ObservableSource<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestArray((ObservableSource<?>[])sources, combiner, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestArray(@NonNull final ObservableSource<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableCombineLatest(sources, null, combiner, s, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2 }, (Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function3<? super T1, ? super T2, ? super T3, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final ObservableSource<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7, source8 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> combineLatest(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final ObservableSource<? extends T8> source8, @NonNull final ObservableSource<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(source9, "source9 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestArrayDelayError(@NonNull final ObservableSource<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestArrayDelayError((ObservableSource<?>[])sources, combiner, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestArrayDelayError(@NonNull final ObservableSource<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (sources.length == 0) {
            return empty();
        }
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableCombineLatest(sources, null, combiner, s, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestDelayError((Iterable<? extends ObservableSource<?>>)sources, combiner, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> combineLatestDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableCombineLatest(null, sources, combiner, s, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable((Iterable<?>)sources).concatMapDelayError((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return concat(sources, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableConcatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), bufferSize, ErrorMode.IMMEDIATE));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends T> source1, final ObservableSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concat(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3, @NonNull final ObservableSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArray(@NonNull final ObservableSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return wrap((ObservableSource<T>)sources[0]);
        }
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableConcatMap((ObservableSource<Object>)fromArray(sources), (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), bufferSize(), ErrorMode.BOUNDARY));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArrayDelayError(@NonNull final ObservableSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            final Observable<T> source = wrap((ObservableSource<T>)sources[0]);
            return source;
        }
        return concatDelayError((ObservableSource<? extends ObservableSource<? extends T>>)fromArray(sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArrayEager(@NonNull final ObservableSource<? extends T>... sources) {
        return concatArrayEager(bufferSize(), bufferSize(), sources);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArrayEager(final int maxConcurrency, final int bufferSize, @NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArrayEagerDelayError(@NonNull final ObservableSource<? extends T>... sources) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), sources);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> concatArrayEagerDelayError(final int maxConcurrency, final int bufferSize, @NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return concatDelayError((ObservableSource<? extends ObservableSource<? extends T>>)fromIterable((Iterable<?>)sources));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return concatDelayError(sources, bufferSize(), true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int bufferSize, final boolean tillTheEnd) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableConcatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), bufferSize, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEager(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEager(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEager(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEager(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return wrap(sources).concatMapEager((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEagerDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEagerDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).concatMapEagerDelayError((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEagerDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> concatEagerDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return wrap(sources).concatMapEagerDelayError((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> create(@NonNull final ObservableOnSubscribe<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new ObservableCreate<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> defer(@NonNull final Supplier<? extends ObservableSource<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new ObservableDefer<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> empty() {
        return RxJavaPlugins.onAssembly((Observable<T>)ObservableEmpty.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> error(@NonNull final Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new ObservableError<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> error(@NonNull final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error(Functions.justSupplier(throwable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromAction(@NonNull final Action action) {
        Objects.requireNonNull(action, "action is null");
        return RxJavaPlugins.onAssembly(new ObservableFromAction<T>(action));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> fromArray(@NonNull final T... items) {
        Objects.requireNonNull(items, "items is null");
        if (items.length == 0) {
            return empty();
        }
        if (items.length == 1) {
            return just(items[0]);
        }
        return RxJavaPlugins.onAssembly(new ObservableFromArray<T>(items));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromCallable(@NonNull final Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return RxJavaPlugins.onAssembly(new ObservableFromCallable<T>(callable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromCompletable(@NonNull final CompletableSource completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return RxJavaPlugins.onAssembly(new ObservableFromCompletable<T>(completableSource));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromFuture(@NonNull final Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return RxJavaPlugins.onAssembly(new ObservableFromFuture<T>(future, 0L, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromFuture(@NonNull final Future<? extends T> future, final long timeout, @NonNull final TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return RxJavaPlugins.onAssembly(new ObservableFromFuture<T>(future, timeout, unit));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromIterable(@NonNull final Iterable<? extends T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new ObservableFromIterable<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromMaybe(@NonNull final MaybeSource<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return RxJavaPlugins.onAssembly(new MaybeToObservable<T>(maybe));
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromPublisher(@NonNull final Publisher<? extends T> publisher) {
        Objects.requireNonNull(publisher, "publisher is null");
        return RxJavaPlugins.onAssembly(new ObservableFromPublisher<T>(publisher));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromRunnable(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return RxJavaPlugins.onAssembly(new ObservableFromRunnable<T>(run));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromSingle(@NonNull final SingleSource<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new SingleToObservable<T>((SingleSource<? extends T>)source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromSupplier(@NonNull final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new ObservableFromSupplier<T>(supplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> generate(@NonNull final Consumer<Emitter<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(Functions.nullSupplier(), (BiFunction<Object, Emitter<T>, Object>)ObservableInternalHelper.simpleGenerator((Consumer<Emitter<T>>)generator), Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Observable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiConsumer<S, Emitter<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, (BiFunction<S, Emitter<T>, S>)ObservableInternalHelper.simpleBiGenerator((BiConsumer<S, Emitter<T>>)generator), Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Observable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiConsumer<S, Emitter<T>> generator, @NonNull final Consumer<? super S> disposeState) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, (BiFunction<S, Emitter<T>, S>)ObservableInternalHelper.simpleBiGenerator((BiConsumer<S, Emitter<T>>)generator), disposeState);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Observable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiFunction<S, Emitter<T>, S> generator) {
        return generate(initialState, generator, Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Observable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiFunction<S, Emitter<T>, S> generator, @NonNull final Consumer<? super S> disposeState) {
        Objects.requireNonNull(initialState, "initialState is null");
        Objects.requireNonNull(generator, "generator is null");
        Objects.requireNonNull(disposeState, "disposeState is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableGenerate((Supplier<Object>)initialState, (BiFunction<Object, Emitter<Object>, Object>)generator, (Consumer<? super Object>)disposeState));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Observable<Long> interval(final long initialDelay, final long period, @NonNull final TimeUnit unit) {
        return interval(initialDelay, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Observable<Long> interval(final long initialDelay, final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Observable<Long>)new ObservableInterval(Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Observable<Long> interval(final long period, @NonNull final TimeUnit unit) {
        return interval(period, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Observable<Long> interval(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return interval(period, period, unit, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Observable<Long> intervalRange(final long start, final long count, final long initialDelay, final long period, @NonNull final TimeUnit unit) {
        return intervalRange(start, count, initialDelay, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Observable<Long> intervalRange(final long start, final long count, final long initialDelay, final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0L) {
            return empty().delay(initialDelay, unit, scheduler);
        }
        final long end = start + (count - 1L);
        if (start > 0L && end < 0L) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Observable<Long>)new ObservableIntervalRange(start, end, Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly(new ObservableJust<T>(item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        return fromArray(item1, item2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        return fromArray(item1, item2, item3);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        return fromArray(item1, item2, item3, item4);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        return fromArray(item1, item2, item3, item4, item5);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5, @NonNull final T item6) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        return fromArray(item1, item2, item3, item4, item5, item6);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5, @NonNull final T item6, @NonNull final T item7) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5, @NonNull final T item6, @NonNull final T item7, @NonNull final T item8) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5, @NonNull final T item6, @NonNull final T item7, @NonNull final T item8, @NonNull final T item9) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        Objects.requireNonNull(item9, "item9 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8, item9);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> just(@NonNull final T item1, @NonNull final T item2, @NonNull final T item3, @NonNull final T item4, @NonNull final T item5, @NonNull final T item6, @NonNull final T item7, @NonNull final T item8, @NonNull final T item9, @NonNull final T item10) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        Objects.requireNonNull(item7, "item7 is null");
        Objects.requireNonNull(item8, "item8 is null");
        Objects.requireNonNull(item9, "item9 is null");
        Objects.requireNonNull(item10, "item10 is null");
        return fromArray(item1, item2, item3, item4, item5, item6, item7, item8, item9, item10);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> mergeArray(final int maxConcurrency, final int bufferSize, @NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), maxConcurrency);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableFlatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), false, Integer.MAX_VALUE, bufferSize()));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableFlatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), false, maxConcurrency, bufferSize()));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), false, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), false, 3);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> merge(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3, @NonNull final ObservableSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), false, 4);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> mergeArray(@NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), sources.length);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> mergeArrayDelayError(final int maxConcurrency, final int bufferSize, @NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, final int maxConcurrency) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends ObservableSource<? extends T>>)Functions.identity(), true, maxConcurrency);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableFlatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), true, Integer.MAX_VALUE, bufferSize()));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int maxConcurrency) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableFlatMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), true, maxConcurrency, bufferSize()));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), true, 3);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> mergeDelayError(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final ObservableSource<? extends T> source3, @NonNull final ObservableSource<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap((Function<? super ObservableSource, ? extends ObservableSource<? extends T>>)Functions.identity(), true, 4);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Observable<T> mergeArrayDelayError(@NonNull final ObservableSource<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super ObservableSource<? extends T>, ? extends ObservableSource<? extends T>>)Functions.identity(), true, sources.length);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> never() {
        return RxJavaPlugins.onAssembly((Observable<T>)ObservableNever.INSTANCE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Observable<Integer> range(final int start, final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return empty();
        }
        if (count == 1) {
            return just(start);
        }
        if (start + (long)(count - 1) > 2147483647L) {
            throw new IllegalArgumentException("Integer overflow");
        }
        return RxJavaPlugins.onAssembly((Observable<Integer>)new ObservableRange(start, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static Observable<Long> rangeLong(final long start, final long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0L) {
            return empty();
        }
        if (count == 1L) {
            return just(start);
        }
        final long end = start + (count - 1L);
        if (start > 0L && end < 0L) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        return RxJavaPlugins.onAssembly((Observable<Long>)new ObservableRangeLong(start, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2) {
        return sequenceEqual((ObservableSource<?>)source1, (ObservableSource<?>)source2, (BiPredicate<? super Object, ? super Object>)ObjectHelper.equalsPredicate(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final BiPredicate<? super T, ? super T> isEqual) {
        return sequenceEqual((ObservableSource<?>)source1, (ObservableSource<?>)source2, (BiPredicate<? super Object, ? super Object>)isEqual, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, @NonNull final BiPredicate<? super T, ? super T> isEqual, final int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new ObservableSequenceEqualSingle<Object>(source1, source2, isEqual, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final ObservableSource<? extends T> source1, @NonNull final ObservableSource<? extends T> source2, final int bufferSize) {
        return sequenceEqual((ObservableSource<?>)source1, (ObservableSource<?>)source2, (BiPredicate<? super Object, ? super Object>)ObjectHelper.equalsPredicate(), bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> switchOnNext(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableSwitchMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), bufferSize, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> switchOnNext(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return switchOnNext(sources, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> switchOnNextDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources) {
        return switchOnNextDelayError(sources, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> switchOnNextDelayError(@NonNull final ObservableSource<? extends ObservableSource<? extends T>> sources, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableSwitchMap((ObservableSource<Object>)sources, (Function<? super Object, ? extends ObservableSource<?>>)Functions.identity(), bufferSize, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Observable<Long> timer(final long delay, @NonNull final TimeUnit unit) {
        return timer(delay, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public static Observable<Long> timer(final long delay, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Observable<Long>)new ObservableTimer(Math.max(delay, 0L), unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> unsafeCreate(@NonNull final ObservableSource<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof Observable) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return RxJavaPlugins.onAssembly(new ObservableFromUnsafeSource<T>(onSubscribe));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Observable<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends ObservableSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup) {
        return using((Supplier<?>)resourceSupplier, (Function<? super Object, ? extends ObservableSource<? extends T>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, true);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Observable<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends ObservableSource<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup, final boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableUsing(resourceSupplier, (Function<? super Object, ? extends ObservableSource<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> wrap(@NonNull final ObservableSource<T> source) {
        Objects.requireNonNull(source, "source is null");
        if (source instanceof Observable) {
            return RxJavaPlugins.onAssembly((Observable<T>)(Observable)source);
        }
        return RxJavaPlugins.onAssembly(new ObservableFromUnsafeSource<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> zip(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableZip(null, sources, zipper, bufferSize(), false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Observable<R> zip(@NonNull final Iterable<? extends ObservableSource<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableZip(null, sources, zipper, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper, final boolean delayError) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), delayError, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), delayError, bufferSize, (ObservableSource<?>[])new ObservableSource[] { source1, source2 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final ObservableSource<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7, source8 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> zip(@NonNull final ObservableSource<? extends T1> source1, @NonNull final ObservableSource<? extends T2> source2, @NonNull final ObservableSource<? extends T3> source3, @NonNull final ObservableSource<? extends T4> source4, @NonNull final ObservableSource<? extends T5> source5, @NonNull final ObservableSource<? extends T6> source6, @NonNull final ObservableSource<? extends T7> source7, @NonNull final ObservableSource<? extends T8> source8, @NonNull final ObservableSource<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (ObservableSource<?>[])new ObservableSource[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 });
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T, R> Observable<R> zipArray(@NonNull final Function<? super Object[], ? extends R> zipper, final boolean delayError, final int bufferSize, @NonNull final ObservableSource<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableZip(sources, null, zipper, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> all(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new ObservableAllSingle<Object>(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> ambWith(@NonNull final ObservableSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> any(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new ObservableAnySingle<Object>(this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingFirst() {
        final BlockingFirstObserver<T> observer = new BlockingFirstObserver<T>();
        this.subscribe(observer);
        final T v = observer.blockingGet();
        if (v != null) {
            return v;
        }
        throw new NoSuchElementException();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingFirst(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        final BlockingFirstObserver<T> observer = new BlockingFirstObserver<T>();
        this.subscribe(observer);
        final T v = observer.blockingGet();
        return (v != null) ? v : defaultItem;
    }
    
    @SchedulerSupport("none")
    public final void blockingForEach(@NonNull final Consumer<? super T> onNext) {
        this.blockingForEach(onNext, bufferSize());
    }
    
    @SchedulerSupport("none")
    public final void blockingForEach(@NonNull final Consumer<? super T> onNext, final int capacityHint) {
        Objects.requireNonNull(onNext, "onNext is null");
        final Iterator<T> it = this.blockingIterable(capacityHint).iterator();
        while (it.hasNext()) {
            try {
                onNext.accept(it.next());
                continue;
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                ((Disposable)it).dispose();
                throw ExceptionHelper.wrapOrThrow(e);
            }
            break;
        }
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingIterable() {
        return this.blockingIterable(bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingIterable(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return new BlockingObservableIterable<T>((ObservableSource<? extends T>)this, capacityHint);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingLast() {
        final BlockingLastObserver<T> observer = new BlockingLastObserver<T>();
        this.subscribe(observer);
        final T v = observer.blockingGet();
        if (v != null) {
            return v;
        }
        throw new NoSuchElementException();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingLast(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        final BlockingLastObserver<T> observer = new BlockingLastObserver<T>();
        this.subscribe(observer);
        final T v = observer.blockingGet();
        return (v != null) ? v : defaultItem;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingLatest() {
        return new BlockingObservableLatest<T>(this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingMostRecent(@NonNull final T initialItem) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return new BlockingObservableMostRecent<T>(this, initialItem);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingNext() {
        return new BlockingObservableNext<T>(this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingSingle() {
        final T v = this.singleElement().blockingGet();
        if (v == null) {
            throw new NoSuchElementException();
        }
        return v;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final T blockingSingle(@NonNull final T defaultItem) {
        return this.single(defaultItem).blockingGet();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Future<T> toFuture() {
        return this.subscribeWith(new FutureObserver());
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        ObservableBlockingSubscribe.subscribe((ObservableSource<?>)this);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext) {
        ObservableBlockingSubscribe.subscribe((ObservableSource<?>)this, (Consumer<? super Object>)onNext, (Consumer<? super Throwable>)Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        ObservableBlockingSubscribe.subscribe((ObservableSource<?>)this, (Consumer<? super Object>)onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        ObservableBlockingSubscribe.subscribe((ObservableSource<?>)this, (Consumer<? super Object>)onNext, onError, onComplete);
    }
    
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Observer<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        ObservableBlockingSubscribe.subscribe((ObservableSource<?>)this, (Observer<? super Object>)observer);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<List<T>> buffer(final int count) {
        return this.buffer(count, count);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<List<T>> buffer(final int count, final int skip) {
        return this.buffer(count, skip, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Observable<U> buffer(final int count, final int skip, @NonNull final Supplier<U> bufferSupplier) {
        ObjectHelper.verifyPositive(count, "count");
        ObjectHelper.verifyPositive(skip, "skip");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableBuffer((ObservableSource<Object>)this, count, skip, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Observable<U> buffer(final int count, @NonNull final Supplier<U> bufferSupplier) {
        return this.buffer(count, count, bufferSupplier);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit) {
        return this.buffer(timespan, timeskip, unit, Schedulers.computation(), ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.buffer(timespan, timeskip, unit, scheduler, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <U extends Collection<? super T>> Observable<U> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableBufferTimed((ObservableSource<Object>)this, timespan, timeskip, unit, scheduler, (Supplier<Collection>)bufferSupplier, Integer.MAX_VALUE, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit) {
        return this.buffer(timespan, unit, Schedulers.computation(), Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, final int count) {
        return this.buffer(timespan, unit, Schedulers.computation(), count);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int count) {
        return this.buffer(timespan, unit, scheduler, count, ArrayListSupplier.asSupplier(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <U extends Collection<? super T>> Observable<U> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int count, @NonNull final Supplier<U> bufferSupplier, final boolean restartTimerOnMaxSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        ObjectHelper.verifyPositive(count, "count");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableBufferTimed((ObservableSource<Object>)this, timespan, timespan, unit, scheduler, (Supplier<Collection>)bufferSupplier, count, restartTimerOnMaxSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.buffer(timespan, unit, scheduler, Integer.MAX_VALUE, ArrayListSupplier.asSupplier(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <TOpening, TClosing> Observable<List<T>> buffer(@NonNull final ObservableSource<? extends TOpening> openingIndicator, @NonNull final Function<? super TOpening, ? extends ObservableSource<? extends TClosing>> closingIndicator) {
        return this.buffer((ObservableSource<?>)openingIndicator, (Function<? super Object, ? extends ObservableSource<?>>)closingIndicator, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <TOpening, TClosing, U extends Collection<? super T>> Observable<U> buffer(@NonNull final ObservableSource<? extends TOpening> openingIndicator, @NonNull final Function<? super TOpening, ? extends ObservableSource<? extends TClosing>> closingIndicator, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableBufferBoundary((ObservableSource<Object>)this, openingIndicator, (Function<? super Object, ? extends ObservableSource<?>>)closingIndicator, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <B> Observable<List<T>> buffer(@NonNull final ObservableSource<B> boundaryIndicator) {
        return this.buffer(boundaryIndicator, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <B> Observable<List<T>> buffer(@NonNull final ObservableSource<B> boundaryIndicator, final int initialCapacity) {
        ObjectHelper.verifyPositive(initialCapacity, "initialCapacity");
        return this.buffer(boundaryIndicator, Functions.createArrayList(initialCapacity));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <B, U extends Collection<? super T>> Observable<U> buffer(@NonNull final ObservableSource<B> boundaryIndicator, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableBufferExactBoundary((ObservableSource<Object>)this, (ObservableSource<Object>)boundaryIndicator, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> cache() {
        return this.cacheWithInitialCapacity(16);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> cacheWithInitialCapacity(final int initialCapacity) {
        ObjectHelper.verifyPositive(initialCapacity, "initialCapacity");
        return RxJavaPlugins.onAssembly(new ObservableCache((Observable<Object>)this, initialCapacity));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> cast(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return this.map((Function<? super T, ? extends U>)Functions.castFunction((Class<? extends R>)clazz));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<U> collect(@NonNull final Supplier<? extends U> initialItemSupplier, @NonNull final BiConsumer<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItemSupplier, "initialItemSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((Single<U>)new ObservableCollectSingle((ObservableSource<Object>)this, initialItemSupplier, (BiConsumer<? super Object, ? super Object>)collector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<U> collectInto(@NonNull final U initialItem, @NonNull final BiConsumer<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return this.collect((Supplier<? extends U>)Functions.justSupplier(initialItem), collector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> compose(@NonNull final ObservableTransformer<? super T, ? extends R> composer) {
        return wrap((ObservableSource<R>)Objects.requireNonNull(composer, "composer is null").apply(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.concatMap(mapper, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMap((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, ErrorMode.IMMEDIATE));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return ObservableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> concatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapScheduler((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, ErrorMode.IMMEDIATE, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.concatMapDelayError(mapper, true, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean tillTheEnd, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMap((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return ObservableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean tillTheEnd, final int bufferSize, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapScheduler((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapEager(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.concatMapEager(mapper, Integer.MAX_VALUE, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapEager(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapEager((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, ErrorMode.IMMEDIATE, maxConcurrency, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapEagerDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapEagerDelayError(mapper, tillTheEnd, Integer.MAX_VALUE, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapEagerDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean tillTheEnd, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapEager((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, maxConcurrency, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.concatMapCompletable(mapper, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final int capacityHint) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return RxJavaPlugins.onAssembly(new ObservableConcatMapCompletable<Object>(this, mapper, ErrorMode.IMMEDIATE, capacityHint));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.concatMapCompletableDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean tillTheEnd) {
        return this.concatMapCompletableDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean tillTheEnd, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new ObservableConcatMapCompletable<Object>(this, mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> concatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableFlattenIterable((ObservableSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.concatMapMaybe(mapper, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapMaybe((Observable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, ErrorMode.IMMEDIATE, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.concatMapMaybeDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapMaybeDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean tillTheEnd, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapMaybe((Observable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.concatMapSingle(mapper, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapSingle((ObservableSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, ErrorMode.IMMEDIATE, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.concatMapSingleDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapSingleDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean tillTheEnd, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableConcatMapSingle((ObservableSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> concatWith(@NonNull final ObservableSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((ObservableSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> concatWith(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableConcatWithSingle((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> concatWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableConcatWithMaybe((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> concatWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableConcatWithCompletable((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> contains(@NonNull final Object item) {
        Objects.requireNonNull(item, "item is null");
        return this.any(Functions.equalsWith(item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Long> count() {
        return RxJavaPlugins.onAssembly((Single<Long>)new ObservableCountSingle<Object>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> debounce(@NonNull final Function<? super T, ? extends ObservableSource<U>> debounceIndicator) {
        Objects.requireNonNull(debounceIndicator, "debounceIndicator is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableDebounce((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<Object>>)debounceIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> debounce(final long timeout, @NonNull final TimeUnit unit) {
        return this.debounce(timeout, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> debounce(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableDebounceTimed((ObservableSource<Object>)this, timeout, unit, scheduler, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> debounce(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new ObservableDebounceTimed((ObservableSource<Object>)this, timeout, unit, scheduler, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> defaultIfEmpty(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return this.switchIfEmpty((ObservableSource<? extends T>)just(defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> delay(@NonNull final Function<? super T, ? extends ObservableSource<U>> itemDelayIndicator) {
        Objects.requireNonNull(itemDelayIndicator, "itemDelayIndicator is null");
        return this.flatMap((Function<? super T, ? extends ObservableSource<? extends T>>)ObservableInternalHelper.itemDelay((Function<? super T, ? extends ObservableSource<Object>>)itemDelayIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> delay(final long time, @NonNull final TimeUnit unit) {
        return this.delay(time, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> delay(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.delay(time, unit, Schedulers.computation(), delayError);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delay(time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableDelay((ObservableSource<Object>)this, time, unit, scheduler, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<T> delay(@NonNull final ObservableSource<U> subscriptionIndicator, @NonNull final Function<? super T, ? extends ObservableSource<V>> itemDelayIndicator) {
        return this.delaySubscription(subscriptionIndicator).delay((Function<? super T, ? extends ObservableSource<Object>>)itemDelayIndicator);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> delaySubscription(@NonNull final ObservableSource<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableDelaySubscriptionOther(this, (ObservableSource<Object>)subscriptionIndicator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> delaySubscription(final long time, @NonNull final TimeUnit unit) {
        return this.delaySubscription(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> delaySubscription(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delaySubscription(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> dematerialize(@NonNull final Function<? super T, Notification<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableDematerialize((ObservableSource<Object>)this, (Function<? super Object, ? extends Notification<Object>>)selector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> distinct() {
        return this.distinct(Functions.identity(), Functions.createHashSet());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Observable<T> distinct(@NonNull final Function<? super T, K> keySelector) {
        return this.distinct(keySelector, Functions.createHashSet());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Observable<T> distinct(@NonNull final Function<? super T, K> keySelector, @NonNull final Supplier<? extends Collection<? super K>> collectionSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableDistinct((ObservableSource<Object>)this, (Function<? super Object, Object>)keySelector, (Supplier<? extends Collection<? super Object>>)collectionSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> distinctUntilChanged() {
        return this.distinctUntilChanged(Functions.identity());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Observable<T> distinctUntilChanged(@NonNull final Function<? super T, K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableDistinctUntilChanged((ObservableSource<Object>)this, (Function<? super Object, Object>)keySelector, ObjectHelper.equalsPredicate()));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> distinctUntilChanged(@NonNull final BiPredicate<? super T, ? super T> comparer) {
        Objects.requireNonNull(comparer, "comparer is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableDistinctUntilChanged((ObservableSource<Object>)this, (Function<? super Object, Object>)Functions.identity(), (BiPredicate<? super Object, ? super Object>)comparer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doAfterNext(@NonNull final Consumer<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        return RxJavaPlugins.onAssembly(new ObservableDoAfterNext((ObservableSource<Object>)this, (Consumer<? super Object>)onAfterNext));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doAfterTerminate(@NonNull final Action onAfterTerminate) {
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return this.doOnEach(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, onAfterTerminate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doFinally(@NonNull final Action onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return RxJavaPlugins.onAssembly(new ObservableDoFinally((ObservableSource<Object>)this, onFinally));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnDispose(@NonNull final Action onDispose) {
        return this.doOnLifecycle(Functions.emptyConsumer(), onDispose);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnComplete(@NonNull final Action onComplete) {
        return this.doOnEach(Functions.emptyConsumer(), Functions.emptyConsumer(), onComplete, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    private Observable<T> doOnEach(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete, @NonNull final Action onAfterTerminate) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new ObservableDoOnEach((ObservableSource<Object>)this, (Consumer<? super Object>)onNext, onError, onComplete, onAfterTerminate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnEach(@NonNull final Consumer<? super Notification<T>> onNotification) {
        Objects.requireNonNull(onNotification, "onNotification is null");
        return this.doOnEach(Functions.notificationOnNext((Consumer<? super Notification<? super T>>)onNotification), Functions.notificationOnError((Consumer<? super Notification<Object>>)onNotification), Functions.notificationOnComplete((Consumer<? super Notification<Object>>)onNotification), Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnEach(@NonNull final Observer<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        return this.doOnEach(ObservableInternalHelper.observerOnNext(observer), ObservableInternalHelper.observerOnError(observer), ObservableInternalHelper.observerOnComplete(observer), Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnError(@NonNull final Consumer<? super Throwable> onError) {
        return this.doOnEach(Functions.emptyConsumer(), onError, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnLifecycle(@NonNull final Consumer<? super Disposable> onSubscribe, @NonNull final Action onDispose) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onDispose, "onDispose is null");
        return RxJavaPlugins.onAssembly(new ObservableDoOnLifecycle((Observable<Object>)this, onSubscribe, onDispose));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnNext(@NonNull final Consumer<? super T> onNext) {
        return this.doOnEach(onNext, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnSubscribe(@NonNull final Consumer<? super Disposable> onSubscribe) {
        return this.doOnLifecycle(onSubscribe, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> doOnTerminate(@NonNull final Action onTerminate) {
        Objects.requireNonNull(onTerminate, "onTerminate is null");
        return this.doOnEach(Functions.emptyConsumer(), Functions.actionConsumer(onTerminate), onTerminate, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> elementAt(final long index) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        return RxJavaPlugins.onAssembly(new ObservableElementAtMaybe<T>(this, index));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> elementAt(final long index, @NonNull final T defaultItem) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new ObservableElementAtSingle<T>(this, index, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> elementAtOrError(final long index) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        return RxJavaPlugins.onAssembly(new ObservableElementAtSingle<T>(this, index, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> filter(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableFilter((ObservableSource<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> firstElement() {
        return this.elementAt(0L);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> first(@NonNull final T defaultItem) {
        return this.elementAt(0L, defaultItem);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> firstOrError() {
        return this.elementAtOrError(0L);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.flatMap(mapper, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean delayErrors) {
        return this.flatMap(mapper, delayErrors, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency) {
        return this.flatMap(mapper, delayErrors, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Observable<R>)new ObservableFlatMap((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, delayErrors, maxConcurrency, bufferSize));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return ObservableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper, @NonNull final Function<? super Throwable, ? extends ObservableSource<? extends R>> onErrorMapper, @NonNull final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge((ObservableSource<? extends ObservableSource<? extends R>>)new ObservableMapNotification((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)onNextMapper, onErrorMapper, onCompleteSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> onNextMapper, @NonNull final Function<Throwable, ? extends ObservableSource<? extends R>> onErrorMapper, @NonNull final Supplier<? extends ObservableSource<? extends R>> onCompleteSupplier, final int maxConcurrency) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge((ObservableSource<? extends ObservableSource<? extends R>>)new ObservableMapNotification((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)onNextMapper, onErrorMapper, onCompleteSupplier), maxConcurrency);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int maxConcurrency) {
        return this.flatMap(mapper, false, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        return this.flatMap((Function<? super T, ? extends ObservableSource<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, false, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors) {
        return this.flatMap((Function<? super T, ? extends ObservableSource<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, delayErrors, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors, final int maxConcurrency) {
        return this.flatMap((Function<? super T, ? extends ObservableSource<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, delayErrors, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return this.flatMap((Function<? super T, ? extends ObservableSource<? extends R>>)ObservableInternalHelper.flatMapWithCombiner((Function<? super T, ? extends ObservableSource<?>>)mapper, (BiFunction<? super T, ? super Object, ?>)combiner), delayErrors, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> flatMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final int maxConcurrency) {
        return this.flatMap((Function<? super T, ? extends ObservableSource<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, false, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.flatMapCompletable(mapper, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new ObservableFlatMapCompletableCompletable<Object>(this, mapper, delayErrors));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableFlattenIterable((ObservableSource<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<V> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends V> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return this.flatMap((Function<? super T, ? extends ObservableSource<?>>)ObservableInternalHelper.flatMapIntoIterable((Function<? super T, ? extends Iterable<?>>)mapper), (BiFunction<? super T, ? super Object, ? extends V>)combiner, false, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.flatMapMaybe(mapper, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableFlatMapMaybe((ObservableSource<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, delayErrors));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.flatMapSingle(mapper, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableFlatMapSingle((ObservableSource<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, delayErrors));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEach(@NonNull final Consumer<? super T> onNext) {
        return this.subscribe(onNext);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext) {
        return this.forEachWhile(onNext, Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        return this.forEachWhile(onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final ForEachWhileObserver<T> o = new ForEachWhileObserver<T>(onNext, onError, onComplete);
        this.subscribe(o);
        return o;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Observable<GroupedObservable<K, T>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector) {
        return this.groupBy(keySelector, (Function<? super T, ? extends T>)Functions.identity(), false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Observable<GroupedObservable<K, T>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, final boolean delayError) {
        return this.groupBy(keySelector, (Function<? super T, ? extends T>)Functions.identity(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Observable<GroupedObservable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector) {
        return this.groupBy(keySelector, valueSelector, false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Observable<GroupedObservable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, final boolean delayError) {
        return this.groupBy(keySelector, valueSelector, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Observable<GroupedObservable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<GroupedObservable<K, V>>)new ObservableGroupBy((ObservableSource<Object>)this, (Function<? super Object, ?>)keySelector, (Function<? super Object, ?>)valueSelector, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <TRight, TLeftEnd, TRightEnd, R> Observable<R> groupJoin(@NonNull final ObservableSource<? extends TRight> other, @NonNull final Function<? super T, ? extends ObservableSource<TLeftEnd>> leftEnd, @NonNull final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, @NonNull final BiFunction<? super T, ? super Observable<TRight>, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableGroupJoin((ObservableSource<Object>)this, other, (Function<? super Object, ? extends ObservableSource<Object>>)leftEnd, (Function<? super Object, ? extends ObservableSource<Object>>)rightEnd, (BiFunction<? super Object, ? super Observable<Object>, ?>)resultSelector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> hide() {
        return RxJavaPlugins.onAssembly(new ObservableHide((ObservableSource<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable ignoreElements() {
        return RxJavaPlugins.onAssembly(new ObservableIgnoreElementsCompletable<Object>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> isEmpty() {
        return this.all(Functions.alwaysFalse());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <TRight, TLeftEnd, TRightEnd, R> Observable<R> join(@NonNull final ObservableSource<? extends TRight> other, @NonNull final Function<? super T, ? extends ObservableSource<TLeftEnd>> leftEnd, @NonNull final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd, @NonNull final BiFunction<? super T, ? super TRight, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableJoin((ObservableSource<Object>)this, other, (Function<? super Object, ? extends ObservableSource<Object>>)leftEnd, (Function<? super Object, ? extends ObservableSource<Object>>)rightEnd, (BiFunction<? super Object, ? super Object, ?>)resultSelector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> lastElement() {
        return RxJavaPlugins.onAssembly(new ObservableLastMaybe<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> last(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new ObservableLastSingle<T>(this, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> lastOrError() {
        return RxJavaPlugins.onAssembly(new ObservableLastSingle<T>(this, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> lift(@NonNull final ObservableOperator<? extends R, ? super T> lifter) {
        Objects.requireNonNull(lifter, "lifter is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableLift((ObservableSource<Object>)this, (ObservableOperator<?, ? super Object>)lifter));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> map(@NonNull final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableMap((ObservableSource<Object>)this, (Function<? super Object, ?>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new ObservableMaterialize((ObservableSource<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> mergeWith(@NonNull final ObservableSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge((ObservableSource<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> mergeWith(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableMergeWithSingle((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> mergeWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableMergeWithMaybe((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> mergeWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableMergeWithCompletable((Observable<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> observeOn(@NonNull final Scheduler scheduler) {
        return this.observeOn(scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> observeOn(@NonNull final Scheduler scheduler, final boolean delayError) {
        return this.observeOn(scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> observeOn(@NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new ObservableObserveOn((ObservableSource<Object>)this, scheduler, delayError, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<U> ofType(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return (Observable<U>)this.filter(Functions.isInstanceOf(clazz)).cast((Class<Object>)clazz);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorComplete() {
        return this.onErrorComplete(Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorComplete(@NonNull final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableOnErrorComplete((ObservableSource<Object>)this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorResumeNext(@NonNull final Function<? super Throwable, ? extends ObservableSource<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableOnErrorNext((ObservableSource<Object>)this, fallbackSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorResumeWith(@NonNull final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.onErrorResumeNext(Functions.justFunction(fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorReturn(@NonNull final Function<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableOnErrorReturn((ObservableSource<Object>)this, itemSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onErrorReturnItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return this.onErrorReturn(Functions.justFunction(item));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new ObservableDetach((ObservableSource<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableObservable<T> publish() {
        return RxJavaPlugins.onAssembly(new ObservablePublish<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> publish(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservablePublishSelector((ObservableSource<Object>)this, (Function<? super Observable<Object>, ? extends ObservableSource<Object>>)selector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> reduce(@NonNull final BiFunction<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly(new ObservableReduceMaybe<T>(this, reducer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> reduce(final R seed, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(seed, "seed is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((Single<R>)new ObservableReduceSeedSingle((ObservableSource<Object>)this, seed, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> reduceWith(@NonNull final Supplier<R> seedSupplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((Single<R>)new ObservableReduceWithSingle((ObservableSource<Object>)this, (Supplier<Object>)seedSupplier, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> repeat() {
        return this.repeat(Long.MAX_VALUE);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> repeat(final long times) {
        if (times < 0L) {
            throw new IllegalArgumentException("times >= 0 required but it was " + times);
        }
        if (times == 0L) {
            return empty();
        }
        return RxJavaPlugins.onAssembly(new ObservableRepeat((Observable<Object>)this, times));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> repeatUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return RxJavaPlugins.onAssembly(new ObservableRepeatUntil((Observable<Object>)this, stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> repeatWhen(@NonNull final Function<? super Observable<Object>, ? extends ObservableSource<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return RxJavaPlugins.onAssembly(new ObservableRepeatWhen((ObservableSource<Object>)this, handler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableObservable<T> replay() {
        return ObservableReplay.createFrom((ObservableSource<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final int bufferSize) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, bufferSize, false), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final int bufferSize, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, bufferSize, eagerTruncate), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit) {
        return this.replay(selector, bufferSize, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, bufferSize, time, unit, scheduler, false), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, bufferSize, time, unit, scheduler, eagerTruncate), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final long time, @NonNull final TimeUnit unit) {
        return this.replay(selector, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, time, unit, scheduler, false), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Observable<R> replay(@NonNull final Function<? super Observable<T>, ? extends ObservableSource<R>> selector, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.multicastSelector((Supplier<? extends ConnectableObservable<Object>>)ObservableInternalHelper.replaySupplier((Observable<Object>)this, time, unit, scheduler, eagerTruncate), (Function<? super Observable<Object>, ? extends ObservableSource<R>>)selector);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableObservable<T> replay(final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return ObservableReplay.create((ObservableSource<T>)this, bufferSize, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableObservable<T> replay(final int bufferSize, final boolean eagerTruncate) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return ObservableReplay.create((ObservableSource<T>)this, bufferSize, eagerTruncate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final ConnectableObservable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit) {
        return this.replay(bufferSize, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableObservable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.create((ObservableSource<T>)this, time, unit, scheduler, bufferSize, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableObservable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.create((ObservableSource<T>)this, time, unit, scheduler, bufferSize, eagerTruncate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final ConnectableObservable<T> replay(final long time, @NonNull final TimeUnit unit) {
        return this.replay(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableObservable<T> replay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.create((ObservableSource<T>)this, time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableObservable<T> replay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.create((ObservableSource<T>)this, time, unit, scheduler, eagerTruncate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retry() {
        return this.retry(Long.MAX_VALUE, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retry(@NonNull final BiPredicate<? super Integer, ? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableRetryBiPredicate((Observable<Object>)this, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retry(final long times) {
        return this.retry(times, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retry(final long times, @NonNull final Predicate<? super Throwable> predicate) {
        if (times < 0L) {
            throw new IllegalArgumentException("times >= 0 required but it was " + times);
        }
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableRetryPredicate((Observable<Object>)this, times, predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retry(@NonNull final Predicate<? super Throwable> predicate) {
        return this.retry(Long.MAX_VALUE, predicate);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retryUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return this.retry(Long.MAX_VALUE, Functions.predicateReverseFor(stop));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> retryWhen(@NonNull final Function<? super Observable<Throwable>, ? extends ObservableSource<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return RxJavaPlugins.onAssembly(new ObservableRetryWhen((ObservableSource<Object>)this, handler));
    }
    
    @SchedulerSupport("none")
    public final void safeSubscribe(@NonNull final Observer<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        if (observer instanceof SafeObserver) {
            this.subscribe(observer);
        }
        else {
            this.subscribe(new SafeObserver<Object>(observer));
        }
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> sample(final long period, @NonNull final TimeUnit unit) {
        return this.sample(period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> sample(final long period, @NonNull final TimeUnit unit, final boolean emitLast) {
        return this.sample(period, unit, Schedulers.computation(), emitLast);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableSampleTimed((ObservableSource<Object>)this, period, unit, scheduler, false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableSampleTimed((ObservableSource<Object>)this, period, unit, scheduler, emitLast, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new ObservableSampleTimed((ObservableSource<Object>)this, period, unit, scheduler, emitLast, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> sample(@NonNull final ObservableSource<U> sampler) {
        Objects.requireNonNull(sampler, "sampler is null");
        return RxJavaPlugins.onAssembly(new ObservableSampleWithObservable((ObservableSource<Object>)this, sampler, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> sample(@NonNull final ObservableSource<U> sampler, final boolean emitLast) {
        Objects.requireNonNull(sampler, "sampler is null");
        return RxJavaPlugins.onAssembly(new ObservableSampleWithObservable((ObservableSource<Object>)this, sampler, emitLast));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> scan(@NonNull final BiFunction<T, T, T> accumulator) {
        Objects.requireNonNull(accumulator, "accumulator is null");
        return RxJavaPlugins.onAssembly(new ObservableScan((ObservableSource<Object>)this, (BiFunction<Object, Object, Object>)accumulator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> scan(@NonNull final R initialValue, @NonNull final BiFunction<R, ? super T, R> accumulator) {
        Objects.requireNonNull(initialValue, "initialValue is null");
        return this.scanWith((Supplier<R>)Functions.justSupplier((R)initialValue), accumulator);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> scanWith(@NonNull final Supplier<R> seedSupplier, @NonNull final BiFunction<R, ? super T, R> accumulator) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(accumulator, "accumulator is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableScanSeed((ObservableSource<Object>)this, (Supplier<Object>)seedSupplier, (BiFunction<Object, ? super Object, Object>)accumulator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> serialize() {
        return RxJavaPlugins.onAssembly(new ObservableSerialized((Observable<Object>)this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> share() {
        return this.publish().refCount();
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> singleElement() {
        return RxJavaPlugins.onAssembly(new ObservableSingleMaybe<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> single(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new ObservableSingleSingle<T>((ObservableSource<? extends T>)this, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> singleOrError() {
        return RxJavaPlugins.onAssembly(new ObservableSingleSingle<T>((ObservableSource<? extends T>)this, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> skip(final long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 expected but it was " + count);
        }
        if (count == 0L) {
            return RxJavaPlugins.onAssembly(this);
        }
        return RxJavaPlugins.onAssembly(new ObservableSkip((ObservableSource<Object>)this, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> skip(final long time, @NonNull final TimeUnit unit) {
        return this.skipUntil(timer(time, unit));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> skip(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.skipUntil(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> skipLast(final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return RxJavaPlugins.onAssembly(this);
        }
        return RxJavaPlugins.onAssembly(new ObservableSkipLast((ObservableSource<Object>)this, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    @NonNull
    public final Observable<T> skipLast(final long time, @NonNull final TimeUnit unit) {
        return this.skipLast(time, unit, Schedulers.trampoline(), false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    @NonNull
    public final Observable<T> skipLast(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.skipLast(time, unit, Schedulers.trampoline(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.skipLast(time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        return this.skipLast(time, unit, scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly(new ObservableSkipLastTimed((ObservableSource<Object>)this, time, unit, scheduler, s, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> skipUntil(@NonNull final ObservableSource<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableSkipUntil((ObservableSource<Object>)this, (ObservableSource<Object>)other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> skipWhile(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableSkipWhile((ObservableSource<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> sorted() {
        return (Observable<T>)this.toList().toObservable().map((Function<? super List<List<T>>, ?>)Functions.listSorter(Functions.naturalComparator())).flatMapIterable((Function<? super Object, ? extends Iterable<?>>)Functions.identity());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> sorted(@NonNull final Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (Observable<T>)this.toList().toObservable().map((Function<? super List<List<T>>, ?>)Functions.listSorter((Comparator<? super Object>)comparator)).flatMapIterable((Function<? super Object, ? extends Iterable<?>>)Functions.identity());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWithIterable(@NonNull final Iterable<? extends T> items) {
        return concatArray(fromIterable((Iterable<?>)items), this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return concat((ObservableSource<? extends T>)Completable.wrap(other).toObservable(), (ObservableSource<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWith(@NonNull final SingleSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((ObservableSource<? extends T>)Single.wrap(other).toObservable(), (ObservableSource<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWith(@NonNull final MaybeSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((ObservableSource<? extends T>)Maybe.wrap(other).toObservable(), (ObservableSource<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWith(@NonNull final ObservableSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> startWithItem(@NonNull final T item) {
        return concatArray(just(item), this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public final Observable<T> startWithArray(@NonNull final T... items) {
        final Observable<T> fromArray = fromArray(items);
        if (fromArray == empty()) {
            return RxJavaPlugins.onAssembly(this);
        }
        return concatArray(fromArray, this);
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe() {
        return this.subscribe(Functions.emptyConsumer(), Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext) {
        return this.subscribe(onNext, Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        return this.subscribe(onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final LambdaObserver<T> ls = new LambdaObserver<T>(onNext, onError, onComplete, Functions.emptyConsumer());
        this.subscribe(ls);
        return ls;
    }
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete, @NonNull final DisposableContainer container) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        final DisposableAutoReleaseObserver<T> observer = new DisposableAutoReleaseObserver<T>(container, onNext, onError, onComplete);
        container.add(observer);
        this.subscribe(observer);
        return observer;
    }
    
    @SchedulerSupport("none")
    @Override
    public final void subscribe(@NonNull Observer<? super T> observer) {
        Objects.requireNonNull(observer, "observer is null");
        try {
            observer = RxJavaPlugins.onSubscribe((Observable<Object>)this, (Observer<? super Object>)observer);
            Objects.requireNonNull(observer, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            this.subscribeActual(observer);
        }
        catch (final NullPointerException e) {
            throw e;
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            RxJavaPlugins.onError(e2);
            final NullPointerException npe = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            npe.initCause(e2);
            throw npe;
        }
    }
    
    protected abstract void subscribeActual(@NonNull final Observer<? super T> observer);
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <E extends Observer<? super T>> E subscribeWith(final E observer) {
        this.subscribe(observer);
        return observer;
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> subscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableSubscribeOn((ObservableSource<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> switchIfEmpty(@NonNull final ObservableSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new ObservableSwitchIfEmpty((ObservableSource<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.switchMap(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMap(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMap((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, false));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return ObservableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable switchMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new ObservableSwitchMapCompletable<Object>(this, mapper, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Completable switchMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new ObservableSwitchMapCompletable<Object>(this, mapper, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMapMaybe((Observable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMapMaybe((Observable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMapSingle((Observable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMapSingle((Observable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, true));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper) {
        return this.switchMapDelayError(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> switchMapDelayError(@NonNull final Function<? super T, ? extends ObservableSource<? extends R>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Observable<R>)new ObservableSwitchMap((ObservableSource<Object>)this, (Function<? super Object, ? extends ObservableSource<?>>)mapper, bufferSize, true));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return ObservableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> take(final long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        return RxJavaPlugins.onAssembly(new ObservableTake((ObservableSource<Object>)this, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> take(final long time, @NonNull final TimeUnit unit) {
        return this.takeUntil(timer(time, unit));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> take(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeUntil(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> takeLast(final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return RxJavaPlugins.onAssembly(new ObservableIgnoreElements((ObservableSource<Object>)this));
        }
        if (count == 1) {
            return RxJavaPlugins.onAssembly(new ObservableTakeLastOne((ObservableSource<Object>)this));
        }
        return RxJavaPlugins.onAssembly(new ObservableTakeLast((ObservableSource<Object>)this, count));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    @NonNull
    public final Observable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit) {
        return this.takeLast(count, time, unit, Schedulers.trampoline(), false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeLast(count, time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        return RxJavaPlugins.onAssembly(new ObservableTakeLastTimed((ObservableSource<Object>)this, count, time, unit, scheduler, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    @NonNull
    public final Observable<T> takeLast(final long time, @NonNull final TimeUnit unit) {
        return this.takeLast(time, unit, Schedulers.trampoline(), false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:trampoline")
    @NonNull
    public final Observable<T> takeLast(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.takeLast(time, unit, Schedulers.trampoline(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeLast(time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        return this.takeLast(time, unit, scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        return this.takeLast(Long.MAX_VALUE, time, unit, scheduler, delayError, bufferSize);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U> Observable<T> takeUntil(@NonNull final ObservableSource<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableTakeUntil((ObservableSource<Object>)this, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> takeUntil(@NonNull final Predicate<? super T> stopPredicate) {
        Objects.requireNonNull(stopPredicate, "stopPredicate is null");
        return RxJavaPlugins.onAssembly(new ObservableTakeUntilPredicate((ObservableSource<Object>)this, (Predicate<? super Object>)stopPredicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> takeWhile(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableTakeWhile((ObservableSource<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> throttleFirst(final long windowDuration, @NonNull final TimeUnit unit) {
        return this.throttleFirst(windowDuration, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> throttleFirst(final long skipDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableThrottleFirstTimed((ObservableSource<Object>)this, skipDuration, unit, scheduler, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> throttleFirst(final long skipDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new ObservableThrottleFirstTimed((ObservableSource<Object>)this, skipDuration, unit, scheduler, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit) {
        return this.sample(intervalDuration, unit);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        return this.sample(intervalDuration, unit, scheduler, false, onDropped);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.sample(intervalDuration, unit, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit) {
        return this.throttleLatest(timeout, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, final boolean emitLast) {
        return this.throttleLatest(timeout, unit, Schedulers.computation(), emitLast);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.throttleLatest(timeout, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableThrottleLatest((Observable<Object>)this, timeout, unit, scheduler, emitLast, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new ObservableThrottleLatest((Observable<Object>)this, timeout, unit, scheduler, emitLast, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.debounce(timeout, unit);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.debounce(timeout, unit, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Observable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        return this.debounce(timeout, unit, scheduler, onDropped);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timeInterval() {
        return this.timeInterval(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timeInterval(@NonNull final Scheduler scheduler) {
        return this.timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timeInterval(@NonNull final TimeUnit unit) {
        return this.timeInterval(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timeInterval(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableTimeInterval((ObservableSource<Object>)this, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <V> Observable<T> timeout(@NonNull final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator) {
        return this.timeout0((ObservableSource<Object>)null, (Function<? super T, ? extends ObservableSource<Object>>)itemTimeoutIndicator, (ObservableSource<? extends T>)null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <V> Observable<T> timeout(@NonNull final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator, @NonNull final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0((ObservableSource<Object>)null, (Function<? super T, ? extends ObservableSource<Object>>)itemTimeoutIndicator, fallback);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> timeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.timeout0(timeout, unit, null, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, fallback, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, fallback, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.timeout0(timeout, unit, null, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<T> timeout(@NonNull final ObservableSource<U> firstTimeoutIndicator, @NonNull final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        return this.timeout0(firstTimeoutIndicator, (Function<? super T, ? extends ObservableSource<Object>>)itemTimeoutIndicator, (ObservableSource<? extends T>)null);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<T> timeout(@NonNull final ObservableSource<U> firstTimeoutIndicator, @NonNull final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator, @NonNull final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0((ObservableSource<Object>)firstTimeoutIndicator, (Function<? super T, ? extends ObservableSource<Object>>)itemTimeoutIndicator, fallback);
    }
    
    @NonNull
    private Observable<T> timeout0(final long timeout, @NonNull final TimeUnit unit, @Nullable final ObservableSource<? extends T> fallback, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableTimeoutTimed((Observable<Object>)this, timeout, unit, scheduler, fallback));
    }
    
    @NonNull
    private <U, V> Observable<T> timeout0(@NonNull final ObservableSource<U> firstTimeoutIndicator, @NonNull final Function<? super T, ? extends ObservableSource<V>> itemTimeoutIndicator, @Nullable final ObservableSource<? extends T> fallback) {
        Objects.requireNonNull(itemTimeoutIndicator, "itemTimeoutIndicator is null");
        return RxJavaPlugins.onAssembly((Observable<T>)new ObservableTimeout((Observable<Object>)this, (ObservableSource<Object>)firstTimeoutIndicator, (Function<? super Object, ? extends ObservableSource<Object>>)itemTimeoutIndicator, fallback));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timestamp(@NonNull final Scheduler scheduler) {
        return this.timestamp(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timestamp(@NonNull final TimeUnit unit) {
        return this.timestamp(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Timed<T>> timestamp(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return this.map((Function<? super T, ? extends Timed<T>>)Functions.timestampWith(unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> R to(@NonNull final ObservableConverter<T, ? extends R> converter) {
        return (R)Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toList() {
        return this.toList(16);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toList(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return RxJavaPlugins.onAssembly((Single<List<T>>)new ObservableToListSingle((ObservableSource<Object>)this, capacityHint));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Single<U> toList(@NonNull final Supplier<U> collectionSupplier) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return RxJavaPlugins.onAssembly((Single<U>)new ObservableToListSingle((ObservableSource<Object>)this, (Supplier<Collection>)collectionSupplier));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Single<Map<K, T>> toMap(@NonNull final Function<? super T, ? extends K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return this.collect((Supplier<? extends Map<K, T>>)HashMapSupplier.asSupplier(), (BiConsumer<? super Map<K, T>, ? super T>)Functions.toMapKeySelector((Function<? super T, ?>)keySelector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, V>> toMap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        return this.collect((Supplier<? extends Map<K, V>>)HashMapSupplier.asSupplier(), (BiConsumer<? super Map<K, V>, ? super T>)Functions.toMapKeyValueSelector((Function<? super T, ?>)keySelector, (Function<? super T, ?>)valueSelector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, V>> toMap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, @NonNull final Supplier<? extends Map<K, V>> mapSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        Objects.requireNonNull(mapSupplier, "mapSupplier is null");
        return this.collect(mapSupplier, (BiConsumer<? super Map<K, V>, ? super T>)Functions.toMapKeyValueSelector((Function<? super T, ?>)keySelector, (Function<? super T, ?>)valueSelector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K> Single<Map<K, Collection<T>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector) {
        final Function<? super T, ? extends T> valueSelector = (Function<? super T, ? extends T>)Functions.identity();
        final Supplier<Map<K, Collection<T>>> mapSupplier = HashMapSupplier.asSupplier();
        final Function<K, List<T>> collectionFactory = ArrayListSupplier.asFunction();
        return this.toMultimap(keySelector, valueSelector, (Supplier<? extends Map<K, Collection<T>>>)mapSupplier, (Function<? super K, ? extends Collection<? super T>>)collectionFactory);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector, final Function<? super T, ? extends V> valueSelector) {
        final Supplier<Map<K, Collection<V>>> mapSupplier = HashMapSupplier.asSupplier();
        final Function<K, List<V>> collectionFactory = ArrayListSupplier.asFunction();
        return this.toMultimap(keySelector, valueSelector, (Supplier<? extends Map<K, Collection<V>>>)mapSupplier, (Function<? super K, ? extends Collection<? super V>>)collectionFactory);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, @NonNull final Supplier<? extends Map<K, Collection<V>>> mapSupplier, @NonNull final Function<? super K, ? extends Collection<? super V>> collectionFactory) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        Objects.requireNonNull(mapSupplier, "mapSupplier is null");
        Objects.requireNonNull(collectionFactory, "collectionFactory is null");
        return this.collect(mapSupplier, (BiConsumer<? super Map<K, Collection<V>>, ? super T>)Functions.toMultimapKeyValueSelector((Function<? super T, ?>)keySelector, (Function<? super T, ?>)valueSelector, (Function<? super Object, ? extends Collection<? super Object>>)collectionFactory));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, @NonNull final Supplier<Map<K, Collection<V>>> mapSupplier) {
        return this.toMultimap(keySelector, valueSelector, (Supplier<? extends Map<K, Collection<V>>>)mapSupplier, (Function<? super K, ? extends Collection<? super V>>)ArrayListSupplier.asFunction());
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> toFlowable(@NonNull final BackpressureStrategy strategy) {
        Objects.requireNonNull(strategy, "strategy is null");
        final Flowable<T> f = new FlowableFromObservable<T>(this);
        switch (strategy) {
            case DROP: {
                return f.onBackpressureDrop();
            }
            case LATEST: {
                return f.onBackpressureLatest();
            }
            case MISSING: {
                return f;
            }
            case ERROR: {
                return RxJavaPlugins.onAssembly(new FlowableOnBackpressureError((Flowable<Object>)f));
            }
            default: {
                return f.onBackpressureBuffer();
            }
        }
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList() {
        return this.toSortedList(Functions.naturalComparator());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return this.toList().map((Function<? super List<T>, ? extends List<T>>)Functions.listSorter((Comparator<? super Object>)comparator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator, final int capacityHint) {
        Objects.requireNonNull(comparator, "comparator is null");
        return this.toList(capacityHint).map((Function<? super List<T>, ? extends List<T>>)Functions.listSorter((Comparator<? super Object>)comparator));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(final int capacityHint) {
        return this.toSortedList(Functions.naturalComparator(), capacityHint);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> unsubscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableUnsubscribeOn((ObservableSource<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Observable<T>> window(final long count) {
        return this.window(count, count, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Observable<T>> window(final long count, final long skip) {
        return this.window(count, skip, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<Observable<T>> window(final long count, final long skip, final int bufferSize) {
        ObjectHelper.verifyPositive(count, "count");
        ObjectHelper.verifyPositive(skip, "skip");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new ObservableWindow((ObservableSource<Object>)this, count, skip, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit) {
        return this.window(timespan, timeskip, unit, Schedulers.computation(), bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.window(timespan, timeskip, unit, scheduler, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int bufferSize) {
        ObjectHelper.verifyPositive(timespan, "timespan");
        ObjectHelper.verifyPositive(timeskip, "timeskip");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        return RxJavaPlugins.onAssembly(new ObservableWindowTimed((Observable<Object>)this, timespan, timeskip, unit, scheduler, Long.MAX_VALUE, bufferSize, false));
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit) {
        return this.window(timespan, unit, Schedulers.computation(), Long.MAX_VALUE, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, final long count) {
        return this.window(timespan, unit, Schedulers.computation(), count, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, final long count, final boolean restart) {
        return this.window(timespan, unit, Schedulers.computation(), count, restart);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.window(timespan, unit, scheduler, Long.MAX_VALUE, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count) {
        return this.window(timespan, unit, scheduler, count, false);
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count, final boolean restart) {
        return this.window(timespan, unit, scheduler, count, restart, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<Observable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count, final boolean restart, final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        ObjectHelper.verifyPositive(count, "count");
        return RxJavaPlugins.onAssembly(new ObservableWindowTimed((Observable<Object>)this, timespan, timespan, unit, scheduler, count, bufferSize, restart));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <B> Observable<Observable<T>> window(@NonNull final ObservableSource<B> boundaryIndicator) {
        return this.window(boundaryIndicator, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <B> Observable<Observable<T>> window(@NonNull final ObservableSource<B> boundaryIndicator, final int bufferSize) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<Observable<T>>)new ObservableWindowBoundary((ObservableSource<Object>)this, (ObservableSource<Object>)boundaryIndicator, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<Observable<T>> window(@NonNull final ObservableSource<U> openingIndicator, @NonNull final Function<? super U, ? extends ObservableSource<V>> closingIndicator) {
        return this.window(openingIndicator, (Function<? super U, ? extends ObservableSource<Object>>)closingIndicator, bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Observable<Observable<T>> window(@NonNull final ObservableSource<U> openingIndicator, @NonNull final Function<? super U, ? extends ObservableSource<V>> closingIndicator, final int bufferSize) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Observable<Observable<T>>)new ObservableWindowBoundarySelector((ObservableSource<Object>)this, (ObservableSource<Object>)openingIndicator, (Function<? super Object, ? extends ObservableSource<Object>>)closingIndicator, bufferSize));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> withLatestFrom(@NonNull final ObservableSource<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableWithLatestFrom((ObservableSource<Object>)this, (BiFunction<? super Object, ? super Object, ?>)combiner, other));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, R> Observable<R> withLatestFrom(@NonNull final ObservableSource<T1> source1, @NonNull final ObservableSource<T2> source2, @NonNull final Function3<? super T, ? super T1, ? super T2, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new ObservableSource[] { source1, source2 }, f);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, T3, R> Observable<R> withLatestFrom(@NonNull final ObservableSource<T1> source1, @NonNull final ObservableSource<T2> source2, @NonNull final ObservableSource<T3> source3, @NonNull final Function4<? super T, ? super T1, ? super T2, ? super T3, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new ObservableSource[] { source1, source2, source3 }, f);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, T3, T4, R> Observable<R> withLatestFrom(@NonNull final ObservableSource<T1> source1, @NonNull final ObservableSource<T2> source2, @NonNull final ObservableSource<T3> source3, @NonNull final ObservableSource<T4> source4, @NonNull final Function5<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new ObservableSource[] { source1, source2, source3, source4 }, f);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> withLatestFrom(@NonNull final ObservableSource<?>[] others, @NonNull final Function<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableWithLatestFromMany((ObservableSource<Object>)this, others, (Function<? super Object[], Object>)combiner));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> withLatestFrom(@NonNull final Iterable<? extends ObservableSource<?>> others, @NonNull final Function<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableWithLatestFromMany((ObservableSource<Object>)this, others, (Function<? super Object[], Object>)combiner));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> zipWith(@NonNull final Iterable<U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableZipIterable(this, (Iterable<Object>)other, (BiFunction<? super Object, ? super Object, ?>)zipper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> zipWith(@NonNull final ObservableSource<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip((ObservableSource<?>)this, (ObservableSource<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> zipWith(@NonNull final ObservableSource<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper, final boolean delayError) {
        return zip((ObservableSource<?>)this, (ObservableSource<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper, delayError);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Observable<R> zipWith(@NonNull final ObservableSource<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper, final boolean delayError, final int bufferSize) {
        return zip((ObservableSource<?>)this, (ObservableSource<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper, delayError, bufferSize);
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
    public static <T> Observable<T> fromOptional(@NonNull final Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return optional.map((java.util.function.Function<? super T, ? extends Observable<T>>)Observable::just).orElseGet(Observable::empty);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromCompletionStage(@NonNull final CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return RxJavaPlugins.onAssembly(new ObservableFromCompletionStage<T>(stage));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Observable<T> fromStream(@NonNull final Stream<T> stream) {
        Objects.requireNonNull(stream, "stream is null");
        return RxJavaPlugins.onAssembly(new ObservableFromStream<T>(stream));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableMapOptional((Observable<Object>)this, (Function<? super Object, Optional<?>>)mapper));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R, A> Single<R> collect(@NonNull final Collector<? super T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((Single<R>)new ObservableCollectWithCollectorSingle((Observable<Object>)this, (Collector<? super Object, Object, Object>)collector));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> firstStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new ObservableFirstStageObserver(true, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> singleStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new ObservableSingleStageObserver(true, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> lastStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new ObservableLastStageObserver(true, defaultItem));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> firstOrErrorStage() {
        return this.subscribeWith(new ObservableFirstStageObserver(false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> singleOrErrorStage() {
        return this.subscribeWith(new ObservableSingleStageObserver(false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> lastOrErrorStage() {
        return this.subscribeWith(new ObservableLastStageObserver(false, null));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Stream<T> blockingStream() {
        return this.blockingStream(bufferSize());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Stream<T> blockingStream(final int capacityHint) {
        final Iterator<T> iterator = this.blockingIterable(capacityHint).iterator();
        return (Stream)StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<?>)iterator, 0), false).onClose((Disposable)iterator::dispose);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> concatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        return (Observable<R>)this.flatMapStream((Function<? super T, ? extends Stream<?>>)mapper);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final <R> Observable<R> flatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Observable<R>)new ObservableFlatMapStream((Observable<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper));
    }
}
