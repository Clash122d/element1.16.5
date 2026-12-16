// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

public abstract class BaseSubscriber<T> implements CoreSubscriber<T>, Subscription, Disposable
{
    volatile Subscription subscription;
    static AtomicReferenceFieldUpdater<BaseSubscriber, Subscription> S;
    
    protected Subscription upstream() {
        return this.subscription;
    }
    
    @Override
    public boolean isDisposed() {
        return this.subscription == Operators.cancelledSubscription();
    }
    
    @Override
    public void dispose() {
        this.cancel();
    }
    
    protected void hookOnSubscribe(final Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }
    
    protected void hookOnNext(final T value) {
    }
    
    protected void hookOnComplete() {
    }
    
    protected void hookOnError(final Throwable throwable) {
        throw Exceptions.errorCallbackNotImplemented(throwable);
    }
    
    protected void hookOnCancel() {
    }
    
    protected void hookFinally(final SignalType type) {
    }
    
    @Override
    public final void onSubscribe(final Subscription s) {
        if (Operators.setOnce(BaseSubscriber.S, this, s)) {
            try {
                this.hookOnSubscribe(s);
            }
            catch (final Throwable throwable) {
                this.onError(Operators.onOperatorError(s, throwable, this.currentContext()));
            }
        }
    }
    
    @Override
    public final void onNext(final T value) {
        Objects.requireNonNull(value, "onNext");
        try {
            this.hookOnNext(value);
        }
        catch (final Throwable throwable) {
            this.onError(Operators.onOperatorError(this.subscription, throwable, value, this.currentContext()));
        }
    }
    
    @Override
    public final void onError(final Throwable t) {
        Objects.requireNonNull(t, "onError");
        if (BaseSubscriber.S.getAndSet(this, Operators.cancelledSubscription()) == Operators.cancelledSubscription()) {
            Operators.onErrorDropped(t, this.currentContext());
            return;
        }
        try {
            this.hookOnError(t);
        }
        catch (Throwable e) {
            e = Exceptions.addSuppressed(e, t);
            Operators.onErrorDropped(e, this.currentContext());
        }
        finally {
            this.safeHookFinally(SignalType.ON_ERROR);
        }
    }
    
    @Override
    public final void onComplete() {
        if (BaseSubscriber.S.getAndSet(this, Operators.cancelledSubscription()) != Operators.cancelledSubscription()) {
            try {
                this.hookOnComplete();
            }
            catch (final Throwable throwable) {
                this.hookOnError(Operators.onOperatorError(throwable, this.currentContext()));
            }
            finally {
                this.safeHookFinally(SignalType.ON_COMPLETE);
            }
        }
    }
    
    @Override
    public final void request(final long n) {
        if (Operators.validate(n)) {
            final Subscription s = this.subscription;
            if (s != null) {
                s.request(n);
            }
        }
    }
    
    public final void requestUnbounded() {
        this.request(Long.MAX_VALUE);
    }
    
    @Override
    public final void cancel() {
        if (Operators.terminate(BaseSubscriber.S, this)) {
            try {
                this.hookOnCancel();
            }
            catch (final Throwable throwable) {
                this.hookOnError(Operators.onOperatorError(this.subscription, throwable, this.currentContext()));
            }
            finally {
                this.safeHookFinally(SignalType.CANCEL);
            }
        }
    }
    
    void safeHookFinally(final SignalType type) {
        try {
            this.hookFinally(type);
        }
        catch (final Throwable finallyFailure) {
            Operators.onErrorDropped(finallyFailure, this.currentContext());
        }
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    static {
        BaseSubscriber.S = (AtomicReferenceFieldUpdater<BaseSubscriber, Subscription>)AtomicReferenceFieldUpdater.newUpdater(BaseSubscriber.class, Subscription.class, "subscription");
    }
}
