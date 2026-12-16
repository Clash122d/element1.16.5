// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxSubscribeOnCallable<T> extends Flux<T> implements Fuseable, Scannable
{
    final Callable<? extends T> callable;
    final Scheduler scheduler;
    
    FluxSubscribeOnCallable(final Callable<? extends T> callable, final Scheduler scheduler) {
        this.callable = Objects.requireNonNull(callable, "callable");
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CallableSubscribeOnSubscription<T> parent = new CallableSubscribeOnSubscription<T>(actual, this.callable, this.scheduler);
        actual.onSubscribe(parent);
        try {
            final Disposable f = this.scheduler.schedule(parent);
            parent.setMainFuture(f);
        }
        catch (final RejectedExecutionException ree) {
            if (parent.state != 4) {
                actual.onError(Operators.onRejectedExecution(ree, actual.currentContext()));
            }
        }
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.ASYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static final class CallableSubscribeOnSubscription<T> implements QueueSubscription<T>, InnerProducer<T>, Runnable
    {
        final CoreSubscriber<? super T> actual;
        final Callable<? extends T> callable;
        final Scheduler scheduler;
        volatile int state;
        static final AtomicIntegerFieldUpdater<CallableSubscribeOnSubscription> STATE;
        T value;
        static final int NO_REQUEST_HAS_VALUE = 1;
        static final int HAS_REQUEST_NO_VALUE = 2;
        static final int HAS_REQUEST_HAS_VALUE = 3;
        static final int HAS_CANCELLED = 4;
        int fusionState;
        static final int NO_VALUE = 1;
        static final int HAS_VALUE = 2;
        static final int COMPLETE = 3;
        volatile Disposable mainFuture;
        static final AtomicReferenceFieldUpdater<CallableSubscribeOnSubscription, Disposable> MAIN_FUTURE;
        volatile Disposable requestFuture;
        static final AtomicReferenceFieldUpdater<CallableSubscribeOnSubscription, Disposable> REQUEST_FUTURE;
        
        CallableSubscribeOnSubscription(final CoreSubscriber<? super T> actual, final Callable<? extends T> callable, final Scheduler scheduler) {
            this.actual = actual;
            this.callable = callable;
            this.scheduler = scheduler;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.CANCELLED) {
                return this.state == 4;
            }
            if (key == Attr.BUFFERED) {
                return (this.value != null) ? 1 : 0;
            }
            if (key == Attr.RUN_ON) {
                return this.scheduler;
            }
            if (key == Attr.RUN_STYLE) {
                return Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void cancel() {
            this.state = 4;
            this.fusionState = 3;
            Disposable a = this.mainFuture;
            if (a != OperatorDisposables.DISPOSED) {
                a = CallableSubscribeOnSubscription.MAIN_FUTURE.getAndSet(this, OperatorDisposables.DISPOSED);
                if (a != null && a != OperatorDisposables.DISPOSED) {
                    a.dispose();
                }
            }
            a = this.requestFuture;
            if (a != OperatorDisposables.DISPOSED) {
                a = CallableSubscribeOnSubscription.REQUEST_FUTURE.getAndSet(this, OperatorDisposables.DISPOSED);
                if (a != null && a != OperatorDisposables.DISPOSED) {
                    a.dispose();
                }
            }
        }
        
        @Override
        public void clear() {
            this.value = null;
            this.fusionState = 3;
        }
        
        @Override
        public boolean isEmpty() {
            return this.fusionState == 3;
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.fusionState == 2) {
                this.fusionState = 3;
                return this.value;
            }
            return null;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0 && (requestedMode & 0x4) == 0x0) {
                this.fusionState = 1;
                return 2;
            }
            return 0;
        }
        
        @Override
        public int size() {
            return this.isEmpty() ? 0 : 1;
        }
        
        void setMainFuture(final Disposable c) {
            while (true) {
                final Disposable a = this.mainFuture;
                if (a == OperatorDisposables.DISPOSED) {
                    c.dispose();
                    return;
                }
                if (CallableSubscribeOnSubscription.MAIN_FUTURE.compareAndSet(this, a, c)) {
                    return;
                }
            }
        }
        
        void setRequestFuture(final Disposable c) {
            while (true) {
                final Disposable a = this.requestFuture;
                if (a == OperatorDisposables.DISPOSED) {
                    c.dispose();
                    return;
                }
                if (CallableSubscribeOnSubscription.REQUEST_FUTURE.compareAndSet(this, a, c)) {
                    return;
                }
            }
        }
        
        @Override
        public void run() {
            T v;
            try {
                v = (T)this.callable.call();
            }
            catch (final Throwable ex) {
                this.actual.onError(Operators.onOperatorError(this, ex, this.actual.currentContext()));
                return;
            }
            if (v == null) {
                this.fusionState = 3;
                this.actual.onComplete();
                return;
            }
            while (true) {
                final int s = this.state;
                if (s == 4 || s == 3 || s == 1) {
                    return;
                }
                if (s == 2) {
                    if (this.fusionState == 1) {
                        this.value = v;
                        this.fusionState = 2;
                    }
                    this.actual.onNext(v);
                    if (this.state != 4) {
                        this.actual.onComplete();
                    }
                    return;
                }
                this.value = v;
                if (CallableSubscribeOnSubscription.STATE.compareAndSet(this, s, 1)) {
                    return;
                }
            }
        }
        
        @Override
        public void request(final long n) {
            if (!Operators.validate(n)) {
                return;
            }
            while (true) {
                final int s = this.state;
                if (s == 4 || s == 2 || s == 3) {
                    return;
                }
                if (s == 1) {
                    if (CallableSubscribeOnSubscription.STATE.compareAndSet(this, s, 3)) {
                        try {
                            final Disposable f = this.scheduler.schedule(this::emitValue);
                            this.setRequestFuture(f);
                        }
                        catch (final RejectedExecutionException ree) {
                            this.actual.onError(Operators.onRejectedExecution(ree, this.actual.currentContext()));
                        }
                    }
                    return;
                }
                if (CallableSubscribeOnSubscription.STATE.compareAndSet(this, s, 2)) {
                    return;
                }
            }
        }
        
        void emitValue() {
            if (this.fusionState == 1) {
                this.fusionState = 2;
            }
            final T v = this.value;
            this.clear();
            if (v != null) {
                this.actual.onNext(v);
            }
            if (this.state != 4) {
                this.actual.onComplete();
            }
        }
        
        static {
            STATE = AtomicIntegerFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, "state");
            MAIN_FUTURE = AtomicReferenceFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, Disposable.class, "mainFuture");
            REQUEST_FUTURE = AtomicReferenceFieldUpdater.newUpdater(CallableSubscribeOnSubscription.class, Disposable.class, "requestFuture");
        }
    }
}
