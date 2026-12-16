// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface Disposable
{
    void dispose();
    
    boolean isDisposed();
    
    @NonNull
    default Disposable fromRunnable(@NonNull final Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return new RunnableDisposable(run);
    }
    
    @NonNull
    default Disposable fromAction(@NonNull final Action action) {
        Objects.requireNonNull(action, "action is null");
        return new ActionDisposable(action);
    }
    
    @NonNull
    default Disposable fromFuture(@NonNull final Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return fromFuture(future, true);
    }
    
    @NonNull
    default Disposable fromFuture(@NonNull final Future<?> future, final boolean allowInterrupt) {
        Objects.requireNonNull(future, "future is null");
        return new FutureDisposable(future, allowInterrupt);
    }
    
    @NonNull
    default Disposable fromSubscription(@NonNull final Subscription subscription) {
        Objects.requireNonNull(subscription, "subscription is null");
        return new SubscriptionDisposable(subscription);
    }
    
    @NonNull
    default Disposable fromAutoCloseable(@NonNull final AutoCloseable autoCloseable) {
        Objects.requireNonNull(autoCloseable, "autoCloseable is null");
        return new AutoCloseableDisposable(autoCloseable);
    }
    
    @NonNull
    default AutoCloseable toAutoCloseable(@NonNull final Disposable disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        return disposable::dispose;
    }
    
    @NonNull
    default Disposable empty() {
        return fromRunnable(Functions.EMPTY_RUNNABLE);
    }
    
    @NonNull
    default Disposable disposed() {
        return EmptyDisposable.INSTANCE;
    }
}
