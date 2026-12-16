// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;

public final class SafeSubscriber<T> implements FlowableSubscriber<T>, Subscription
{
    final Subscriber<? super T> downstream;
    Subscription upstream;
    boolean done;
    
    public SafeSubscriber(@NonNull final Subscriber<? super T> downstream) {
        this.downstream = downstream;
    }
    
    @Override
    public void onSubscribe(@NonNull final Subscription s) {
        if (SubscriptionHelper.validate(this.upstream, s)) {
            this.upstream = s;
            try {
                this.downstream.onSubscribe(this);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                this.done = true;
                try {
                    s.cancel();
                }
                catch (final Throwable e2) {
                    Exceptions.throwIfFatal(e2);
                    RxJavaPlugins.onError(new CompositeException(new Throwable[] { e, e2 }));
                    return;
                }
                RxJavaPlugins.onError(e);
            }
        }
    }
    
    @Override
    public void onNext(@NonNull final T t) {
        if (this.done) {
            return;
        }
        if (this.upstream == null) {
            this.onNextNoSubscription();
            return;
        }
        if (t == null) {
            final Throwable ex = ExceptionHelper.createNullPointerException("onNext called with a null Throwable.");
            try {
                this.upstream.cancel();
            }
            catch (final Throwable e1) {
                Exceptions.throwIfFatal(e1);
                this.onError(new CompositeException(new Throwable[] { ex, e1 }));
                return;
            }
            this.onError(ex);
            return;
        }
        try {
            this.downstream.onNext(t);
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            try {
                this.upstream.cancel();
            }
            catch (final Throwable e1) {
                Exceptions.throwIfFatal(e1);
                this.onError(new CompositeException(new Throwable[] { e2, e1 }));
                return;
            }
            this.onError(e2);
        }
    }
    
    void onNextNoSubscription() {
        this.done = true;
        final Throwable ex = new NullPointerException("Subscription not set!");
        try {
            this.downstream.onSubscribe(EmptySubscription.INSTANCE);
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            RxJavaPlugins.onError(new CompositeException(new Throwable[] { ex, e }));
            return;
        }
        try {
            this.downstream.onError(ex);
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            RxJavaPlugins.onError(new CompositeException(new Throwable[] { ex, e }));
        }
    }
    
    @Override
    public void onError(@NonNull Throwable t) {
        if (this.done) {
            RxJavaPlugins.onError(t);
            return;
        }
        this.done = true;
        if (this.upstream == null) {
            final Throwable npe = new NullPointerException("Subscription not set!");
            try {
                this.downstream.onSubscribe(EmptySubscription.INSTANCE);
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { t, npe, e }));
                return;
            }
            try {
                this.downstream.onError(new CompositeException(new Throwable[] { t, npe }));
            }
            catch (final Throwable e) {
                Exceptions.throwIfFatal(e);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { t, npe, e }));
            }
            return;
        }
        if (t == null) {
            t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
        }
        try {
            this.downstream.onError(t);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            RxJavaPlugins.onError(new CompositeException(new Throwable[] { t, ex }));
        }
    }
    
    @Override
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        if (this.upstream == null) {
            this.onCompleteNoSubscription();
            return;
        }
        try {
            this.downstream.onComplete();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            RxJavaPlugins.onError(e);
        }
    }
    
    void onCompleteNoSubscription() {
        final Throwable ex = new NullPointerException("Subscription not set!");
        try {
            this.downstream.onSubscribe(EmptySubscription.INSTANCE);
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            RxJavaPlugins.onError(new CompositeException(new Throwable[] { ex, e }));
            return;
        }
        try {
            this.downstream.onError(ex);
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            RxJavaPlugins.onError(new CompositeException(new Throwable[] { ex, e }));
        }
    }
    
    @Override
    public void request(final long n) {
        try {
            this.upstream.request(n);
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            try {
                this.upstream.cancel();
            }
            catch (final Throwable e2) {
                Exceptions.throwIfFatal(e2);
                RxJavaPlugins.onError(new CompositeException(new Throwable[] { e, e2 }));
                return;
            }
            RxJavaPlugins.onError(e);
        }
    }
    
    @Override
    public void cancel() {
        try {
            this.upstream.cancel();
        }
        catch (final Throwable e1) {
            Exceptions.throwIfFatal(e1);
            RxJavaPlugins.onError(e1);
        }
    }
}
