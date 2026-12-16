// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableFlatMapStream;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableLastStageSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableSingleStageSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableFirstStageSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableCollectWithCollectorSingle;
import java.util.stream.Collector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableMapOptional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableFromStream;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8.FlowableFromCompletionStage;
import java.util.concurrent.CompletionStage;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.TestSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableZipIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWithLatestFromMany;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWithLatestFrom;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowBoundarySelector;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWindowTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableWindow;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableUnsubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableFromPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.HashMapSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableToListSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTimeout;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTimeoutTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTimeInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Timed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableThrottleLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableThrottleFirstTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeWhile;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeUntilPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeLastTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeLast;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTakeLastOne;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableIgnoreElements;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTake;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchIfEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSubscribeOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.StrictSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.DisposableAutoReleaseSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.DisposableContainer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.LambdaSubscriber;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSkipWhile;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSkipUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSkipLastTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSkipLast;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSkip;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSingleSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSingleMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSerialized;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableScanSeed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableScan;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSamplePublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSampleTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SafeSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRetryWhen;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRetryPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRetryBiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRepeatWhen;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRepeatUntil;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRepeat;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableReduceWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableReduceSeedSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableReduceMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.ImmediateThinScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowablePublish;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowablePublishMulticast;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDetach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnErrorReturn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnErrorNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnErrorComplete;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureReduceWith;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureReduce;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureDrop;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureBufferStrategy;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureBuffer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMergeWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMergeWithMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMergeWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMaterialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableLift;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableLastSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableLastMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableJoin;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableIgnoreElementsCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableHide;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableGroupJoin;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableGroupBy;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.GroupedFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.ForEachWhileSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapCompletableCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableMapNotification;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFilter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableElementAtSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableElementAtMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDoOnLifecycle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDoOnEach;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDoAfterNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDoFinally;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDistinctUntilChanged;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDistinct;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDematerialize;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDelaySubscriptionOther;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDelay;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Experimental;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDebounceTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDebounce;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableCountSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatWithCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatWithMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatWithSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableConcatMapSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableConcatMapMaybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFlattenIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed.FlowableConcatMapCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatMapScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableScalarXMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatMap;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableCollectSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableCache;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableBufferExactBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableBufferBoundary;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableBufferTimed;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableBuffer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ArrayListSupplier;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableBlockingSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.FutureSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.BlockingFlowableNext;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.BlockingFlowableMostRecent;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.BlockingFlowableLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BlockingLastSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.BlockingFlowableIterable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BlockingFirstSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableAnySingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableAllSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Predicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableZip;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableUsing;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableTimer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableSequenceEqualSingle;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiPredicate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRangeLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableRange;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableNever;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableJust;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableIntervalRange;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableInterval;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableGenerate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableInternalHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.single.SingleToFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromRunnable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.maybe.MaybeToFlowable;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromFuture;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromCompletable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromCallable;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromAction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableError;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableEmpty;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableDefer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableCreate;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatMapEagerPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatMapEager;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableConcatArray;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function9;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function8;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function7;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function6;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function5;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function4;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function3;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableCombineLatest;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureKind;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.BackpressureSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable.FlowableAmb;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public abstract class Flowable<T> implements Publisher<T>
{
    static final int BUFFER_SIZE;
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> amb(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableAmb<T>(null, sources));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> ambArray(@NonNull final Publisher<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        final int len = sources.length;
        if (len == 0) {
            return empty();
        }
        if (len == 1) {
            return fromPublisher(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new FlowableAmb<T>(sources, null));
    }
    
    @CheckReturnValue
    public static int bufferSize() {
        return Flowable.BUFFER_SIZE;
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestArray(@NonNull final Publisher<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestArray((Publisher<?>[])sources, combiner, bufferSize());
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestArray(@NonNull final Publisher<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableCombineLatest(sources, combiner, bufferSize, false));
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatest(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatest((Iterable<? extends Publisher<?>>)sources, combiner, bufferSize());
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatest(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableCombineLatest(sources, combiner, bufferSize, false));
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestArrayDelayError(@NonNull final Publisher<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestArrayDelayError((Publisher<?>[])sources, combiner, bufferSize());
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestArrayDelayError(@NonNull final Publisher<? extends T>[] sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (sources.length == 0) {
            return empty();
        }
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableCombineLatest(sources, combiner, bufferSize, true));
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner) {
        return combineLatestDelayError((Iterable<? extends Publisher<?>>)sources, combiner, bufferSize());
    }
    
    @SchedulerSupport("none")
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T, R> Flowable<R> combineLatestDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> combiner, final int bufferSize) {
        Objects.requireNonNull(sources, "sources is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableCombineLatest(sources, combiner, bufferSize, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2 }, (Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function3<? super T1, ? super T2, ? super T3, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Publisher<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7, source8 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Flowable<R> combineLatest(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Publisher<? extends T8> source8, @NonNull final Publisher<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> combiner) {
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
        return combineLatestArray((Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 }, (Function<? super Object[], ? extends R>)Functions.toFunction((Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R>)combiner), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable((Iterable<?>)sources).concatMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), false, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return concat(sources, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int prefetch) {
        return fromPublisher((Publisher<?>)sources).concatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return concatArray(source1, source2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return concatArray(source1, source2, source3);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concat(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3, @NonNull final Publisher<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return concatArray(source1, source2, source3, source4);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArray(@NonNull final Publisher<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return fromPublisher(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new FlowableConcatArray<T>(sources, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayDelayError(@NonNull final Publisher<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        if (sources.length == 1) {
            return fromPublisher(sources[0]);
        }
        return RxJavaPlugins.onAssembly(new FlowableConcatArray<T>(sources, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEager(@NonNull final Publisher<? extends T>... sources) {
        return concatArrayEager(bufferSize(), bufferSize(), sources);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEager(final int maxConcurrency, final int prefetch, @NonNull final Publisher<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapEager(new FlowableFromArray<Object>(sources), (Function<? super Object, ? extends Publisher<?>>)Functions.identity(), maxConcurrency, prefetch, ErrorMode.IMMEDIATE));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEagerDelayError(@NonNull final Publisher<? extends T>... sources) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), sources);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> concatArrayEagerDelayError(final int maxConcurrency, final int prefetch, @NonNull final Publisher<? extends T>... sources) {
        return fromArray(sources).concatMapEagerDelayError((Function<? super Publisher<? extends T>, ? extends Publisher<? extends T>>)Functions.identity(), true, maxConcurrency, prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        Objects.requireNonNull(sources, "sources is null");
        return fromIterable((Iterable<?>)sources).concatMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return concatDelayError(sources, bufferSize(), true);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int prefetch, final boolean tillTheEnd) {
        return fromPublisher((Publisher<?>)sources).concatMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), tillTheEnd, prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapEager(new FlowableFromIterable<Object>(sources), (Function<? super Object, ? extends Publisher<?>>)Functions.identity(), maxConcurrency, prefetch, ErrorMode.BOUNDARY));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return concatEager(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEager(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapEagerPublisher((Publisher<Object>)sources, (Function<? super Object, ? extends Publisher<?>>)Functions.identity(), maxConcurrency, prefetch, ErrorMode.IMMEDIATE));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapEager(new FlowableFromIterable<Object>(sources), (Function<? super Object, ? extends Publisher<?>>)Functions.identity(), maxConcurrency, prefetch, ErrorMode.END));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return concatEagerDelayError(sources, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> concatEagerDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableConcatMapEagerPublisher((Publisher<Object>)sources, (Function<? super Object, ? extends Publisher<?>>)Functions.identity(), maxConcurrency, prefetch, ErrorMode.END));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> create(@NonNull final FlowableOnSubscribe<T> source, @NonNull final BackpressureStrategy mode) {
        Objects.requireNonNull(source, "source is null");
        Objects.requireNonNull(mode, "mode is null");
        return RxJavaPlugins.onAssembly(new FlowableCreate<T>(source, mode));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> defer(@NonNull final Supplier<? extends Publisher<? extends T>> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new FlowableDefer<T>(supplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> empty() {
        return RxJavaPlugins.onAssembly((Flowable<T>)FlowableEmpty.INSTANCE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> error(@NonNull final Supplier<? extends Throwable> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new FlowableError<T>(supplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> error(@NonNull final Throwable throwable) {
        Objects.requireNonNull(throwable, "throwable is null");
        return error(Functions.justSupplier(throwable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public static <T> Flowable<T> fromAction(@NonNull final Action action) {
        Objects.requireNonNull(action, "action is null");
        return RxJavaPlugins.onAssembly(new FlowableFromAction<T>(action));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> fromArray(@NonNull final T... items) {
        Objects.requireNonNull(items, "items is null");
        if (items.length == 0) {
            return empty();
        }
        if (items.length == 1) {
            return just(items[0]);
        }
        return RxJavaPlugins.onAssembly(new FlowableFromArray<T>(items));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromCallable(@NonNull final Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return RxJavaPlugins.onAssembly(new FlowableFromCallable<T>(callable));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public static <T> Flowable<T> fromCompletable(@NonNull final CompletableSource completableSource) {
        Objects.requireNonNull(completableSource, "completableSource is null");
        return RxJavaPlugins.onAssembly(new FlowableFromCompletable<T>(completableSource));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromFuture(@NonNull final Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return RxJavaPlugins.onAssembly(new FlowableFromFuture<T>(future, 0L, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromFuture(@NonNull final Future<? extends T> future, final long timeout, @NonNull final TimeUnit unit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(unit, "unit is null");
        return RxJavaPlugins.onAssembly(new FlowableFromFuture<T>(future, timeout, unit));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromIterable(@NonNull final Iterable<? extends T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new FlowableFromIterable<T>(source));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> Flowable<T> fromMaybe(@NonNull final MaybeSource<T> maybe) {
        Objects.requireNonNull(maybe, "maybe is null");
        return RxJavaPlugins.onAssembly(new MaybeToFlowable<T>(maybe));
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromObservable(@NonNull final ObservableSource<T> source, @NonNull final BackpressureStrategy strategy) {
        Objects.requireNonNull(source, "source is null");
        Objects.requireNonNull(strategy, "strategy is null");
        final Flowable<T> f = new FlowableFromObservable<T>(source);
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
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromPublisher(@NonNull final Publisher<? extends T> publisher) {
        if (publisher instanceof Flowable) {
            return RxJavaPlugins.onAssembly((Flowable<T>)(Flowable)publisher);
        }
        Objects.requireNonNull(publisher, "publisher is null");
        return RxJavaPlugins.onAssembly(new FlowableFromPublisher<T>(publisher));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public static <T> Flowable<T> fromRunnable(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return RxJavaPlugins.onAssembly(new FlowableFromRunnable<T>(run));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public static <T> Flowable<T> fromSingle(@NonNull final SingleSource<T> source) {
        Objects.requireNonNull(source, "source is null");
        return RxJavaPlugins.onAssembly(new SingleToFlowable<T>((SingleSource<? extends T>)source));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromSupplier(@NonNull final Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, "supplier is null");
        return RxJavaPlugins.onAssembly(new FlowableFromSupplier<T>(supplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> generate(@NonNull final Consumer<Emitter<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(Functions.nullSupplier(), (BiFunction<Object, Emitter<T>, Object>)FlowableInternalHelper.simpleGenerator((Consumer<Emitter<T>>)generator), Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Flowable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiConsumer<S, Emitter<T>> generator) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, (BiFunction<S, Emitter<T>, S>)FlowableInternalHelper.simpleBiGenerator((BiConsumer<S, Emitter<T>>)generator), Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Flowable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiConsumer<S, Emitter<T>> generator, @NonNull final Consumer<? super S> disposeState) {
        Objects.requireNonNull(generator, "generator is null");
        return generate(initialState, (BiFunction<S, Emitter<T>, S>)FlowableInternalHelper.simpleBiGenerator((BiConsumer<S, Emitter<T>>)generator), disposeState);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Flowable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiFunction<S, Emitter<T>, S> generator) {
        return generate(initialState, generator, Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, S> Flowable<T> generate(@NonNull final Supplier<S> initialState, @NonNull final BiFunction<S, Emitter<T>, S> generator, @NonNull final Consumer<? super S> disposeState) {
        Objects.requireNonNull(initialState, "initialState is null");
        Objects.requireNonNull(generator, "generator is null");
        Objects.requireNonNull(disposeState, "disposeState is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableGenerate((Supplier<Object>)initialState, (BiFunction<Object, Emitter<Object>, Object>)generator, (Consumer<? super Object>)disposeState));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Flowable<Long> interval(final long initialDelay, final long period, @NonNull final TimeUnit unit) {
        return interval(initialDelay, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public static Flowable<Long> interval(final long initialDelay, final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Flowable<Long>)new FlowableInterval(Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Flowable<Long> interval(final long period, @NonNull final TimeUnit unit) {
        return interval(period, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public static Flowable<Long> interval(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return interval(period, period, unit, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Flowable<Long> intervalRange(final long start, final long count, final long initialDelay, final long period, @NonNull final TimeUnit unit) {
        return intervalRange(start, count, initialDelay, period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public static Flowable<Long> intervalRange(final long start, final long count, final long initialDelay, final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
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
        return RxJavaPlugins.onAssembly((Flowable<Long>)new FlowableIntervalRange(start, end, Math.max(0L, initialDelay), Math.max(0L, period), unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item) {
        Objects.requireNonNull(item, "item is null");
        return RxJavaPlugins.onAssembly(new FlowableJust<T>(item));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        return fromArray(item1, item2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        return fromArray(item1, item2, item3);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        return fromArray(item1, item2, item3, item4);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        return fromArray(item1, item2, item3, item4, item5);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5, final T item6) {
        Objects.requireNonNull(item1, "item1 is null");
        Objects.requireNonNull(item2, "item2 is null");
        Objects.requireNonNull(item3, "item3 is null");
        Objects.requireNonNull(item4, "item4 is null");
        Objects.requireNonNull(item5, "item5 is null");
        Objects.requireNonNull(item6, "item6 is null");
        return fromArray(item1, item2, item3, item4, item5, item6);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5, final T item6, final T item7) {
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
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5, final T item6, final T item7, final T item8) {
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
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5, final T item6, final T item7, final T item8, final T item9) {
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
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> just(final T item1, final T item2, final T item3, final T item4, final T item5, final T item6, final T item7, final T item8, final T item9, final T item10) {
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
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArray(final int maxConcurrency, final int bufferSize, @NonNull final Publisher<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super Publisher<? extends T>, ? extends Publisher<? extends T>>)Functions.identity(), false, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), maxConcurrency);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return merge(sources, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency) {
        return fromPublisher((Publisher<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), maxConcurrency);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArray(@NonNull final Publisher<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super Publisher<? extends T>, ? extends Publisher<? extends T>>)Functions.identity(), sources.length);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), false, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), false, 3);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> merge(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3, @NonNull final Publisher<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), false, 4);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), true);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency, final int bufferSize) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArrayDelayError(final int maxConcurrency, final int bufferSize, @NonNull final Publisher<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super Publisher<? extends T>, ? extends Publisher<? extends T>>)Functions.identity(), true, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Iterable<? extends Publisher<? extends T>> sources, final int maxConcurrency) {
        return fromIterable((Iterable<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), true, maxConcurrency);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return mergeDelayError(sources, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int maxConcurrency) {
        return fromPublisher((Publisher<?>)sources).flatMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), true, maxConcurrency);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T> Flowable<T> mergeArrayDelayError(@NonNull final Publisher<? extends T>... sources) {
        return fromArray(sources).flatMap((Function<? super Publisher<? extends T>, ? extends Publisher<? extends T>>)Functions.identity(), true, sources.length);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        return fromArray(source1, source2).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), true, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        return fromArray(source1, source2, source3).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), true, 3);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> mergeDelayError(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final Publisher<? extends T> source3, @NonNull final Publisher<? extends T> source4) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        return fromArray(source1, source2, source3, source4).flatMap((Function<? super Publisher, ? extends Publisher<? extends T>>)Functions.identity(), true, 4);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> never() {
        return RxJavaPlugins.onAssembly((Flowable<T>)FlowableNever.INSTANCE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static Flowable<Integer> range(final int start, final int count) {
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
        return RxJavaPlugins.onAssembly((Flowable<Integer>)new FlowableRange(start, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static Flowable<Long> rangeLong(final long start, final long count) {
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
        return RxJavaPlugins.onAssembly((Flowable<Long>)new FlowableRangeLong(start, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2) {
        return sequenceEqual((Publisher<?>)source1, (Publisher<?>)source2, (BiPredicate<? super Object, ? super Object>)ObjectHelper.equalsPredicate(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final BiPredicate<? super T, ? super T> isEqual) {
        return sequenceEqual((Publisher<?>)source1, (Publisher<?>)source2, (BiPredicate<? super Object, ? super Object>)isEqual, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, @NonNull final BiPredicate<? super T, ? super T> isEqual, final int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(isEqual, "isEqual is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new FlowableSequenceEqualSingle<Object>(source1, source2, isEqual, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Single<Boolean> sequenceEqual(@NonNull final Publisher<? extends T> source1, @NonNull final Publisher<? extends T> source2, final int bufferSize) {
        return sequenceEqual((Publisher<?>)source1, (Publisher<?>)source2, (BiPredicate<? super Object, ? super Object>)ObjectHelper.equalsPredicate(), bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNext(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int bufferSize) {
        return fromPublisher((Publisher<?>)sources).switchMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNext(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return fromPublisher((Publisher<?>)sources).switchMap((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNextDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources) {
        return switchOnNextDelayError(sources, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> switchOnNextDelayError(@NonNull final Publisher<? extends Publisher<? extends T>> sources, final int prefetch) {
        return fromPublisher((Publisher<?>)sources).switchMapDelayError((Function<? super Object, ? extends Publisher<? extends T>>)Functions.identity(), prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public static Flowable<Long> timer(final long delay, @NonNull final TimeUnit unit) {
        return timer(delay, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public static Flowable<Long> timer(final long delay, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Flowable<Long>)new FlowableTimer(Math.max(0L, delay), unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> unsafeCreate(@NonNull final Publisher<T> onSubscribe) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        if (onSubscribe instanceof Flowable) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return RxJavaPlugins.onAssembly(new FlowableFromPublisher<T>((Publisher<? extends T>)onSubscribe));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Flowable<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup) {
        return using((Supplier<?>)resourceSupplier, (Function<? super Object, ? extends Publisher<? extends T>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, true);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public static <T, D> Flowable<T> using(@NonNull final Supplier<? extends D> resourceSupplier, @NonNull final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier, @NonNull final Consumer<? super D> resourceCleanup, final boolean eager) {
        Objects.requireNonNull(resourceSupplier, "resourceSupplier is null");
        Objects.requireNonNull(sourceSupplier, "sourceSupplier is null");
        Objects.requireNonNull(resourceCleanup, "resourceCleanup is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableUsing(resourceSupplier, (Function<? super Object, ? extends Publisher<?>>)sourceSupplier, (Consumer<? super Object>)resourceCleanup, eager));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Flowable<R> zip(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableZip(null, sources, zipper, bufferSize(), false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T, R> Flowable<R> zip(@NonNull final Iterable<? extends Publisher<? extends T>> sources, @NonNull final Function<? super Object[], ? extends R> zipper, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(zipper, "zipper is null");
        Objects.requireNonNull(sources, "sources is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableZip(null, sources, zipper, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper, final boolean delayError) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), delayError, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final BiFunction<? super T1, ? super T2, ? extends R> zipper, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction((BiFunction<? super Object, ? super Object, ? extends R>)zipper), delayError, bufferSize, (Publisher<?>[])new Publisher[] { source1, source2 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Function3<? super T1, ? super T2, ? super T3, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Publisher<? extends T8> source8, @NonNull final Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> zipper) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(source5, "source5 is null");
        Objects.requireNonNull(source6, "source6 is null");
        Objects.requireNonNull(source7, "source7 is null");
        Objects.requireNonNull(source8, "source8 is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7, source8 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Flowable<R> zip(@NonNull final Publisher<? extends T1> source1, @NonNull final Publisher<? extends T2> source2, @NonNull final Publisher<? extends T3> source3, @NonNull final Publisher<? extends T4> source4, @NonNull final Publisher<? extends T5> source5, @NonNull final Publisher<? extends T6> source6, @NonNull final Publisher<? extends T7> source7, @NonNull final Publisher<? extends T8> source8, @NonNull final Publisher<? extends T9> source9, @NonNull final Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> zipper) {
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
        return zipArray((Function<? super Object[], ? extends R>)Functions.toFunction(zipper), false, bufferSize(), (Publisher<?>[])new Publisher[] { source1, source2, source3, source4, source5, source6, source7, source8, source9 });
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public static <T, R> Flowable<R> zipArray(@NonNull final Function<? super Object[], ? extends R> zipper, final boolean delayError, final int bufferSize, @NonNull final Publisher<? extends T>... sources) {
        Objects.requireNonNull(sources, "sources is null");
        if (sources.length == 0) {
            return empty();
        }
        Objects.requireNonNull(zipper, "zipper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableZip(sources, null, zipper, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> all(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new FlowableAllSingle<Object>(this, predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> ambWith(@NonNull final Publisher<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return ambArray(this, other);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> any(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly((Single<Boolean>)new FlowableAnySingle<Object>(this, predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingFirst() {
        final BlockingFirstSubscriber<T> s = new BlockingFirstSubscriber<T>();
        this.subscribe(s);
        final T v = s.blockingGet();
        if (v != null) {
            return v;
        }
        throw new NoSuchElementException();
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingFirst(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        final BlockingFirstSubscriber<T> s = new BlockingFirstSubscriber<T>();
        this.subscribe(s);
        final T v = s.blockingGet();
        return (v != null) ? v : defaultItem;
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void blockingForEach(@NonNull final Consumer<? super T> onNext) {
        this.blockingForEach(onNext, bufferSize());
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void blockingForEach(@NonNull final Consumer<? super T> onNext, final int bufferSize) {
        Objects.requireNonNull(onNext, "onNext is null");
        final Iterator<T> it = this.blockingIterable(bufferSize).iterator();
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
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingIterable() {
        return this.blockingIterable(bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingIterable(final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return new BlockingFlowableIterable<T>(this, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingLast() {
        final BlockingLastSubscriber<T> s = new BlockingLastSubscriber<T>();
        this.subscribe(s);
        final T v = s.blockingGet();
        if (v != null) {
            return v;
        }
        throw new NoSuchElementException();
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingLast(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        final BlockingLastSubscriber<T> s = new BlockingLastSubscriber<T>();
        this.subscribe(s);
        final T v = s.blockingGet();
        return (v != null) ? v : defaultItem;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingLatest() {
        return new BlockingFlowableLatest<T>((Publisher<? extends T>)this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingMostRecent(@NonNull final T initialItem) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return new BlockingFlowableMostRecent<T>(this, initialItem);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Iterable<T> blockingNext() {
        return new BlockingFlowableNext<T>((Publisher<? extends T>)this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingSingle() {
        return this.singleOrError().blockingGet();
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final T blockingSingle(@NonNull final T defaultItem) {
        return this.single(defaultItem).blockingGet();
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Future<T> toFuture() {
        return this.subscribeWith(new FutureSubscriber());
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingSubscribe() {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this);
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, (Consumer<? super Throwable>)Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, final int bufferSize) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, (Consumer<? super Throwable>)Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION, bufferSize);
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, final int bufferSize) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, onError, Functions.EMPTY_ACTION, bufferSize);
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, onError, onComplete);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete, final int bufferSize) {
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Consumer<? super Object>)onNext, onError, onComplete, bufferSize);
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final void blockingSubscribe(@NonNull final Subscriber<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        FlowableBlockingSubscribe.subscribe((Publisher<?>)this, (Subscriber<? super Object>)subscriber);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<List<T>> buffer(final int count) {
        return this.buffer(count, count);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<List<T>> buffer(final int count, final int skip) {
        return this.buffer(count, skip, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Flowable<U> buffer(final int count, final int skip, @NonNull final Supplier<U> bufferSupplier) {
        ObjectHelper.verifyPositive(count, "count");
        ObjectHelper.verifyPositive(skip, "skip");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableBuffer((Flowable<Object>)this, count, skip, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Flowable<U> buffer(final int count, @NonNull final Supplier<U> bufferSupplier) {
        return this.buffer(count, count, bufferSupplier);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit) {
        return this.buffer(timespan, timeskip, unit, Schedulers.computation(), ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.buffer(timespan, timeskip, unit, scheduler, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final <U extends Collection<? super T>> Flowable<U> buffer(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableBufferTimed((Flowable<Object>)this, timespan, timeskip, unit, scheduler, (Supplier<Collection>)bufferSupplier, Integer.MAX_VALUE, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit) {
        return this.buffer(timespan, unit, Schedulers.computation(), Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, final int count) {
        return this.buffer(timespan, unit, Schedulers.computation(), count);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int count) {
        return this.buffer(timespan, unit, scheduler, count, ArrayListSupplier.asSupplier(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final <U extends Collection<? super T>> Flowable<U> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int count, @NonNull final Supplier<U> bufferSupplier, final boolean restartTimerOnMaxSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        ObjectHelper.verifyPositive(count, "count");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableBufferTimed((Flowable<Object>)this, timespan, timespan, unit, scheduler, (Supplier<Collection>)bufferSupplier, count, restartTimerOnMaxSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<List<T>> buffer(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.buffer(timespan, unit, scheduler, Integer.MAX_VALUE, ArrayListSupplier.asSupplier(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <TOpening, TClosing> Flowable<List<T>> buffer(@NonNull final Publisher<? extends TOpening> openingIndicator, @NonNull final Function<? super TOpening, ? extends Publisher<? extends TClosing>> closingIndicator) {
        return this.buffer((Publisher<?>)openingIndicator, (Function<? super Object, ? extends Publisher<?>>)closingIndicator, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <TOpening, TClosing, U extends Collection<? super T>> Flowable<U> buffer(@NonNull final Publisher<? extends TOpening> openingIndicator, @NonNull final Function<? super TOpening, ? extends Publisher<? extends TClosing>> closingIndicator, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableBufferBoundary((Flowable<Object>)this, openingIndicator, (Function<? super Object, ? extends Publisher<?>>)closingIndicator, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <B> Flowable<List<T>> buffer(@NonNull final Publisher<B> boundaryIndicator) {
        return this.buffer(boundaryIndicator, ArrayListSupplier.asSupplier());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <B> Flowable<List<T>> buffer(@NonNull final Publisher<B> boundaryIndicator, final int initialCapacity) {
        ObjectHelper.verifyPositive(initialCapacity, "initialCapacity");
        return this.buffer(boundaryIndicator, Functions.createArrayList(initialCapacity));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <B, U extends Collection<? super T>> Flowable<U> buffer(@NonNull final Publisher<B> boundaryIndicator, @NonNull final Supplier<U> bufferSupplier) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        Objects.requireNonNull(bufferSupplier, "bufferSupplier is null");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableBufferExactBoundary((Flowable<Object>)this, (Publisher<Object>)boundaryIndicator, (Supplier<Collection>)bufferSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> cache() {
        return this.cacheWithInitialCapacity(16);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> cacheWithInitialCapacity(final int initialCapacity) {
        ObjectHelper.verifyPositive(initialCapacity, "initialCapacity");
        return RxJavaPlugins.onAssembly(new FlowableCache((Flowable<Object>)this, initialCapacity));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> cast(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return this.map((Function<? super T, ? extends U>)Functions.castFunction((Class<? extends R>)clazz));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<U> collect(@NonNull final Supplier<? extends U> initialItemSupplier, @NonNull final BiConsumer<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItemSupplier, "initialItemSupplier is null");
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((Single<U>)new FlowableCollectSingle((Flowable<Object>)this, initialItemSupplier, (BiConsumer<? super Object, ? super Object>)collector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Single<U> collectInto(final U initialItem, @NonNull final BiConsumer<? super U, ? super T> collector) {
        Objects.requireNonNull(initialItem, "initialItem is null");
        return this.collect((Supplier<? extends U>)Functions.justSupplier(initialItem), collector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> compose(@NonNull final FlowableTransformer<? super T, ? extends R> composer) {
        return fromPublisher(Objects.requireNonNull(composer, "composer is null").apply(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMap(mapper, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMap((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, ErrorMode.IMMEDIATE));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return FlowableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> concatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int prefetch, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapScheduler((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, ErrorMode.IMMEDIATE, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Completable concatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.concatMapCompletable(mapper, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Completable concatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new FlowableConcatMapCompletable<Object>(this, mapper, ErrorMode.IMMEDIATE, prefetch));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.concatMapCompletableDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean tillTheEnd) {
        return this.concatMapCompletableDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Completable concatMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean tillTheEnd, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly(new FlowableConcatMapCompletable<Object>(this, mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMapDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean tillTheEnd, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMap((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return FlowableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> concatMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean tillTheEnd, final int prefetch, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapScheduler((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, prefetch, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapEager(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.concatMapEager(mapper, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapEager(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapEager((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, maxConcurrency, prefetch, ErrorMode.IMMEDIATE));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapEagerDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapEagerDelayError(mapper, tillTheEnd, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapEagerDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean tillTheEnd, final int maxConcurrency, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapEager((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, maxConcurrency, prefetch, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> concatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        return this.concatMapIterable(mapper, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> concatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableFlattenIterable((Flowable<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.concatMapMaybe(mapper, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapMaybe((Flowable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, ErrorMode.IMMEDIATE, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.concatMapMaybeDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapMaybeDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean tillTheEnd, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapMaybe((Flowable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.concatMapSingle(mapper, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapSingle((Flowable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, ErrorMode.IMMEDIATE, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.concatMapSingleDelayError(mapper, true, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean tillTheEnd) {
        return this.concatMapSingleDelayError(mapper, tillTheEnd, 2);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean tillTheEnd, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableConcatMapSingle((Flowable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, tillTheEnd ? ErrorMode.END : ErrorMode.BOUNDARY, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final Publisher<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((Publisher<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableConcatWithSingle((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableConcatWithMaybe((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> concatWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableConcatWithCompletable((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> contains(@NonNull final Object item) {
        Objects.requireNonNull(item, "item is null");
        return this.any(Functions.equalsWith(item));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<Long> count() {
        return RxJavaPlugins.onAssembly((Single<Long>)new FlowableCountSingle<Object>(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> debounce(@NonNull final Function<? super T, ? extends Publisher<U>> debounceIndicator) {
        Objects.requireNonNull(debounceIndicator, "debounceIndicator is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableDebounce((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<Object>>)debounceIndicator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> debounce(final long timeout, @NonNull final TimeUnit unit) {
        return this.debounce(timeout, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> debounce(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableDebounceTimed((Flowable<Object>)this, timeout, unit, scheduler, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> debounce(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new FlowableDebounceTimed((Flowable<Object>)this, timeout, unit, scheduler, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> defaultIfEmpty(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return this.switchIfEmpty((Publisher<? extends T>)just(defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> delay(@NonNull final Function<? super T, ? extends Publisher<U>> itemDelayIndicator) {
        Objects.requireNonNull(itemDelayIndicator, "itemDelayIndicator is null");
        return this.flatMap((Function<? super T, ? extends Publisher<? extends T>>)FlowableInternalHelper.itemDelay((Function<? super T, ? extends Publisher<Object>>)itemDelayIndicator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> delay(final long time, @NonNull final TimeUnit unit) {
        return this.delay(time, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> delay(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.delay(time, unit, Schedulers.computation(), delayError);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delay(time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> delay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableDelay((Flowable<Object>)this, Math.max(0L, time), unit, scheduler, delayError));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<T> delay(@NonNull final Publisher<U> subscriptionIndicator, @NonNull final Function<? super T, ? extends Publisher<V>> itemDelayIndicator) {
        return this.delaySubscription(subscriptionIndicator).delay((Function<? super T, ? extends Publisher<Object>>)itemDelayIndicator);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> delaySubscription(@NonNull final Publisher<U> subscriptionIndicator) {
        Objects.requireNonNull(subscriptionIndicator, "subscriptionIndicator is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableDelaySubscriptionOther(this, (Publisher<Object>)subscriptionIndicator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> delaySubscription(final long time, @NonNull final TimeUnit unit) {
        return this.delaySubscription(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> delaySubscription(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.delaySubscription(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final <R> Flowable<R> dematerialize(@NonNull final Function<? super T, Notification<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableDematerialize((Flowable<Object>)this, (Function<? super Object, ? extends Notification<Object>>)selector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> distinct() {
        return this.distinct(Functions.identity(), Functions.createHashSet());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Flowable<T> distinct(@NonNull final Function<? super T, K> keySelector) {
        return this.distinct(keySelector, Functions.createHashSet());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Flowable<T> distinct(@NonNull final Function<? super T, K> keySelector, @NonNull final Supplier<? extends Collection<? super K>> collectionSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableDistinct((Flowable<Object>)this, (Function<? super Object, Object>)keySelector, (Supplier<? extends Collection<? super Object>>)collectionSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> distinctUntilChanged() {
        return this.distinctUntilChanged(Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Flowable<T> distinctUntilChanged(@NonNull final Function<? super T, K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableDistinctUntilChanged((Flowable<Object>)this, (Function<? super Object, Object>)keySelector, ObjectHelper.equalsPredicate()));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> distinctUntilChanged(@NonNull final BiPredicate<? super T, ? super T> comparer) {
        Objects.requireNonNull(comparer, "comparer is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableDistinctUntilChanged((Flowable<Object>)this, (Function<? super Object, Object>)Functions.identity(), (BiPredicate<? super Object, ? super Object>)comparer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doFinally(@NonNull final Action onFinally) {
        Objects.requireNonNull(onFinally, "onFinally is null");
        return RxJavaPlugins.onAssembly(new FlowableDoFinally((Flowable<Object>)this, onFinally));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doAfterNext(@NonNull final Consumer<? super T> onAfterNext) {
        Objects.requireNonNull(onAfterNext, "onAfterNext is null");
        return RxJavaPlugins.onAssembly(new FlowableDoAfterNext((Flowable<Object>)this, (Consumer<? super Object>)onAfterNext));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doAfterTerminate(@NonNull final Action onAfterTerminate) {
        return this.doOnEach(Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, onAfterTerminate);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnCancel(@NonNull final Action onCancel) {
        return this.doOnLifecycle(Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, onCancel);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnComplete(@NonNull final Action onComplete) {
        return this.doOnEach(Functions.emptyConsumer(), Functions.emptyConsumer(), onComplete, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    private Flowable<T> doOnEach(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, final Action onComplete, final Action onAfterTerminate) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(onAfterTerminate, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new FlowableDoOnEach((Flowable<Object>)this, (Consumer<? super Object>)onNext, onError, onComplete, onAfterTerminate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnEach(@NonNull final Consumer<? super Notification<T>> onNotification) {
        Objects.requireNonNull(onNotification, "onNotification is null");
        return this.doOnEach(Functions.notificationOnNext((Consumer<? super Notification<? super T>>)onNotification), Functions.notificationOnError((Consumer<? super Notification<Object>>)onNotification), Functions.notificationOnComplete((Consumer<? super Notification<Object>>)onNotification), Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnEach(@NonNull final Subscriber<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        return this.doOnEach(FlowableInternalHelper.subscriberOnNext(subscriber), FlowableInternalHelper.subscriberOnError(subscriber), FlowableInternalHelper.subscriberOnComplete(subscriber), Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnError(@NonNull final Consumer<? super Throwable> onError) {
        return this.doOnEach(Functions.emptyConsumer(), onError, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnLifecycle(@NonNull final Consumer<? super Subscription> onSubscribe, @NonNull final LongConsumer onRequest, @NonNull final Action onCancel) {
        Objects.requireNonNull(onSubscribe, "onSubscribe is null");
        Objects.requireNonNull(onRequest, "onRequest is null");
        Objects.requireNonNull(onCancel, "onCancel is null");
        return RxJavaPlugins.onAssembly(new FlowableDoOnLifecycle((Flowable<Object>)this, onSubscribe, onRequest, onCancel));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnNext(@NonNull final Consumer<? super T> onNext) {
        return this.doOnEach(onNext, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnRequest(@NonNull final LongConsumer onRequest) {
        return this.doOnLifecycle(Functions.emptyConsumer(), onRequest, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnSubscribe(@NonNull final Consumer<? super Subscription> onSubscribe) {
        return this.doOnLifecycle(onSubscribe, Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> doOnTerminate(@NonNull final Action onTerminate) {
        return this.doOnEach(Functions.emptyConsumer(), Functions.actionConsumer(onTerminate), onTerminate, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> elementAt(final long index) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        return RxJavaPlugins.onAssembly(new FlowableElementAtMaybe<T>(this, index));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> elementAt(final long index, @NonNull final T defaultItem) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new FlowableElementAtSingle<T>(this, index, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> elementAtOrError(final long index) {
        if (index < 0L) {
            throw new IndexOutOfBoundsException("index >= 0 required but it was " + index);
        }
        return RxJavaPlugins.onAssembly(new FlowableElementAtSingle<T>(this, index, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> filter(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableFilter((Flowable<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> firstElement() {
        return this.elementAt(0L);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> first(@NonNull final T defaultItem) {
        return this.elementAt(0L, defaultItem);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> firstOrError() {
        return this.elementAtOrError(0L);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.flatMap(mapper, false, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayErrors) {
        return this.flatMap(mapper, delayErrors, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int maxConcurrency) {
        return this.flatMap(mapper, false, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency) {
        return this.flatMap(mapper, delayErrors, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableFlatMap((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, delayErrors, maxConcurrency, bufferSize));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return FlowableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> onNextMapper, @NonNull final Function<? super Throwable, ? extends Publisher<? extends R>> onErrorMapper, @NonNull final Supplier<? extends Publisher<? extends R>> onCompleteSupplier) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge((Publisher<? extends Publisher<? extends R>>)new FlowableMapNotification((Flowable<Object>)this, (Function<? super Object, ?>)onNextMapper, onErrorMapper, onCompleteSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> onNextMapper, @NonNull final Function<Throwable, ? extends Publisher<? extends R>> onErrorMapper, @NonNull final Supplier<? extends Publisher<? extends R>> onCompleteSupplier, final int maxConcurrency) {
        Objects.requireNonNull(onNextMapper, "onNextMapper is null");
        Objects.requireNonNull(onErrorMapper, "onErrorMapper is null");
        Objects.requireNonNull(onCompleteSupplier, "onCompleteSupplier is null");
        return merge((Publisher<? extends Publisher<? extends R>>)new FlowableMapNotification((Flowable<Object>)this, (Function<? super Object, ?>)onNextMapper, onErrorMapper, onCompleteSupplier), maxConcurrency);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, false, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors) {
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, delayErrors, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors, final int maxConcurrency) {
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, delayErrors, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final boolean delayErrors, final int maxConcurrency, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return this.flatMap((Function<? super T, ? extends Publisher<? extends R>>)FlowableInternalHelper.flatMapWithCombiner((Function<? super T, ? extends Publisher<?>>)mapper, (BiFunction<? super T, ? super Object, ?>)combiner), delayErrors, maxConcurrency, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> flatMap(@NonNull final Function<? super T, ? extends Publisher<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner, final int maxConcurrency) {
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)mapper, (BiFunction<? super T, ? super Object, ? extends R>)combiner, false, maxConcurrency, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        return this.flatMapCompletable(mapper, false, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Completable flatMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors, final int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly(new FlowableFlatMapCompletableCompletable<Object>(this, mapper, delayErrors, maxConcurrency));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper) {
        return this.flatMapIterable(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, final int bufferSize) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<U>)new FlowableFlattenIterable((Flowable<Object>)this, (Function<? super Object, ? extends Iterable<?>>)mapper, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<V> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends V> combiner) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)FlowableInternalHelper.flatMapIntoIterable((Function<? super T, ? extends Iterable<?>>)mapper), (BiFunction<? super T, ? super Object, ? extends V>)combiner, false, bufferSize(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<V> flatMapIterable(@NonNull final Function<? super T, ? extends Iterable<? extends U>> mapper, @NonNull final BiFunction<? super T, ? super U, ? extends V> combiner, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return this.flatMap((Function<? super T, ? extends Publisher<?>>)FlowableInternalHelper.flatMapIntoIterable((Function<? super T, ? extends Iterable<?>>)mapper), (BiFunction<? super T, ? super Object, ? extends V>)combiner, false, bufferSize(), prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        return this.flatMapMaybe(mapper, false, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableFlatMapMaybe((Flowable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, delayErrors, maxConcurrency));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        return this.flatMapSingle(mapper, false, Integer.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper, final boolean delayErrors, final int maxConcurrency) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(maxConcurrency, "maxConcurrency");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableFlatMapSingle((Flowable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, delayErrors, maxConcurrency));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEach(@NonNull final Consumer<? super T> onNext) {
        return this.subscribe(onNext);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext) {
        return this.forEachWhile(onNext, Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        return this.forEachWhile(onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.NONE)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable forEachWhile(@NonNull final Predicate<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final ForEachWhileSubscriber<T> s = new ForEachWhileSubscriber<T>(onNext, onError, onComplete);
        this.subscribe(s);
        return s;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Flowable<GroupedFlowable<K, T>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector) {
        return this.groupBy(keySelector, (Function<? super T, ? extends T>)Functions.identity(), false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Flowable<GroupedFlowable<K, T>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, final boolean delayError) {
        return this.groupBy(keySelector, (Function<? super T, ? extends T>)Functions.identity(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector) {
        return this.groupBy(keySelector, valueSelector, false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, final boolean delayError) {
        return this.groupBy(keySelector, valueSelector, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<GroupedFlowable<K, V>>)new FlowableGroupBy((Flowable<Object>)this, (Function<? super Object, ?>)keySelector, (Function<? super Object, ?>)valueSelector, bufferSize, delayError, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Flowable<GroupedFlowable<K, V>> groupBy(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, final boolean delayError, final int bufferSize, @NonNull final Function<? super Consumer<Object>, ? extends Map<K, Object>> evictingMapFactory) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(evictingMapFactory, "evictingMapFactory is null");
        return RxJavaPlugins.onAssembly((Flowable<GroupedFlowable<K, V>>)new FlowableGroupBy((Flowable<Object>)this, (Function<? super Object, ?>)keySelector, (Function<? super Object, ?>)valueSelector, bufferSize, delayError, (Function<? super Consumer<Object>, ? extends Map<Object, Object>>)evictingMapFactory));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <TRight, TLeftEnd, TRightEnd, R> Flowable<R> groupJoin(@NonNull final Publisher<? extends TRight> other, @NonNull final Function<? super T, ? extends Publisher<TLeftEnd>> leftEnd, @NonNull final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, @NonNull final BiFunction<? super T, ? super Flowable<TRight>, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableGroupJoin((Flowable<Object>)this, other, (Function<? super Object, ? extends Publisher<Object>>)leftEnd, (Function<? super Object, ? extends Publisher<Object>>)rightEnd, (BiFunction<? super Object, ? super Flowable<Object>, ?>)resultSelector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> hide() {
        return RxJavaPlugins.onAssembly(new FlowableHide((Flowable<Object>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Completable ignoreElements() {
        return RxJavaPlugins.onAssembly(new FlowableIgnoreElementsCompletable<Object>(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<Boolean> isEmpty() {
        return this.all(Functions.alwaysFalse());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <TRight, TLeftEnd, TRightEnd, R> Flowable<R> join(@NonNull final Publisher<? extends TRight> other, @NonNull final Function<? super T, ? extends Publisher<TLeftEnd>> leftEnd, @NonNull final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd, @NonNull final BiFunction<? super T, ? super TRight, ? extends R> resultSelector) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(leftEnd, "leftEnd is null");
        Objects.requireNonNull(rightEnd, "rightEnd is null");
        Objects.requireNonNull(resultSelector, "resultSelector is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableJoin((Flowable<Object>)this, other, (Function<? super Object, ? extends Publisher<Object>>)leftEnd, (Function<? super Object, ? extends Publisher<Object>>)rightEnd, (BiFunction<? super Object, ? super Object, ?>)resultSelector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> lastElement() {
        return RxJavaPlugins.onAssembly(new FlowableLastMaybe<T>(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> last(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new FlowableLastSingle<T>(this, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> lastOrError() {
        return RxJavaPlugins.onAssembly(new FlowableLastSingle<T>(this, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> lift(@NonNull final FlowableOperator<? extends R, ? super T> lifter) {
        Objects.requireNonNull(lifter, "lifter is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableLift((Flowable<Object>)this, (FlowableOperator<?, ? super Object>)lifter));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> map(@NonNull final Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableMap((Flowable<Object>)this, (Function<? super Object, ?>)mapper));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new FlowableMaterialize((Flowable<Object>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final Publisher<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return merge((Publisher<? extends T>)this, other);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final SingleSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableMergeWithSingle((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final MaybeSource<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableMergeWithMaybe((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> mergeWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableMergeWithCompletable((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> observeOn(@NonNull final Scheduler scheduler) {
        return this.observeOn(scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> observeOn(@NonNull final Scheduler scheduler, final boolean delayError) {
        return this.observeOn(scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> observeOn(@NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new FlowableObserveOn((Flowable<Object>)this, scheduler, delayError, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<U> ofType(@NonNull final Class<U> clazz) {
        Objects.requireNonNull(clazz, "clazz is null");
        return (Flowable<U>)this.filter(Functions.isInstanceOf(clazz)).cast((Class<Object>)clazz);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer() {
        return this.onBackpressureBuffer(bufferSize(), false, true);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final boolean delayError) {
        return this.onBackpressureBuffer(bufferSize(), delayError, true);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final int capacity) {
        return this.onBackpressureBuffer(capacity, false, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final int capacity, final boolean delayError) {
        return this.onBackpressureBuffer(capacity, delayError, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final int capacity, final boolean delayError, final boolean unbounded) {
        ObjectHelper.verifyPositive(capacity, "capacity");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureBuffer((Flowable<Object>)this, capacity, unbounded, delayError, Functions.EMPTY_ACTION, Functions.emptyConsumer()));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final int capacity, final boolean delayError, final boolean unbounded, @NonNull final Action onOverflow) {
        Objects.requireNonNull(onOverflow, "onOverflow is null");
        ObjectHelper.verifyPositive(capacity, "capacity");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureBuffer((Flowable<Object>)this, capacity, unbounded, delayError, onOverflow, Functions.emptyConsumer()));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    @Experimental
    public final Flowable<T> onBackpressureBuffer(final int capacity, final boolean delayError, final boolean unbounded, @NonNull final Action onOverflow, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(onOverflow, "onOverflow is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        ObjectHelper.verifyPositive(capacity, "capacity");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureBuffer((Flowable<Object>)this, capacity, unbounded, delayError, onOverflow, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final int capacity, @NonNull final Action onOverflow) {
        return this.onBackpressureBuffer(capacity, false, false, onOverflow);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureBuffer(final long capacity, @Nullable final Action onOverflow, @NonNull final BackpressureOverflowStrategy overflowStrategy) {
        Objects.requireNonNull(overflowStrategy, "overflowStrategy is null");
        ObjectHelper.verifyPositive(capacity, "capacity");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureBufferStrategy((Flowable<Object>)this, capacity, onOverflow, overflowStrategy, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    @Experimental
    public final Flowable<T> onBackpressureBuffer(final long capacity, @Nullable final Action onOverflow, @NonNull final BackpressureOverflowStrategy overflowStrategy, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(overflowStrategy, "overflowStrategy is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        ObjectHelper.verifyPositive(capacity, "capacity");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureBufferStrategy((Flowable<Object>)this, capacity, onOverflow, overflowStrategy, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureDrop() {
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureDrop((Flowable<Object>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureDrop(@NonNull final Consumer<? super T> onDrop) {
        Objects.requireNonNull(onDrop, "onDrop is null");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureDrop((Flowable<Object>)this, (Consumer<? super Object>)onDrop));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureLatest() {
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureLatest((Flowable<Object>)this, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    @Experimental
    public final Flowable<T> onBackpressureLatest(@NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureLatest((Flowable<Object>)this, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onBackpressureReduce(@NonNull final BiFunction<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly(new FlowableOnBackpressureReduce((Flowable<Object>)this, (BiFunction<Object, Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> onBackpressureReduce(@NonNull final Supplier<R> supplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(supplier, "supplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableOnBackpressureReduceWith((Flowable<Object>)this, (Supplier<Object>)supplier, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @NonNull
    public final Flowable<T> onErrorComplete() {
        return this.onErrorComplete(Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onErrorComplete(@NonNull final Predicate<? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableOnErrorComplete((Flowable<Object>)this, predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onErrorResumeNext(@NonNull final Function<? super Throwable, ? extends Publisher<? extends T>> fallbackSupplier) {
        Objects.requireNonNull(fallbackSupplier, "fallbackSupplier is null");
        return RxJavaPlugins.onAssembly(new FlowableOnErrorNext((Flowable<Object>)this, fallbackSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onErrorResumeWith(@NonNull final Publisher<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.onErrorResumeNext(Functions.justFunction(fallback));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onErrorReturn(@NonNull final Function<? super Throwable, ? extends T> itemSupplier) {
        Objects.requireNonNull(itemSupplier, "itemSupplier is null");
        return RxJavaPlugins.onAssembly(new FlowableOnErrorReturn((Flowable<Object>)this, itemSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onErrorReturnItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return this.onErrorReturn(Functions.justFunction(item));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new FlowableDetach((Flowable<Object>)this));
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final ParallelFlowable<T> parallel() {
        return ParallelFlowable.from((Publisher<? extends T>)this);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final ParallelFlowable<T> parallel(final int parallelism) {
        return ParallelFlowable.from((Publisher<? extends T>)this, parallelism);
    }
    
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @CheckReturnValue
    @NonNull
    public final ParallelFlowable<T> parallel(final int parallelism, final int prefetch) {
        return ParallelFlowable.from((Publisher<? extends T>)this, parallelism, prefetch);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableFlowable<T> publish() {
        return this.publish(bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> publish(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector) {
        return this.publish((Function<? super Flowable<T>, ? extends Publisher<? extends R>>)selector, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> publish(@NonNull final Function<? super Flowable<T>, ? extends Publisher<? extends R>> selector, final int prefetch) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowablePublishMulticast((Flowable<Object>)this, (Function<? super Flowable<Object>, ? extends Publisher<?>>)selector, prefetch, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableFlowable<T> publish(final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new FlowablePublish<T>(this, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> rebatchRequests(final int n) {
        return this.observeOn(ImmediateThinScheduler.INSTANCE, true, n);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> reduce(@NonNull final BiFunction<T, T, T> reducer) {
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly(new FlowableReduceMaybe<T>(this, reducer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> reduce(final R seed, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(seed, "seed is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((Single<R>)new FlowableReduceSeedSingle((Publisher<Object>)this, seed, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Single<R> reduceWith(@NonNull final Supplier<R> seedSupplier, @NonNull final BiFunction<R, ? super T, R> reducer) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(reducer, "reducer is null");
        return RxJavaPlugins.onAssembly((Single<R>)new FlowableReduceWithSingle((Publisher<Object>)this, (Supplier<Object>)seedSupplier, (BiFunction<Object, ? super Object, Object>)reducer));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeat() {
        return this.repeat(Long.MAX_VALUE);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeat(final long times) {
        if (times < 0L) {
            throw new IllegalArgumentException("times >= 0 required but it was " + times);
        }
        if (times == 0L) {
            return empty();
        }
        return RxJavaPlugins.onAssembly(new FlowableRepeat((Flowable<Object>)this, times));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeatUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return RxJavaPlugins.onAssembly(new FlowableRepeatUntil((Flowable<Object>)this, stop));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> repeatWhen(@NonNull final Function<? super Flowable<Object>, ? extends Publisher<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return RxJavaPlugins.onAssembly(new FlowableRepeatWhen((Flowable<Object>)this, handler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableFlowable<T> replay() {
        return FlowableReplay.createFrom((Flowable<? extends T>)this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector) {
        Objects.requireNonNull(selector, "selector is null");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final int bufferSize) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, bufferSize, false), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final int bufferSize, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, bufferSize, eagerTruncate), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit) {
        return this.replay(selector, bufferSize, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, bufferSize, time, unit, scheduler, false), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, bufferSize, time, unit, scheduler, eagerTruncate), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final long time, @NonNull final TimeUnit unit) {
        return this.replay(selector, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, time, unit, scheduler, false), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final <R> Flowable<R> replay(@NonNull final Function<? super Flowable<T>, ? extends Publisher<R>> selector, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(selector, "selector is null");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.multicastSelector((Supplier<? extends ConnectableFlowable<Object>>)FlowableInternalHelper.replaySupplier((Flowable<Object>)this, time, unit, scheduler, eagerTruncate), (Function<? super Flowable<Object>, ? extends Publisher<R>>)selector);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableFlowable<T> replay(final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.create(this, bufferSize, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final ConnectableFlowable<T> replay(final int bufferSize, final boolean eagerTruncate) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.create(this, bufferSize, eagerTruncate);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final ConnectableFlowable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit) {
        return this.replay(bufferSize, time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableFlowable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.create(this, time, unit, scheduler, bufferSize, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableFlowable<T> replay(final int bufferSize, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return FlowableReplay.create(this, time, unit, scheduler, bufferSize, eagerTruncate);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final ConnectableFlowable<T> replay(final long time, @NonNull final TimeUnit unit) {
        return this.replay(time, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableFlowable<T> replay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.create(this, time, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final ConnectableFlowable<T> replay(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean eagerTruncate) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return FlowableReplay.create(this, time, unit, scheduler, eagerTruncate);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retry() {
        return this.retry(Long.MAX_VALUE, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retry(@NonNull final BiPredicate<? super Integer, ? super Throwable> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableRetryBiPredicate((Flowable<Object>)this, predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retry(final long times) {
        return this.retry(times, Functions.alwaysTrue());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retry(final long times, @NonNull final Predicate<? super Throwable> predicate) {
        if (times < 0L) {
            throw new IllegalArgumentException("times >= 0 required but it was " + times);
        }
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableRetryPredicate((Flowable<Object>)this, times, predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retry(@NonNull final Predicate<? super Throwable> predicate) {
        return this.retry(Long.MAX_VALUE, predicate);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retryUntil(@NonNull final BooleanSupplier stop) {
        Objects.requireNonNull(stop, "stop is null");
        return this.retry(Long.MAX_VALUE, Functions.predicateReverseFor(stop));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> retryWhen(@NonNull final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler) {
        Objects.requireNonNull(handler, "handler is null");
        return RxJavaPlugins.onAssembly(new FlowableRetryWhen((Flowable<Object>)this, handler));
    }
    
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    public final void safeSubscribe(@NonNull final Subscriber<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        if (subscriber instanceof SafeSubscriber) {
            this.subscribe((SafeSubscriber)subscriber);
        }
        else {
            this.subscribe(new SafeSubscriber<Object>(subscriber));
        }
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> sample(final long period, @NonNull final TimeUnit unit) {
        return this.sample(period, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> sample(final long period, @NonNull final TimeUnit unit, final boolean emitLast) {
        return this.sample(period, unit, Schedulers.computation(), emitLast);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableSampleTimed((Flowable<Object>)this, period, unit, scheduler, false, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableSampleTimed((Flowable<Object>)this, period, unit, scheduler, emitLast, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> sample(final long period, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new FlowableSampleTimed((Flowable<Object>)this, period, unit, scheduler, emitLast, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> sample(@NonNull final Publisher<U> sampler) {
        Objects.requireNonNull(sampler, "sampler is null");
        return RxJavaPlugins.onAssembly(new FlowableSamplePublisher<T>(this, sampler, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> sample(@NonNull final Publisher<U> sampler, final boolean emitLast) {
        Objects.requireNonNull(sampler, "sampler is null");
        return RxJavaPlugins.onAssembly(new FlowableSamplePublisher<T>(this, sampler, emitLast));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> scan(@NonNull final BiFunction<T, T, T> accumulator) {
        Objects.requireNonNull(accumulator, "accumulator is null");
        return RxJavaPlugins.onAssembly(new FlowableScan((Flowable<Object>)this, (BiFunction<Object, Object, Object>)accumulator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> scan(final R initialValue, @NonNull final BiFunction<R, ? super T, R> accumulator) {
        Objects.requireNonNull(initialValue, "initialValue is null");
        return this.scanWith((Supplier<R>)Functions.justSupplier((R)initialValue), accumulator);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> scanWith(@NonNull final Supplier<R> seedSupplier, @NonNull final BiFunction<R, ? super T, R> accumulator) {
        Objects.requireNonNull(seedSupplier, "seedSupplier is null");
        Objects.requireNonNull(accumulator, "accumulator is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableScanSeed((Flowable<Object>)this, (Supplier<Object>)seedSupplier, (BiFunction<Object, ? super Object, Object>)accumulator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> serialize() {
        return RxJavaPlugins.onAssembly(new FlowableSerialized((Flowable<Object>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> share() {
        return this.publish().refCount();
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Maybe<T> singleElement() {
        return RxJavaPlugins.onAssembly(new FlowableSingleMaybe<T>(this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> single(@NonNull final T defaultItem) {
        Objects.requireNonNull(defaultItem, "defaultItem is null");
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle<T>(this, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<T> singleOrError() {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle<T>(this, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skip(final long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 expected but it was " + count);
        }
        if (count == 0L) {
            return RxJavaPlugins.onAssembly(this);
        }
        return RxJavaPlugins.onAssembly(new FlowableSkip((Flowable<Object>)this, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skip(final long time, @NonNull final TimeUnit unit) {
        return this.skipUntil(timer(time, unit));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> skip(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.skipUntil(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skipLast(final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return RxJavaPlugins.onAssembly(this);
        }
        return RxJavaPlugins.onAssembly(new FlowableSkipLast((Flowable<Object>)this, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skipLast(final long time, @NonNull final TimeUnit unit) {
        return this.skipLast(time, unit, Schedulers.computation(), false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skipLast(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.skipLast(time, unit, Schedulers.computation(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.skipLast(time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        return this.skipLast(time, unit, scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> skipLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        final int s = bufferSize << 1;
        return RxJavaPlugins.onAssembly(new FlowableSkipLastTimed((Flowable<Object>)this, time, unit, scheduler, s, delayError));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> skipUntil(@NonNull final Publisher<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableSkipUntil((Flowable<Object>)this, (Publisher<Object>)other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> skipWhile(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableSkipWhile((Flowable<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> sorted() {
        return (Flowable<T>)this.toList().toFlowable().map((Function<? super List<List<T>>, ?>)Functions.listSorter(Functions.naturalComparator())).flatMapIterable((Function<? super Object, ? extends Iterable<?>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> sorted(@NonNull final Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (Flowable<T>)this.toList().toFlowable().map((Function<? super List<List<T>>, ?>)Functions.listSorter((Comparator<? super Object>)comparator)).flatMapIterable((Function<? super Object, ? extends Iterable<?>>)Functions.identity());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> startWithIterable(@NonNull final Iterable<? extends T> items) {
        return concatArray(fromIterable((Iterable<?>)items), this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final CompletableSource other) {
        Objects.requireNonNull(other, "other is null");
        return concat((Publisher<? extends T>)Completable.wrap(other).toFlowable(), (Publisher<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final SingleSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((Publisher<? extends T>)Single.wrap(other).toFlowable(), (Publisher<? extends T>)this);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @NonNull
    public final Flowable<T> startWith(@NonNull final MaybeSource<T> other) {
        Objects.requireNonNull(other, "other is null");
        return concat((Publisher<? extends T>)Maybe.wrap(other).toFlowable(), (Publisher<? extends T>)this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> startWith(@NonNull final Publisher<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return concatArray(other, this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> startWithItem(@NonNull final T item) {
        Objects.requireNonNull(item, "item is null");
        return concatArray(just(item), this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @SafeVarargs
    @NonNull
    public final Flowable<T> startWithArray(@NonNull final T... items) {
        final Flowable<T> fromArray = fromArray(items);
        if (fromArray == empty()) {
            return RxJavaPlugins.onAssembly(this);
        }
        return concatArray(fromArray, this);
    }
    
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe() {
        return this.subscribe(Functions.emptyConsumer(), Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext) {
        return this.subscribe(onNext, Functions.ON_ERROR_MISSING, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError) {
        return this.subscribe(onNext, onError, Functions.EMPTY_ACTION);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        final LambdaSubscriber<T> ls = new LambdaSubscriber<T>(onNext, onError, onComplete, FlowableInternalHelper.RequestMax.INSTANCE);
        this.subscribe(ls);
        return ls;
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final Disposable subscribe(@NonNull final Consumer<? super T> onNext, @NonNull final Consumer<? super Throwable> onError, @NonNull final Action onComplete, @NonNull final DisposableContainer container) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        Objects.requireNonNull(container, "container is null");
        final DisposableAutoReleaseSubscriber<T> subscriber = new DisposableAutoReleaseSubscriber<T>(container, onNext, onError, onComplete);
        container.add(subscriber);
        this.subscribe(subscriber);
        return subscriber;
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @Override
    public final void subscribe(@NonNull final Subscriber<? super T> subscriber) {
        if (subscriber instanceof FlowableSubscriber) {
            this.subscribe((FlowableSubscriber)subscriber);
        }
        else {
            Objects.requireNonNull(subscriber, "subscriber is null");
            this.subscribe(new StrictSubscriber<Object>(subscriber));
        }
    }
    
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final void subscribe(@NonNull final FlowableSubscriber<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "subscriber is null");
        try {
            final Subscriber<? super T> flowableSubscriber = RxJavaPlugins.onSubscribe((Flowable<Object>)this, (Subscriber<? super Object>)subscriber);
            Objects.requireNonNull(flowableSubscriber, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            this.subscribeActual(flowableSubscriber);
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
    
    protected abstract void subscribeActual(@NonNull final Subscriber<? super T> subscriber);
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <E extends Subscriber<? super T>> E subscribeWith(final E subscriber) {
        this.subscribe(subscriber);
        return subscriber;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> subscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return this.subscribeOn(scheduler, !(this instanceof FlowableCreate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> subscribeOn(@NonNull final Scheduler scheduler, final boolean requestOn) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableSubscribeOn((Flowable<Object>)this, scheduler, requestOn));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> switchIfEmpty(@NonNull final Publisher<? extends T> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly(new FlowableSwitchIfEmpty((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.switchMap(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMap(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int bufferSize) {
        return this.switchMap0(mapper, bufferSize, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Completable switchMapCompletable(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new FlowableSwitchMapCompletable<Object>(this, mapper, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Completable switchMapCompletableDelayError(@NonNull final Function<? super T, ? extends CompletableSource> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly(new FlowableSwitchMapCompletable<Object>(this, mapper, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        return this.switchMapDelayError(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapDelayError(@NonNull final Function<? super T, ? extends Publisher<? extends R>> mapper, final int bufferSize) {
        return this.switchMap0(mapper, bufferSize, true);
    }
    
     <R> Flowable<R> switchMap0(final Function<? super T, ? extends Publisher<? extends R>> mapper, final int bufferSize, final boolean delayError) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (!(this instanceof ScalarSupplier)) {
            return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableSwitchMap((Flowable<Object>)this, (Function<? super Object, ? extends Publisher<?>>)mapper, bufferSize, delayError));
        }
        final T v = ((ScalarSupplier)this).get();
        if (v == null) {
            return empty();
        }
        return FlowableScalarXMap.scalarXMap(v, mapper);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapMaybe(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableSwitchMapMaybe((Flowable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapMaybeDelayError(@NonNull final Function<? super T, ? extends MaybeSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableSwitchMapMaybe((Flowable<Object>)this, (Function<? super Object, ? extends MaybeSource<?>>)mapper, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapSingle(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableSwitchMapSingle((Flowable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> switchMapSingleDelayError(@NonNull final Function<? super T, ? extends SingleSource<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableSwitchMapSingle((Flowable<Object>)this, (Function<? super Object, ? extends SingleSource<?>>)mapper, true));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> take(final long count) {
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        return RxJavaPlugins.onAssembly(new FlowableTake((Flowable<Object>)this, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> take(final long time, @NonNull final TimeUnit unit) {
        return this.takeUntil(timer(time, unit));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> take(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeUntil(timer(time, unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> takeLast(final int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        if (count == 0) {
            return RxJavaPlugins.onAssembly(new FlowableIgnoreElements((Flowable<Object>)this));
        }
        if (count == 1) {
            return RxJavaPlugins.onAssembly(new FlowableTakeLastOne((Flowable<Object>)this));
        }
        return RxJavaPlugins.onAssembly(new FlowableTakeLast((Flowable<Object>)this, count));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit) {
        return this.takeLast(count, time, unit, Schedulers.computation(), false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeLast(count, time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> takeLast(final long count, final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        if (count < 0L) {
            throw new IllegalArgumentException("count >= 0 required but it was " + count);
        }
        return RxJavaPlugins.onAssembly(new FlowableTakeLastTimed((Flowable<Object>)this, count, time, unit, scheduler, bufferSize, delayError));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> takeLast(final long time, @NonNull final TimeUnit unit) {
        return this.takeLast(time, unit, Schedulers.computation(), false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> takeLast(final long time, @NonNull final TimeUnit unit, final boolean delayError) {
        return this.takeLast(time, unit, Schedulers.computation(), delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.takeLast(time, unit, scheduler, false, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError) {
        return this.takeLast(time, unit, scheduler, delayError, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> takeLast(final long time, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean delayError, final int bufferSize) {
        return this.takeLast(Long.MAX_VALUE, time, unit, scheduler, delayError, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> takeUntil(@NonNull final Predicate<? super T> stopPredicate) {
        Objects.requireNonNull(stopPredicate, "stopPredicate is null");
        return RxJavaPlugins.onAssembly(new FlowableTakeUntilPredicate((Flowable<Object>)this, (Predicate<? super Object>)stopPredicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U> Flowable<T> takeUntil(@NonNull final Publisher<U> other) {
        Objects.requireNonNull(other, "other is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableTakeUntil((Flowable<Object>)this, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<T> takeWhile(@NonNull final Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate, "predicate is null");
        return RxJavaPlugins.onAssembly(new FlowableTakeWhile((Flowable<Object>)this, (Predicate<? super Object>)predicate));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> throttleFirst(final long windowDuration, @NonNull final TimeUnit unit) {
        return this.throttleFirst(windowDuration, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> throttleFirst(final long skipDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableThrottleFirstTimed((Flowable<Object>)this, skipDuration, unit, scheduler, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> throttleFirst(final long skipDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new FlowableThrottleFirstTimed((Flowable<Object>)this, skipDuration, unit, scheduler, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit) {
        return this.sample(intervalDuration, unit);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.sample(intervalDuration, unit, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> throttleLast(final long intervalDuration, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        return this.sample(intervalDuration, unit, scheduler, false, onDropped);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit) {
        return this.throttleLatest(timeout, unit, Schedulers.computation(), false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, final boolean emitLast) {
        return this.throttleLatest(timeout, unit, Schedulers.computation(), emitLast);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.throttleLatest(timeout, unit, scheduler, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableThrottleLatest((Flowable<Object>)this, timeout, unit, scheduler, emitLast, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> throttleLatest(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final boolean emitLast, @NonNull final Consumer<? super T> onDropped) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(onDropped, "onDropped is null");
        return RxJavaPlugins.onAssembly(new FlowableThrottleLatest((Flowable<Object>)this, timeout, unit, scheduler, emitLast, (Consumer<? super Object>)onDropped));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.debounce(timeout, unit);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.debounce(timeout, unit, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    @Experimental
    public final Flowable<T> throttleWithTimeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Consumer<? super T> onDropped) {
        return this.debounce(timeout, unit, scheduler, onDropped);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timeInterval() {
        return this.timeInterval(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timeInterval(@NonNull final Scheduler scheduler) {
        return this.timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timeInterval(@NonNull final TimeUnit unit) {
        return this.timeInterval(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timeInterval(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableTimeInterval((Flowable<Object>)this, unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <V> Flowable<T> timeout(@NonNull final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator) {
        return this.timeout0((Publisher<Object>)null, (Function<? super T, ? extends Publisher<Object>>)itemTimeoutIndicator, (Publisher<? extends T>)null);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <V> Flowable<T> timeout(@NonNull final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator, @NonNull final Publisher<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0((Publisher<Object>)null, (Function<? super T, ? extends Publisher<Object>>)itemTimeoutIndicator, fallback);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> timeout(final long timeout, @NonNull final TimeUnit unit) {
        return this.timeout0(timeout, unit, null, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Publisher<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, fallback, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, @NonNull final Publisher<? extends T> fallback) {
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0(timeout, unit, fallback, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> timeout(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.timeout0(timeout, unit, null, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<T> timeout(@NonNull final Publisher<U> firstTimeoutIndicator, @NonNull final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        return this.timeout0(firstTimeoutIndicator, (Function<? super T, ? extends Publisher<Object>>)itemTimeoutIndicator, (Publisher<? extends T>)null);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<T> timeout(@NonNull final Publisher<U> firstTimeoutIndicator, @NonNull final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator, @NonNull final Publisher<? extends T> fallback) {
        Objects.requireNonNull(firstTimeoutIndicator, "firstTimeoutIndicator is null");
        Objects.requireNonNull(fallback, "fallback is null");
        return this.timeout0((Publisher<Object>)firstTimeoutIndicator, (Function<? super T, ? extends Publisher<Object>>)itemTimeoutIndicator, fallback);
    }
    
    private Flowable<T> timeout0(final long timeout, final TimeUnit unit, final Publisher<? extends T> fallback, final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableTimeoutTimed((Flowable<Object>)this, timeout, unit, scheduler, fallback));
    }
    
    private <U, V> Flowable<T> timeout0(final Publisher<U> firstTimeoutIndicator, final Function<? super T, ? extends Publisher<V>> itemTimeoutIndicator, final Publisher<? extends T> fallback) {
        Objects.requireNonNull(itemTimeoutIndicator, "itemTimeoutIndicator is null");
        return RxJavaPlugins.onAssembly((Flowable<T>)new FlowableTimeout((Flowable<Object>)this, (Publisher<Object>)firstTimeoutIndicator, (Function<? super Object, ? extends Publisher<Object>>)itemTimeoutIndicator, fallback));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timestamp() {
        return this.timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timestamp(@NonNull final Scheduler scheduler) {
        return this.timestamp(TimeUnit.MILLISECONDS, scheduler);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timestamp(@NonNull final TimeUnit unit) {
        return this.timestamp(unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Timed<T>> timestamp(@NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return this.map((Function<? super T, ? extends Timed<T>>)Functions.timestampWith(unit, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @SchedulerSupport("none")
    public final <R> R to(@NonNull final FlowableConverter<T, ? extends R> converter) {
        return (R)Objects.requireNonNull(converter, "converter is null").apply(this);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toList() {
        return RxJavaPlugins.onAssembly((Single<List<T>>)new FlowableToListSingle((Flowable<Object>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toList(final int capacityHint) {
        ObjectHelper.verifyPositive(capacityHint, "capacityHint");
        return RxJavaPlugins.onAssembly((Single<List<T>>)new FlowableToListSingle((Flowable<Object>)this, (Supplier<Collection>)Functions.createArrayList(capacityHint)));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <U extends Collection<? super T>> Single<U> toList(@NonNull final Supplier<U> collectionSupplier) {
        Objects.requireNonNull(collectionSupplier, "collectionSupplier is null");
        return RxJavaPlugins.onAssembly((Single<U>)new FlowableToListSingle((Flowable<Object>)this, (Supplier<Collection>)collectionSupplier));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Single<Map<K, T>> toMap(@NonNull final Function<? super T, ? extends K> keySelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        return this.collect((Supplier<? extends Map<K, T>>)HashMapSupplier.asSupplier(), (BiConsumer<? super Map<K, T>, ? super T>)Functions.toMapKeySelector((Function<? super T, ?>)keySelector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, V>> toMap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        return this.collect((Supplier<? extends Map<K, V>>)HashMapSupplier.asSupplier(), (BiConsumer<? super Map<K, V>, ? super T>)Functions.toMapKeyValueSelector((Function<? super T, ?>)keySelector, (Function<? super T, ?>)valueSelector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, V>> toMap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, @NonNull final Supplier<? extends Map<K, V>> mapSupplier) {
        Objects.requireNonNull(keySelector, "keySelector is null");
        Objects.requireNonNull(valueSelector, "valueSelector is null");
        return this.collect(mapSupplier, (BiConsumer<? super Map<K, V>, ? super T>)Functions.toMapKeyValueSelector((Function<? super T, ?>)keySelector, (Function<? super T, ?>)valueSelector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K> Single<Map<K, Collection<T>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector) {
        final Function<T, T> valueSelector = Functions.identity();
        final Supplier<Map<K, Collection<T>>> mapSupplier = HashMapSupplier.asSupplier();
        final Function<K, List<T>> collectionFactory = ArrayListSupplier.asFunction();
        return this.toMultimap(keySelector, (Function<? super T, ? extends T>)valueSelector, (Supplier<? extends Map<K, Collection<T>>>)mapSupplier, (Function<? super K, ? extends Collection<? super T>>)collectionFactory);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector) {
        final Supplier<Map<K, Collection<V>>> mapSupplier = HashMapSupplier.asSupplier();
        final Function<K, List<V>> collectionFactory = ArrayListSupplier.asFunction();
        return this.toMultimap(keySelector, valueSelector, (Supplier<? extends Map<K, Collection<V>>>)mapSupplier, (Function<? super K, ? extends Collection<? super V>>)collectionFactory);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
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
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(@NonNull final Function<? super T, ? extends K> keySelector, @NonNull final Function<? super T, ? extends V> valueSelector, @NonNull final Supplier<Map<K, Collection<V>>> mapSupplier) {
        return this.toMultimap(keySelector, valueSelector, (Supplier<? extends Map<K, Collection<V>>>)mapSupplier, (Function<? super K, ? extends Collection<? super V>>)ArrayListSupplier.asFunction());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> toObservable() {
        return RxJavaPlugins.onAssembly(new ObservableFromPublisher<T>((Publisher<? extends T>)this));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList() {
        return this.toSortedList(Functions.naturalComparator());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return this.toList().map((Function<? super List<T>, ? extends List<T>>)Functions.listSorter((Comparator<? super Object>)comparator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(@NonNull final Comparator<? super T> comparator, final int capacityHint) {
        Objects.requireNonNull(comparator, "comparator is null");
        return this.toList(capacityHint).map((Function<? super List<T>, ? extends List<T>>)Functions.listSorter((Comparator<? super Object>)comparator));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final Single<List<T>> toSortedList(final int capacityHint) {
        return this.toSortedList(Functions.naturalComparator(), capacityHint);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<T> unsubscribeOn(@NonNull final Scheduler scheduler) {
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new FlowableUnsubscribeOn((Flowable<Object>)this, scheduler));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Flowable<T>> window(final long count) {
        return this.window(count, count, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Flowable<T>> window(final long count, final long skip) {
        return this.window(count, skip, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Flowable<Flowable<T>> window(final long count, final long skip, final int bufferSize) {
        ObjectHelper.verifyPositive(skip, "skip");
        ObjectHelper.verifyPositive(count, "count");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly(new FlowableWindow((Flowable<Object>)this, count, skip, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit) {
        return this.window(timespan, timeskip, unit, Schedulers.computation(), bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.window(timespan, timeskip, unit, scheduler, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, final long timeskip, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        ObjectHelper.verifyPositive(timespan, "timespan");
        ObjectHelper.verifyPositive(timeskip, "timeskip");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        return RxJavaPlugins.onAssembly(new FlowableWindowTimed((Flowable<Object>)this, timespan, timeskip, unit, scheduler, Long.MAX_VALUE, bufferSize, false));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit) {
        return this.window(timespan, unit, Schedulers.computation(), Long.MAX_VALUE, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, final long count) {
        return this.window(timespan, unit, Schedulers.computation(), count, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, final long count, final boolean restart) {
        return this.window(timespan, unit, Schedulers.computation(), count, restart);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.window(timespan, unit, scheduler, Long.MAX_VALUE, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count) {
        return this.window(timespan, unit, scheduler, count, false);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count, final boolean restart) {
        return this.window(timespan, unit, scheduler, count, restart, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("custom")
    @NonNull
    public final Flowable<Flowable<T>> window(final long timespan, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler, final long count, final boolean restart, final int bufferSize) {
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        Objects.requireNonNull(scheduler, "scheduler is null");
        Objects.requireNonNull(unit, "unit is null");
        ObjectHelper.verifyPositive(count, "count");
        return RxJavaPlugins.onAssembly(new FlowableWindowTimed((Flowable<Object>)this, timespan, timespan, unit, scheduler, count, bufferSize, restart));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <B> Flowable<Flowable<T>> window(@NonNull final Publisher<B> boundaryIndicator) {
        return this.window(boundaryIndicator, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <B> Flowable<Flowable<T>> window(@NonNull final Publisher<B> boundaryIndicator, final int bufferSize) {
        Objects.requireNonNull(boundaryIndicator, "boundaryIndicator is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<Flowable<T>>)new FlowableWindowBoundary((Flowable<Object>)this, (Publisher<Object>)boundaryIndicator, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<Flowable<T>> window(@NonNull final Publisher<U> openingIndicator, @NonNull final Function<? super U, ? extends Publisher<V>> closingIndicator) {
        return this.window(openingIndicator, (Function<? super U, ? extends Publisher<Object>>)closingIndicator, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.ERROR)
    @SchedulerSupport("none")
    @NonNull
    public final <U, V> Flowable<Flowable<T>> window(@NonNull final Publisher<U> openingIndicator, @NonNull final Function<? super U, ? extends Publisher<V>> closingIndicator, final int bufferSize) {
        Objects.requireNonNull(openingIndicator, "openingIndicator is null");
        Objects.requireNonNull(closingIndicator, "closingIndicator is null");
        ObjectHelper.verifyPositive(bufferSize, "bufferSize");
        return RxJavaPlugins.onAssembly((Flowable<Flowable<T>>)new FlowableWindowBoundarySelector((Flowable<Object>)this, (Publisher<Object>)openingIndicator, (Function<? super Object, ? extends Publisher<Object>>)closingIndicator, bufferSize));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> withLatestFrom(@NonNull final Publisher<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> combiner) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableWithLatestFrom((Flowable<Object>)this, (BiFunction<? super Object, ? super Object, ?>)combiner, other));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, R> Flowable<R> withLatestFrom(@NonNull final Publisher<T1> source1, @NonNull final Publisher<T2> source2, @NonNull final Function3<? super T, ? super T1, ? super T2, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new Publisher[] { source1, source2 }, f);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, T3, R> Flowable<R> withLatestFrom(@NonNull final Publisher<T1> source1, @NonNull final Publisher<T2> source2, @NonNull final Publisher<T3> source3, @NonNull final Function4<? super T, ? super T1, ? super T2, ? super T3, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new Publisher[] { source1, source2, source3 }, f);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <T1, T2, T3, T4, R> Flowable<R> withLatestFrom(@NonNull final Publisher<T1> source1, @NonNull final Publisher<T2> source2, @NonNull final Publisher<T3> source3, @NonNull final Publisher<T4> source4, @NonNull final Function5<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> combiner) {
        Objects.requireNonNull(source1, "source1 is null");
        Objects.requireNonNull(source2, "source2 is null");
        Objects.requireNonNull(source3, "source3 is null");
        Objects.requireNonNull(source4, "source4 is null");
        Objects.requireNonNull(combiner, "combiner is null");
        final Function<Object[], R> f = Functions.toFunction(combiner);
        return this.withLatestFrom(new Publisher[] { source1, source2, source3, source4 }, f);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> withLatestFrom(@NonNull final Publisher<?>[] others, @NonNull final Function<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableWithLatestFromMany((Flowable<Object>)this, others, (Function<? super Object[], Object>)combiner));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> withLatestFrom(@NonNull final Iterable<? extends Publisher<?>> others, @NonNull final Function<? super Object[], R> combiner) {
        Objects.requireNonNull(others, "others is null");
        Objects.requireNonNull(combiner, "combiner is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableWithLatestFromMany((Flowable<Object>)this, others, (Function<? super Object[], Object>)combiner));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> zipWith(@NonNull final Iterable<U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        Objects.requireNonNull(zipper, "zipper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableZipIterable((Flowable<Object>)this, (Iterable<Object>)other, (BiFunction<? super Object, ? super Object, ?>)zipper));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> zipWith(@NonNull final Publisher<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper) {
        Objects.requireNonNull(other, "other is null");
        return zip((Publisher<?>)this, (Publisher<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> zipWith(@NonNull final Publisher<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper, final boolean delayError) {
        return zip((Publisher<?>)this, (Publisher<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper, delayError);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <U, R> Flowable<R> zipWith(@NonNull final Publisher<? extends U> other, @NonNull final BiFunction<? super T, ? super U, ? extends R> zipper, final boolean delayError, final int bufferSize) {
        return zip((Publisher<?>)this, (Publisher<?>)other, (BiFunction<? super Object, ? super Object, ? extends R>)zipper, delayError, bufferSize);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final TestSubscriber<T> test() {
        final TestSubscriber<T> ts = new TestSubscriber<T>();
        this.subscribe(ts);
        return ts;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final TestSubscriber<T> test(final long initialRequest) {
        final TestSubscriber<T> ts = new TestSubscriber<T>(initialRequest);
        this.subscribe(ts);
        return ts;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final TestSubscriber<T> test(final long initialRequest, final boolean cancel) {
        final TestSubscriber<T> ts = new TestSubscriber<T>(initialRequest);
        if (cancel) {
            ts.cancel();
        }
        this.subscribe(ts);
        return ts;
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromOptional(@NonNull final Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return optional.map((java.util.function.Function<? super T, ? extends Flowable<T>>)Flowable::just).orElseGet(Flowable::empty);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromCompletionStage(@NonNull final CompletionStage<T> stage) {
        Objects.requireNonNull(stage, "stage is null");
        return RxJavaPlugins.onAssembly(new FlowableFromCompletionStage<T>(stage));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public static <T> Flowable<T> fromStream(@NonNull final Stream<T> stream) {
        Objects.requireNonNull(stream, "stream is null");
        return RxJavaPlugins.onAssembly(new FlowableFromStream<T>(stream));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> mapOptional(@NonNull final Function<? super T, Optional<? extends R>> mapper) {
        Objects.requireNonNull(mapper, "mapper is null");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableMapOptional((Flowable<Object>)this, (Function<? super Object, Optional<?>>)mapper));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final <R, A> Single<R> collect(@NonNull final Collector<? super T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return RxJavaPlugins.onAssembly((Single<R>)new FlowableCollectWithCollectorSingle((Flowable<Object>)this, (Collector<? super Object, Object, Object>)collector));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> firstStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new FlowableFirstStageSubscriber(true, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> singleStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new FlowableSingleStageSubscriber(true, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> lastStage(@Nullable final T defaultItem) {
        return this.subscribeWith(new FlowableLastStageSubscriber(true, defaultItem));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> firstOrErrorStage() {
        return this.subscribeWith(new FlowableFirstStageSubscriber(false, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> singleOrErrorStage() {
        return this.subscribeWith(new FlowableSingleStageSubscriber(false, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final CompletionStage<T> lastOrErrorStage() {
        return this.subscribeWith(new FlowableLastStageSubscriber(false, null));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Stream<T> blockingStream() {
        return this.blockingStream(bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final Stream<T> blockingStream(final int prefetch) {
        final Iterator<T> iterator = this.blockingIterable(prefetch).iterator();
        return (Stream)StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<?>)iterator, 0), false).onClose((Disposable)iterator::dispose);
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        return this.flatMapStream(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> concatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableFlatMapStream((Flowable<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper, prefetch));
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper) {
        return this.flatMapStream(mapper, bufferSize());
    }
    
    @CheckReturnValue
    @BackpressureSupport(BackpressureKind.FULL)
    @SchedulerSupport("none")
    @NonNull
    public final <R> Flowable<R> flatMapStream(@NonNull final Function<? super T, ? extends Stream<? extends R>> mapper, final int prefetch) {
        Objects.requireNonNull(mapper, "mapper is null");
        ObjectHelper.verifyPositive(prefetch, "prefetch");
        return RxJavaPlugins.onAssembly((Flowable<R>)new FlowableFlatMapStream((Flowable<Object>)this, (Function<? super Object, ? extends Stream<?>>)mapper, prefetch));
    }
    
    static {
        BUFFER_SIZE = Math.max(1, Integer.getInteger("rx3.buffer-size", 128));
    }
}
