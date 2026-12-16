// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableAutoConnect;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.ObjectHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable.ObservableRefCount;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ConnectConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.SchedulerSupport;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public abstract class ConnectableObservable<T> extends Observable<T>
{
    @SchedulerSupport("none")
    public abstract void connect(@NonNull final Consumer<? super Disposable> connection);
    
    @SchedulerSupport("none")
    public abstract void reset();
    
    @SchedulerSupport("none")
    @NonNull
    public final Disposable connect() {
        final ConnectConsumer cc = new ConnectConsumer();
        this.connect(cc);
        return cc.disposable;
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public Observable<T> refCount() {
        return RxJavaPlugins.onAssembly(new ObservableRefCount<T>(this));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public final Observable<T> refCount(final int observerCount) {
        return this.refCount(observerCount, 0L, TimeUnit.NANOSECONDS, Schedulers.trampoline());
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> refCount(final long timeout, @NonNull final TimeUnit unit) {
        return this.refCount(1, timeout, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> refCount(final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        return this.refCount(1, timeout, unit, scheduler);
    }
    
    @CheckReturnValue
    @SchedulerSupport("io.reactivex:computation")
    @NonNull
    public final Observable<T> refCount(final int observerCount, final long timeout, @NonNull final TimeUnit unit) {
        return this.refCount(observerCount, timeout, unit, Schedulers.computation());
    }
    
    @CheckReturnValue
    @SchedulerSupport("custom")
    @NonNull
    public final Observable<T> refCount(final int observerCount, final long timeout, @NonNull final TimeUnit unit, @NonNull final Scheduler scheduler) {
        ObjectHelper.verifyPositive(observerCount, "observerCount");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableRefCount<T>(this, observerCount, timeout, unit, scheduler));
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public Observable<T> autoConnect() {
        return this.autoConnect(1);
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public Observable<T> autoConnect(final int numberOfObservers) {
        return this.autoConnect(numberOfObservers, Functions.emptyConsumer());
    }
    
    @CheckReturnValue
    @SchedulerSupport("none")
    @NonNull
    public Observable<T> autoConnect(final int numberOfObservers, @NonNull final Consumer<? super Disposable> connection) {
        Objects.requireNonNull(connection, "connection is null");
        if (numberOfObservers <= 0) {
            this.connect(connection);
            return (Observable<T>)RxJavaPlugins.onAssembly((ConnectableObservable<Object>)this);
        }
        return RxJavaPlugins.onAssembly(new ObservableAutoConnect<T>((ConnectableObservable<? extends T>)this, numberOfObservers, connection));
    }
}
