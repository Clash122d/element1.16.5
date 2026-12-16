// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.LambdaConsumerIntrospection;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicReference;

public final class BoundedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription, Disposable, LambdaConsumerIntrospection
{
    private static final long serialVersionUID = -7251123623727029452L;
    final Consumer<? super T> onNext;
    final Consumer<? super Throwable> onError;
    final Action onComplete;
    final Consumer<? super Subscription> onSubscribe;
    final int bufferSize;
    int consumed;
    final int limit;
    
    public BoundedSubscriber(final Consumer<? super T> onNext, final Consumer<? super Throwable> onError, final Action onComplete, final Consumer<? super Subscription> onSubscribe, final int bufferSize) {
        this.onNext = onNext;
        this.onError = onError;
        this.onComplete = onComplete;
        this.onSubscribe = onSubscribe;
        this.bufferSize = bufferSize;
        this.limit = bufferSize - (bufferSize >> 2);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        if (SubscriptionHelper.setOnce(this, s)) {
            try {
                this.onSubscribe.accept(this);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                s.cancel();
                this.onError(e);
            }
        }
    }
    
    @Override
    public void onNext(final T t) {
        if (!this.isDisposed()) {
            try {
                this.onNext.accept(t);
                final int c = this.consumed + 1;
                if (c == this.limit) {
                    this.consumed = 0;
                    this.get().request(this.limit);
                }
                else {
                    this.consumed = c;
                }
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.get().cancel();
                this.onError(e);
            }
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.get() != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.onError.accept(t);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { t, e }));
            }
        }
        else {
            RxJavaPlugins.onError(t);
        }
    }
    
    @Override
    public void onComplete() {
        if (this.get() != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.onComplete.run();
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(e);
            }
        }
    }
    
    @Override
    public void dispose() {
        this.cancel();
    }
    
    @Override
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }
    
    @Override
    public void request(final long n) {
        this.get().request(n);
    }
    
    @Override
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }
    
    @Override
    public boolean hasCustomOnError() {
        return this.onError != Functions.ON_ERROR_MISSING;
    }
}
