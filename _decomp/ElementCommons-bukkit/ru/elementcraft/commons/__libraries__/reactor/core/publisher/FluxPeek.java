// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;

final class FluxPeek<T> extends InternalFluxOperator<T, T> implements SignalPeek<T>
{
    final Consumer<? super Subscription> onSubscribeCall;
    final Consumer<? super T> onNextCall;
    final Consumer<? super Throwable> onErrorCall;
    final Runnable onCompleteCall;
    final Runnable onAfterTerminateCall;
    final LongConsumer onRequestCall;
    final Runnable onCancelCall;
    
    FluxPeek(final Flux<? extends T> source, @Nullable final Consumer<? super Subscription> onSubscribeCall, @Nullable final Consumer<? super T> onNextCall, @Nullable final Consumer<? super Throwable> onErrorCall, @Nullable final Runnable onCompleteCall, @Nullable final Runnable onAfterTerminateCall, @Nullable final LongConsumer onRequestCall, @Nullable final Runnable onCancelCall) {
        super(source);
        this.onSubscribeCall = onSubscribeCall;
        this.onNextCall = onNextCall;
        this.onErrorCall = onErrorCall;
        this.onCompleteCall = onCompleteCall;
        this.onAfterTerminateCall = onAfterTerminateCall;
        this.onRequestCall = onRequestCall;
        this.onCancelCall = onCancelCall;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            final Fuseable.ConditionalSubscriber<T> s2 = (Fuseable.ConditionalSubscriber)actual;
            return new FluxPeekFuseable.PeekConditionalSubscriber<Object>(s2, this);
        }
        return new PeekSubscriber<Object>(actual, this);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    @Nullable
    @Override
    public Consumer<? super Subscription> onSubscribeCall() {
        return this.onSubscribeCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super T> onNextCall() {
        return this.onNextCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super Throwable> onErrorCall() {
        return this.onErrorCall;
    }
    
    @Nullable
    @Override
    public Runnable onCompleteCall() {
        return this.onCompleteCall;
    }
    
    @Nullable
    @Override
    public Runnable onAfterTerminateCall() {
        return this.onAfterTerminateCall;
    }
    
    @Nullable
    @Override
    public LongConsumer onRequestCall() {
        return this.onRequestCall;
    }
    
    @Nullable
    @Override
    public Runnable onCancelCall() {
        return this.onCancelCall;
    }
    
    static <T> void afterCompleteWithFailure(final SignalPeek<T> parent, final Throwable callbackFailure, final Context context) {
        Exceptions.throwIfFatal(callbackFailure);
        final Throwable _e = Operators.onOperatorError(callbackFailure, context);
        Operators.onErrorDropped(_e, context);
    }
    
    static <T> void afterErrorWithFailure(final SignalPeek<T> parent, final Throwable callbackFailure, final Throwable originalError, final Context context) {
        Exceptions.throwIfFatal(callbackFailure);
        final Throwable _e = Operators.onOperatorError(null, callbackFailure, originalError, context);
        Operators.onErrorDropped(_e, context);
    }
    
    static final class PeekSubscriber<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final SignalPeek<T> parent;
        Subscription s;
        boolean done;
        
        PeekSubscriber(final CoreSubscriber<? super T> actual, final SignalPeek<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Context currentContext() {
            final Context c = this.actual.currentContext();
            if (!c.isEmpty() && this.parent.onCurrentContextCall() != null) {
                this.parent.onCurrentContextCall().accept(c);
            }
            return c;
        }
        
        @Override
        public void request(final long n) {
            final LongConsumer requestHook = this.parent.onRequestCall();
            if (requestHook != null) {
                try {
                    requestHook.accept(n);
                }
                catch (final Throwable e) {
                    Operators.onOperatorError(e, this.actual.currentContext());
                }
            }
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            final Runnable cancelHook = this.parent.onCancelCall();
            if (cancelHook != null) {
                try {
                    cancelHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final Consumer<? super Subscription> subscribeHook = this.parent.onSubscribeCall();
                if (subscribeHook != null) {
                    try {
                        subscribeHook.accept(s);
                    }
                    catch (final Throwable e) {
                        Operators.error(this.actual, Operators.onOperatorError(s, e, this.actual.currentContext()));
                        return;
                    }
                }
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final Consumer<? super T> nextHook = this.parent.onNextCall();
            if (nextHook != null) {
                try {
                    nextHook.accept(t);
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ == null) {
                        this.request(1L);
                        return;
                    }
                    this.onError(e_);
                    return;
                }
            }
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Consumer<? super Throwable> errorHook = this.parent.onErrorCall();
            if (errorHook != null) {
                try {
                    errorHook.accept(t);
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.actual.currentContext());
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (errorHook == null || (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t)) {
                    throw use;
                }
            }
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterErrorWithFailure(this.parent, e2, t, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            final Runnable completeHook = this.parent.onCompleteCall();
            if (completeHook != null) {
                try {
                    completeHook.run();
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.done = true;
            this.actual.onComplete();
            final Runnable afterTerminateHook = this.parent.onAfterTerminateCall();
            if (afterTerminateHook != null) {
                try {
                    afterTerminateHook.run();
                }
                catch (final Throwable e2) {
                    FluxPeek.afterCompleteWithFailure(this.parent, e2, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
    }
}
