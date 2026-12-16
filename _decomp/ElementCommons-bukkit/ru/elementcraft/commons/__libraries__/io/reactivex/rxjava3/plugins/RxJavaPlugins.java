// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.SingleScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.NewThreadScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.IoScheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.schedulers.ComputationScheduler;
import java.util.concurrent.ThreadFactory;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.UndeliverableException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BooleanSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.BiFunction;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables.ConnectableObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.flowables.ConnectableFlowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class RxJavaPlugins
{
    @Nullable
    static volatile Consumer<? super Throwable> errorHandler;
    @Nullable
    static volatile Function<? super Runnable, ? extends Runnable> onScheduleHandler;
    @Nullable
    static volatile Function<? super Supplier<Scheduler>, ? extends Scheduler> onInitComputationHandler;
    @Nullable
    static volatile Function<? super Supplier<Scheduler>, ? extends Scheduler> onInitSingleHandler;
    @Nullable
    static volatile Function<? super Supplier<Scheduler>, ? extends Scheduler> onInitIoHandler;
    @Nullable
    static volatile Function<? super Supplier<Scheduler>, ? extends Scheduler> onInitNewThreadHandler;
    @Nullable
    static volatile Function<? super Scheduler, ? extends Scheduler> onComputationHandler;
    @Nullable
    static volatile Function<? super Scheduler, ? extends Scheduler> onSingleHandler;
    @Nullable
    static volatile Function<? super Scheduler, ? extends Scheduler> onIoHandler;
    @Nullable
    static volatile Function<? super Scheduler, ? extends Scheduler> onNewThreadHandler;
    @Nullable
    static volatile Function<? super Flowable, ? extends Flowable> onFlowableAssembly;
    @Nullable
    static volatile Function<? super ConnectableFlowable, ? extends ConnectableFlowable> onConnectableFlowableAssembly;
    @Nullable
    static volatile Function<? super Observable, ? extends Observable> onObservableAssembly;
    @Nullable
    static volatile Function<? super ConnectableObservable, ? extends ConnectableObservable> onConnectableObservableAssembly;
    @Nullable
    static volatile Function<? super Maybe, ? extends Maybe> onMaybeAssembly;
    @Nullable
    static volatile Function<? super Single, ? extends Single> onSingleAssembly;
    @Nullable
    static volatile Function<? super Completable, ? extends Completable> onCompletableAssembly;
    @Nullable
    static volatile Function<? super ParallelFlowable, ? extends ParallelFlowable> onParallelAssembly;
    @Nullable
    static volatile BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> onFlowableSubscribe;
    @Nullable
    static volatile BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> onMaybeSubscribe;
    @Nullable
    static volatile BiFunction<? super Observable, ? super Observer, ? extends Observer> onObservableSubscribe;
    @Nullable
    static volatile BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> onSingleSubscribe;
    @Nullable
    static volatile BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> onCompletableSubscribe;
    @Nullable
    static volatile BiFunction<? super ParallelFlowable, ? super Subscriber[], ? extends Subscriber[]> onParallelSubscribe;
    @Nullable
    static volatile BooleanSupplier onBeforeBlocking;
    static volatile boolean lockdown;
    static volatile boolean failNonBlockingScheduler;
    
    public static void lockdown() {
        RxJavaPlugins.lockdown = true;
    }
    
    public static boolean isLockdown() {
        return RxJavaPlugins.lockdown;
    }
    
    public static void setFailOnNonBlockingScheduler(final boolean enable) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.failNonBlockingScheduler = enable;
    }
    
    public static boolean isFailOnNonBlockingScheduler() {
        return RxJavaPlugins.failNonBlockingScheduler;
    }
    
    @Nullable
    public static Function<? super Scheduler, ? extends Scheduler> getComputationSchedulerHandler() {
        return RxJavaPlugins.onComputationHandler;
    }
    
    @Nullable
    public static Consumer<? super Throwable> getErrorHandler() {
        return RxJavaPlugins.errorHandler;
    }
    
    @Nullable
    public static Function<? super Supplier<Scheduler>, ? extends Scheduler> getInitComputationSchedulerHandler() {
        return RxJavaPlugins.onInitComputationHandler;
    }
    
    @Nullable
    public static Function<? super Supplier<Scheduler>, ? extends Scheduler> getInitIoSchedulerHandler() {
        return RxJavaPlugins.onInitIoHandler;
    }
    
    @Nullable
    public static Function<? super Supplier<Scheduler>, ? extends Scheduler> getInitNewThreadSchedulerHandler() {
        return RxJavaPlugins.onInitNewThreadHandler;
    }
    
    @Nullable
    public static Function<? super Supplier<Scheduler>, ? extends Scheduler> getInitSingleSchedulerHandler() {
        return RxJavaPlugins.onInitSingleHandler;
    }
    
    @Nullable
    public static Function<? super Scheduler, ? extends Scheduler> getIoSchedulerHandler() {
        return RxJavaPlugins.onIoHandler;
    }
    
    @Nullable
    public static Function<? super Scheduler, ? extends Scheduler> getNewThreadSchedulerHandler() {
        return RxJavaPlugins.onNewThreadHandler;
    }
    
    @Nullable
    public static Function<? super Runnable, ? extends Runnable> getScheduleHandler() {
        return RxJavaPlugins.onScheduleHandler;
    }
    
    @Nullable
    public static Function<? super Scheduler, ? extends Scheduler> getSingleSchedulerHandler() {
        return RxJavaPlugins.onSingleHandler;
    }
    
    @NonNull
    public static Scheduler initComputationScheduler(@NonNull final Supplier<Scheduler> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        final Function<? super Supplier<Scheduler>, ? extends Scheduler> f = RxJavaPlugins.onInitComputationHandler;
        if (f == null) {
            return callRequireNonNull(defaultScheduler);
        }
        return applyRequireNonNull(f, defaultScheduler);
    }
    
    @NonNull
    public static Scheduler initIoScheduler(@NonNull final Supplier<Scheduler> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        final Function<? super Supplier<Scheduler>, ? extends Scheduler> f = RxJavaPlugins.onInitIoHandler;
        if (f == null) {
            return callRequireNonNull(defaultScheduler);
        }
        return applyRequireNonNull(f, defaultScheduler);
    }
    
    @NonNull
    public static Scheduler initNewThreadScheduler(@NonNull final Supplier<Scheduler> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        final Function<? super Supplier<Scheduler>, ? extends Scheduler> f = RxJavaPlugins.onInitNewThreadHandler;
        if (f == null) {
            return callRequireNonNull(defaultScheduler);
        }
        return applyRequireNonNull(f, defaultScheduler);
    }
    
    @NonNull
    public static Scheduler initSingleScheduler(@NonNull final Supplier<Scheduler> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        final Function<? super Supplier<Scheduler>, ? extends Scheduler> f = RxJavaPlugins.onInitSingleHandler;
        if (f == null) {
            return callRequireNonNull(defaultScheduler);
        }
        return applyRequireNonNull(f, defaultScheduler);
    }
    
    @NonNull
    public static Scheduler onComputationScheduler(@NonNull final Scheduler defaultScheduler) {
        final Function<? super Scheduler, ? extends Scheduler> f = RxJavaPlugins.onComputationHandler;
        if (f == null) {
            return defaultScheduler;
        }
        return apply(f, defaultScheduler);
    }
    
    public static void onError(@NonNull Throwable error) {
        final Consumer<? super Throwable> f = RxJavaPlugins.errorHandler;
        if (error == null) {
            error = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
        }
        else if (!isBug(error)) {
            error = new UndeliverableException(error);
        }
        if (f != null) {
            try {
                f.accept(error);
                return;
            }
            catch (final Throwable e) {
                e.printStackTrace();
                uncaught(e);
            }
        }
        error.printStackTrace();
        uncaught(error);
    }
    
    static boolean isBug(final Throwable error) {
        return error instanceof OnErrorNotImplementedException || error instanceof MissingBackpressureException || error instanceof QueueOverflowException || error instanceof IllegalStateException || error instanceof NullPointerException || error instanceof IllegalArgumentException || error instanceof CompositeException;
    }
    
    static void uncaught(@NonNull final Throwable error) {
        final Thread currentThread = Thread.currentThread();
        final Thread.UncaughtExceptionHandler handler = currentThread.getUncaughtExceptionHandler();
        handler.uncaughtException(currentThread, error);
    }
    
    @NonNull
    public static Scheduler onIoScheduler(@NonNull final Scheduler defaultScheduler) {
        final Function<? super Scheduler, ? extends Scheduler> f = RxJavaPlugins.onIoHandler;
        if (f == null) {
            return defaultScheduler;
        }
        return apply(f, defaultScheduler);
    }
    
    @NonNull
    public static Scheduler onNewThreadScheduler(@NonNull final Scheduler defaultScheduler) {
        final Function<? super Scheduler, ? extends Scheduler> f = RxJavaPlugins.onNewThreadHandler;
        if (f == null) {
            return defaultScheduler;
        }
        return apply(f, defaultScheduler);
    }
    
    @NonNull
    public static Runnable onSchedule(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        final Function<? super Runnable, ? extends Runnable> f = RxJavaPlugins.onScheduleHandler;
        if (f == null) {
            return run;
        }
        return apply(f, run);
    }
    
    @NonNull
    public static Scheduler onSingleScheduler(@NonNull final Scheduler defaultScheduler) {
        final Function<? super Scheduler, ? extends Scheduler> f = RxJavaPlugins.onSingleHandler;
        if (f == null) {
            return defaultScheduler;
        }
        return apply(f, defaultScheduler);
    }
    
    public static void reset() {
        setErrorHandler(null);
        setScheduleHandler(null);
        setComputationSchedulerHandler(null);
        setInitComputationSchedulerHandler(null);
        setIoSchedulerHandler(null);
        setInitIoSchedulerHandler(null);
        setSingleSchedulerHandler(null);
        setInitSingleSchedulerHandler(null);
        setNewThreadSchedulerHandler(null);
        setInitNewThreadSchedulerHandler(null);
        setOnFlowableAssembly(null);
        setOnFlowableSubscribe(null);
        setOnObservableAssembly(null);
        setOnObservableSubscribe(null);
        setOnSingleAssembly(null);
        setOnSingleSubscribe(null);
        setOnCompletableAssembly(null);
        setOnCompletableSubscribe(null);
        setOnConnectableFlowableAssembly(null);
        setOnConnectableObservableAssembly(null);
        setOnMaybeAssembly(null);
        setOnMaybeSubscribe(null);
        setOnParallelAssembly(null);
        setOnParallelSubscribe(null);
        setFailOnNonBlockingScheduler(false);
        setOnBeforeBlocking(null);
    }
    
    public static void setComputationSchedulerHandler(@Nullable final Function<? super Scheduler, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onComputationHandler = handler;
    }
    
    public static void setErrorHandler(@Nullable final Consumer<? super Throwable> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.errorHandler = handler;
    }
    
    public static void setInitComputationSchedulerHandler(@Nullable final Function<? super Supplier<Scheduler>, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onInitComputationHandler = handler;
    }
    
    public static void setInitIoSchedulerHandler(@Nullable final Function<? super Supplier<Scheduler>, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onInitIoHandler = handler;
    }
    
    public static void setInitNewThreadSchedulerHandler(@Nullable final Function<? super Supplier<Scheduler>, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onInitNewThreadHandler = handler;
    }
    
    public static void setInitSingleSchedulerHandler(@Nullable final Function<? super Supplier<Scheduler>, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onInitSingleHandler = handler;
    }
    
    public static void setIoSchedulerHandler(@Nullable final Function<? super Scheduler, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onIoHandler = handler;
    }
    
    public static void setNewThreadSchedulerHandler(@Nullable final Function<? super Scheduler, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onNewThreadHandler = handler;
    }
    
    public static void setScheduleHandler(@Nullable final Function<? super Runnable, ? extends Runnable> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onScheduleHandler = handler;
    }
    
    public static void setSingleSchedulerHandler(@Nullable final Function<? super Scheduler, ? extends Scheduler> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onSingleHandler = handler;
    }
    
    static void unlock() {
        RxJavaPlugins.lockdown = false;
    }
    
    @Nullable
    public static Function<? super Completable, ? extends Completable> getOnCompletableAssembly() {
        return RxJavaPlugins.onCompletableAssembly;
    }
    
    @Nullable
    public static BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> getOnCompletableSubscribe() {
        return RxJavaPlugins.onCompletableSubscribe;
    }
    
    @Nullable
    public static Function<? super Flowable, ? extends Flowable> getOnFlowableAssembly() {
        return RxJavaPlugins.onFlowableAssembly;
    }
    
    @Nullable
    public static Function<? super ConnectableFlowable, ? extends ConnectableFlowable> getOnConnectableFlowableAssembly() {
        return RxJavaPlugins.onConnectableFlowableAssembly;
    }
    
    @Nullable
    public static BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> getOnFlowableSubscribe() {
        return RxJavaPlugins.onFlowableSubscribe;
    }
    
    @Nullable
    public static BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> getOnMaybeSubscribe() {
        return RxJavaPlugins.onMaybeSubscribe;
    }
    
    @Nullable
    public static Function<? super Maybe, ? extends Maybe> getOnMaybeAssembly() {
        return RxJavaPlugins.onMaybeAssembly;
    }
    
    @Nullable
    public static Function<? super Single, ? extends Single> getOnSingleAssembly() {
        return RxJavaPlugins.onSingleAssembly;
    }
    
    @Nullable
    public static BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> getOnSingleSubscribe() {
        return RxJavaPlugins.onSingleSubscribe;
    }
    
    @Nullable
    public static Function<? super Observable, ? extends Observable> getOnObservableAssembly() {
        return RxJavaPlugins.onObservableAssembly;
    }
    
    @Nullable
    public static Function<? super ConnectableObservable, ? extends ConnectableObservable> getOnConnectableObservableAssembly() {
        return RxJavaPlugins.onConnectableObservableAssembly;
    }
    
    @Nullable
    public static BiFunction<? super Observable, ? super Observer, ? extends Observer> getOnObservableSubscribe() {
        return RxJavaPlugins.onObservableSubscribe;
    }
    
    public static void setOnCompletableAssembly(@Nullable final Function<? super Completable, ? extends Completable> onCompletableAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onCompletableAssembly = onCompletableAssembly;
    }
    
    public static void setOnCompletableSubscribe(@Nullable final BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> onCompletableSubscribe) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onCompletableSubscribe = onCompletableSubscribe;
    }
    
    public static void setOnFlowableAssembly(@Nullable final Function<? super Flowable, ? extends Flowable> onFlowableAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onFlowableAssembly = onFlowableAssembly;
    }
    
    public static void setOnMaybeAssembly(@Nullable final Function<? super Maybe, ? extends Maybe> onMaybeAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onMaybeAssembly = onMaybeAssembly;
    }
    
    public static void setOnConnectableFlowableAssembly(@Nullable final Function<? super ConnectableFlowable, ? extends ConnectableFlowable> onConnectableFlowableAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onConnectableFlowableAssembly = onConnectableFlowableAssembly;
    }
    
    public static void setOnFlowableSubscribe(@Nullable final BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> onFlowableSubscribe) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onFlowableSubscribe = onFlowableSubscribe;
    }
    
    public static void setOnMaybeSubscribe(@Nullable final BiFunction<? super Maybe, MaybeObserver, ? extends MaybeObserver> onMaybeSubscribe) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onMaybeSubscribe = onMaybeSubscribe;
    }
    
    public static void setOnObservableAssembly(@Nullable final Function<? super Observable, ? extends Observable> onObservableAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onObservableAssembly = onObservableAssembly;
    }
    
    public static void setOnConnectableObservableAssembly(@Nullable final Function<? super ConnectableObservable, ? extends ConnectableObservable> onConnectableObservableAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onConnectableObservableAssembly = onConnectableObservableAssembly;
    }
    
    public static void setOnObservableSubscribe(@Nullable final BiFunction<? super Observable, ? super Observer, ? extends Observer> onObservableSubscribe) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onObservableSubscribe = onObservableSubscribe;
    }
    
    public static void setOnSingleAssembly(@Nullable final Function<? super Single, ? extends Single> onSingleAssembly) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onSingleAssembly = onSingleAssembly;
    }
    
    public static void setOnSingleSubscribe(@Nullable final BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> onSingleSubscribe) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onSingleSubscribe = onSingleSubscribe;
    }
    
    @NonNull
    public static <T> Subscriber<? super T> onSubscribe(@NonNull final Flowable<T> source, @NonNull final Subscriber<? super T> subscriber) {
        final BiFunction<? super Flowable, ? super Subscriber, ? extends Subscriber> f = RxJavaPlugins.onFlowableSubscribe;
        if (f != null) {
            return apply((BiFunction<? super Flowable, ? super Subscriber, Subscriber<? super T>>)f, (Object)source, (Object)subscriber);
        }
        return subscriber;
    }
    
    @NonNull
    public static <T> Observer<? super T> onSubscribe(@NonNull final Observable<T> source, @NonNull final Observer<? super T> observer) {
        final BiFunction<? super Observable, ? super Observer, ? extends Observer> f = RxJavaPlugins.onObservableSubscribe;
        if (f != null) {
            return apply((BiFunction<? super Observable, ? super Observer, Observer<? super T>>)f, (Object)source, (Object)observer);
        }
        return observer;
    }
    
    @NonNull
    public static <T> SingleObserver<? super T> onSubscribe(@NonNull final Single<T> source, @NonNull final SingleObserver<? super T> observer) {
        final BiFunction<? super Single, ? super SingleObserver, ? extends SingleObserver> f = RxJavaPlugins.onSingleSubscribe;
        if (f != null) {
            return apply((BiFunction<? super Single, ? super SingleObserver, SingleObserver<? super T>>)f, (Object)source, (Object)observer);
        }
        return observer;
    }
    
    @NonNull
    public static CompletableObserver onSubscribe(@NonNull final Completable source, @NonNull final CompletableObserver observer) {
        final BiFunction<? super Completable, ? super CompletableObserver, ? extends CompletableObserver> f = RxJavaPlugins.onCompletableSubscribe;
        if (f != null) {
            return apply((BiFunction<? super Completable, ? super CompletableObserver, CompletableObserver>)f, (Object)source, (Object)observer);
        }
        return observer;
    }
    
    @NonNull
    public static <T> MaybeObserver<? super T> onSubscribe(@NonNull final Maybe<T> source, @NonNull final MaybeObserver<? super T> observer) {
        final BiFunction<? super Maybe, ? super MaybeObserver, ? extends MaybeObserver> f = RxJavaPlugins.onMaybeSubscribe;
        if (f != null) {
            return apply((BiFunction<? super Maybe, ? super MaybeObserver, MaybeObserver<? super T>>)f, (Object)source, (Object)observer);
        }
        return observer;
    }
    
    @NonNull
    public static <T> Subscriber<? super T>[] onSubscribe(@NonNull final ParallelFlowable<T> source, @NonNull final Subscriber<? super T>[] subscribers) {
        final BiFunction<? super ParallelFlowable, ? super Subscriber[], ? extends Subscriber[]> f = RxJavaPlugins.onParallelSubscribe;
        if (f != null) {
            return apply((BiFunction<? super ParallelFlowable, ? super Subscriber[], Subscriber[]>)f, (Object)source, (Object)subscribers);
        }
        return subscribers;
    }
    
    @NonNull
    public static <T> Maybe<T> onAssembly(@NonNull final Maybe<T> source) {
        final Function<? super Maybe, ? extends Maybe> f = RxJavaPlugins.onMaybeAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static <T> Flowable<T> onAssembly(@NonNull final Flowable<T> source) {
        final Function<? super Flowable, ? extends Flowable> f = RxJavaPlugins.onFlowableAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static <T> ConnectableFlowable<T> onAssembly(@NonNull final ConnectableFlowable<T> source) {
        final Function<? super ConnectableFlowable, ? extends ConnectableFlowable> f = RxJavaPlugins.onConnectableFlowableAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static <T> Observable<T> onAssembly(@NonNull final Observable<T> source) {
        final Function<? super Observable, ? extends Observable> f = RxJavaPlugins.onObservableAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static <T> ConnectableObservable<T> onAssembly(@NonNull final ConnectableObservable<T> source) {
        final Function<? super ConnectableObservable, ? extends ConnectableObservable> f = RxJavaPlugins.onConnectableObservableAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static <T> Single<T> onAssembly(@NonNull final Single<T> source) {
        final Function<? super Single, ? extends Single> f = RxJavaPlugins.onSingleAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    @NonNull
    public static Completable onAssembly(@NonNull final Completable source) {
        final Function<? super Completable, ? extends Completable> f = RxJavaPlugins.onCompletableAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    public static void setOnParallelAssembly(@Nullable final Function<? super ParallelFlowable, ? extends ParallelFlowable> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onParallelAssembly = handler;
    }
    
    @Nullable
    public static Function<? super ParallelFlowable, ? extends ParallelFlowable> getOnParallelAssembly() {
        return RxJavaPlugins.onParallelAssembly;
    }
    
    public static void setOnParallelSubscribe(@Nullable final BiFunction<? super ParallelFlowable, ? super Subscriber[], ? extends Subscriber[]> handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onParallelSubscribe = handler;
    }
    
    @Nullable
    public static BiFunction<? super ParallelFlowable, ? super Subscriber[], ? extends Subscriber[]> getOnParallelSubscribe() {
        return RxJavaPlugins.onParallelSubscribe;
    }
    
    @NonNull
    public static <T> ParallelFlowable<T> onAssembly(@NonNull final ParallelFlowable<T> source) {
        final Function<? super ParallelFlowable, ? extends ParallelFlowable> f = RxJavaPlugins.onParallelAssembly;
        if (f != null) {
            return apply(f, source);
        }
        return source;
    }
    
    public static boolean onBeforeBlocking() {
        final BooleanSupplier f = RxJavaPlugins.onBeforeBlocking;
        if (f != null) {
            try {
                return f.getAsBoolean();
            }
            catch (final Throwable ex) {
                throw ExceptionHelper.wrapOrThrow(ex);
            }
        }
        return false;
    }
    
    public static void setOnBeforeBlocking(@Nullable final BooleanSupplier handler) {
        if (RxJavaPlugins.lockdown) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        RxJavaPlugins.onBeforeBlocking = handler;
    }
    
    @Nullable
    public static BooleanSupplier getOnBeforeBlocking() {
        return RxJavaPlugins.onBeforeBlocking;
    }
    
    @NonNull
    public static Scheduler createComputationScheduler(@NonNull final ThreadFactory threadFactory) {
        return new ComputationScheduler(Objects.requireNonNull(threadFactory, "threadFactory is null"));
    }
    
    @NonNull
    public static Scheduler createIoScheduler(@NonNull final ThreadFactory threadFactory) {
        return new IoScheduler(Objects.requireNonNull(threadFactory, "threadFactory is null"));
    }
    
    @NonNull
    public static Scheduler createNewThreadScheduler(@NonNull final ThreadFactory threadFactory) {
        return new NewThreadScheduler(Objects.requireNonNull(threadFactory, "threadFactory is null"));
    }
    
    @NonNull
    public static Scheduler createSingleScheduler(@NonNull final ThreadFactory threadFactory) {
        return new SingleScheduler(Objects.requireNonNull(threadFactory, "threadFactory is null"));
    }
    
    @NonNull
    public static Scheduler createExecutorScheduler(@NonNull final Executor executor, final boolean interruptibleWorker, final boolean fair) {
        return new ExecutorScheduler(executor, interruptibleWorker, fair);
    }
    
    @NonNull
    static <T, R> R apply(@NonNull final Function<T, R> f, @NonNull final T t) {
        try {
            return f.apply(t);
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }
    
    @NonNull
    static <T, U, R> R apply(@NonNull final BiFunction<T, U, R> f, @NonNull final T t, @NonNull final U u) {
        try {
            return f.apply(t, u);
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }
    
    @NonNull
    static Scheduler callRequireNonNull(@NonNull final Supplier<Scheduler> s) {
        try {
            return Objects.requireNonNull(s.get(), "Scheduler Supplier result can't be null");
        }
        catch (final Throwable ex) {
            throw ExceptionHelper.wrapOrThrow(ex);
        }
    }
    
    @NonNull
    static Scheduler applyRequireNonNull(@NonNull final Function<? super Supplier<Scheduler>, ? extends Scheduler> f, final Supplier<Scheduler> s) {
        return Objects.requireNonNull((Scheduler)apply((Function<? super Supplier<Scheduler>, T>)f, s), "Scheduler Supplier result can't be null");
    }
    
    private RxJavaPlugins() {
        throw new IllegalStateException("No instances!");
    }
}
