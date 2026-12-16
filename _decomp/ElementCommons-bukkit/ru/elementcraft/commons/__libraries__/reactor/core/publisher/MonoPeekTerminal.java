// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoPeekTerminal<T> extends InternalMonoOperator<T, T> implements Fuseable
{
    final BiConsumer<? super T, Throwable> onAfterTerminateCall;
    final Consumer<? super T> onSuccessCall;
    final Consumer<? super Throwable> onErrorCall;
    
    MonoPeekTerminal(final Mono<? extends T> source, @Nullable final Consumer<? super T> onSuccessCall, @Nullable final Consumer<? super Throwable> onErrorCall, @Nullable final BiConsumer<? super T, Throwable> onAfterTerminateCall) {
        super(source);
        this.onAfterTerminateCall = onAfterTerminateCall;
        this.onSuccessCall = onSuccessCall;
        this.onErrorCall = onErrorCall;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new MonoTerminalPeekSubscriber<Object>((ConditionalSubscriber)actual, this);
        }
        return new MonoTerminalPeekSubscriber<Object>(actual, this);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoTerminalPeekSubscriber<T> implements ConditionalSubscriber<T>, InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final ConditionalSubscriber<? super T> actualConditional;
        final MonoPeekTerminal<T> parent;
        Subscription s;
        @Nullable
        QueueSubscription<T> queueSubscription;
        int sourceMode;
        volatile boolean done;
        boolean valued;
        
        MonoTerminalPeekSubscriber(final ConditionalSubscriber<? super T> actual, final MonoPeekTerminal<T> parent) {
            this.actualConditional = actual;
            this.actual = actual;
            this.parent = parent;
        }
        
        MonoTerminalPeekSubscriber(final CoreSubscriber<? super T> actual, final MonoPeekTerminal<T> parent) {
            this.actual = actual;
            this.actualConditional = null;
            this.parent = parent;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.s = s;
            this.queueSubscription = Operators.as(s);
            this.actual.onSubscribe(this);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
                if (this.done) {
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                this.valued = true;
                if (this.parent.onSuccessCall != null) {
                    try {
                        this.parent.onSuccessCall.accept(t);
                    }
                    catch (final Throwable e) {
                        this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                        return;
                    }
                }
                this.actual.onNext(t);
                if (this.parent.onAfterTerminateCall != null) {
                    try {
                        this.parent.onAfterTerminateCall.accept(t, null);
                    }
                    catch (final Throwable e) {
                        Operators.onErrorDropped(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()), this.actual.currentContext());
                    }
                }
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return false;
            }
            if (this.actualConditional == null) {
                this.onNext(t);
                return false;
            }
            this.valued = true;
            if (this.parent.onSuccessCall != null) {
                try {
                    this.parent.onSuccessCall.accept(t);
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                    return false;
                }
            }
            final boolean r = this.actualConditional.tryOnNext(t);
            if (this.parent.onAfterTerminateCall != null) {
                try {
                    this.parent.onAfterTerminateCall.accept(t, null);
                }
                catch (final Throwable e2) {
                    Operators.onErrorDropped(Operators.onOperatorError(this.s, e2, t, this.actual.currentContext()), this.actual.currentContext());
                }
            }
            return r;
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            final Consumer<? super Throwable> onError = this.parent.onErrorCall;
            if (!this.valued && onError != null) {
                try {
                    onError.accept(t);
                }
                catch (final Throwable e) {
                    t = Operators.onOperatorError(null, e, t, this.actual.currentContext());
                }
            }
            try {
                this.actual.onError(t);
            }
            catch (final UnsupportedOperationException use) {
                if (onError == null || (!Exceptions.isErrorCallbackNotImplemented(use) && use.getCause() != t)) {
                    throw use;
                }
            }
            if (!this.valued && this.parent.onAfterTerminateCall != null) {
                try {
                    this.parent.onAfterTerminateCall.accept(null, t);
                }
                catch (final Throwable e) {
                    Operators.onErrorDropped(Operators.onOperatorError(e, this.actual.currentContext()), this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 0 && !this.valued && this.parent.onSuccessCall != null) {
                try {
                    this.parent.onSuccessCall.accept(null);
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, this.actual.currentContext()));
                    return;
                }
            }
            this.done = true;
            this.actual.onComplete();
            if (this.sourceMode == 0 && !this.valued && this.parent.onAfterTerminateCall != null) {
                try {
                    this.parent.onAfterTerminateCall.accept(null, null);
                }
                catch (final Throwable e) {
                    Operators.onErrorDropped(Operators.onOperatorError(e, this.actual.currentContext()), this.actual.currentContext());
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public T poll() {
            assert this.queueSubscription != null;
            final boolean d = this.done;
            T v;
            try {
                v = this.queueSubscription.poll();
            }
            catch (final Throwable pe) {
                if (this.parent.onErrorCall != null) {
                    try {
                        this.parent.onErrorCall.accept(pe);
                    }
                    catch (Throwable t) {
                        t = Operators.onOperatorError(null, pe, t, this.actual.currentContext());
                        throw Exceptions.propagate(t);
                    }
                }
                throw pe;
            }
            if (!this.valued && (v != null || d || this.sourceMode == 1)) {
                this.valued = true;
                if (this.parent.onSuccessCall != null) {
                    try {
                        this.parent.onSuccessCall.accept(v);
                    }
                    catch (final Throwable e) {
                        throw Exceptions.propagate(Operators.onOperatorError(this.s, e, v, this.actual.currentContext()));
                    }
                }
            }
            return v;
        }
        
        @Override
        public boolean isEmpty() {
            return this.queueSubscription == null || this.queueSubscription.isEmpty();
        }
        
        @Override
        public void clear() {
            assert this.queueSubscription != null;
            this.queueSubscription.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            int m;
            if (this.queueSubscription == null || this.parent.onAfterTerminateCall != null) {
                m = 0;
            }
            else if ((requestedMode & 0x4) != 0x0) {
                m = 0;
            }
            else {
                m = this.queueSubscription.requestFusion(requestedMode);
            }
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return (this.queueSubscription == null) ? 0 : this.queueSubscription.size();
        }
    }
}
