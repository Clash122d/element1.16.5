// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class LambdaMonoSubscriber<T> implements InnerConsumer<T>, Disposable
{
    final Consumer<? super T> consumer;
    final Consumer<? super Throwable> errorConsumer;
    final Runnable completeConsumer;
    final Consumer<? super Subscription> subscriptionConsumer;
    final Context initialContext;
    volatile Subscription subscription;
    static final AtomicReferenceFieldUpdater<LambdaMonoSubscriber, Subscription> S;
    
    LambdaMonoSubscriber(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Consumer<? super Subscription> subscriptionConsumer, @Nullable final Context initialContext) {
        this.consumer = consumer;
        this.errorConsumer = errorConsumer;
        this.completeConsumer = completeConsumer;
        this.subscriptionConsumer = subscriptionConsumer;
        this.initialContext = ((initialContext == null) ? Context.empty() : initialContext);
    }
    
    LambdaMonoSubscriber(@Nullable final Consumer<? super T> consumer, @Nullable final Consumer<? super Throwable> errorConsumer, @Nullable final Runnable completeConsumer, @Nullable final Consumer<? super Subscription> subscriptionConsumer) {
        this(consumer, errorConsumer, completeConsumer, subscriptionConsumer, null);
    }
    
    @Override
    public Context currentContext() {
        return this.initialContext;
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (Operators.validate(this.subscription, s)) {
            this.subscription = s;
            if (this.subscriptionConsumer != null) {
                try {
                    this.subscriptionConsumer.accept(s);
                }
                catch (final Throwable t) {
                    Exceptions.throwIfFatal(t);
                    s.cancel();
                    this.onError(t);
                }
            }
            else {
                s.request(Long.MAX_VALUE);
            }
        }
    }
    
    @Override
    public final void onComplete() {
        final Subscription s = LambdaMonoSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
        if (s == Operators.cancelledSubscription()) {
            return;
        }
        if (this.completeConsumer != null) {
            try {
                this.completeConsumer.run();
            }
            catch (final Throwable t) {
                Operators.onErrorDropped(t, this.initialContext);
            }
        }
    }
    
    @Override
    public final void onError(final Throwable t) {
        final Subscription s = LambdaMonoSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
        if (s == Operators.cancelledSubscription()) {
            Operators.onErrorDropped(t, this.initialContext);
            return;
        }
        this.doError(t);
    }
    
    void doError(final Throwable t) {
        if (this.errorConsumer != null) {
            this.errorConsumer.accept(t);
        }
        else {
            Operators.onErrorDropped(Exceptions.errorCallbackNotImplemented(t), this.initialContext);
        }
    }
    
    @Override
    public final void onNext(final T x) {
        final Subscription s = LambdaMonoSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
        if (s == Operators.cancelledSubscription()) {
            Operators.onNextDropped(x, this.initialContext);
            return;
        }
        if (this.consumer != null) {
            try {
                this.consumer.accept(x);
            }
            catch (final Throwable t) {
                Exceptions.throwIfFatal(t);
                s.cancel();
                this.doError(t);
            }
        }
        if (this.completeConsumer != null) {
            try {
                this.completeConsumer.run();
            }
            catch (final Throwable t) {
                Operators.onErrorDropped(t, this.initialContext);
            }
        }
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return this.subscription;
        }
        if (key == Scannable.Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (key == Scannable.Attr.TERMINATED || key == Scannable.Attr.CANCELLED) {
            return this.isDisposed();
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }
    
    @Override
    public boolean isDisposed() {
        return this.subscription == Operators.cancelledSubscription();
    }
    
    @Override
    public void dispose() {
        final Subscription s = LambdaMonoSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
        if (s != null && s != Operators.cancelledSubscription()) {
            s.cancel();
        }
    }
    
    static {
        S = AtomicReferenceFieldUpdater.newUpdater(LambdaMonoSubscriber.class, Subscription.class, "subscription");
    }
}
