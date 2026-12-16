// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxSubscribeOnValue<T> extends Flux<T> implements Fuseable, Scannable
{
    final T value;
    final Scheduler scheduler;
    
    FluxSubscribeOnValue(@Nullable final T value, final Scheduler scheduler) {
        this.value = value;
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final T v = this.value;
        if (v == null) {
            final ScheduledEmpty parent = new ScheduledEmpty(actual);
            actual.onSubscribe(parent);
            try {
                parent.setFuture(this.scheduler.schedule(parent));
            }
            catch (final RejectedExecutionException ree) {
                if (parent.future != OperatorDisposables.DISPOSED) {
                    actual.onError(Operators.onRejectedExecution(ree, actual.currentContext()));
                }
            }
        }
        else {
            actual.onSubscribe(new ScheduledScalar<Object>(actual, v, this.scheduler));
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
    
    static final class ScheduledScalar<T> implements QueueSubscription<T>, InnerProducer<T>, Runnable
    {
        final CoreSubscriber<? super T> actual;
        final T value;
        final Scheduler scheduler;
        volatile int once;
        static final AtomicIntegerFieldUpdater<ScheduledScalar> ONCE;
        volatile Disposable future;
        static final AtomicReferenceFieldUpdater<ScheduledScalar, Disposable> FUTURE;
        static final Disposable FINISHED;
        int fusionState;
        static final int NO_VALUE = 1;
        static final int HAS_VALUE = 2;
        static final int COMPLETE = 3;
        
        ScheduledScalar(final CoreSubscriber<? super T> actual, final T value, final Scheduler scheduler) {
            this.actual = actual;
            this.value = value;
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
                return this.future == OperatorDisposables.DISPOSED;
            }
            if (key == Attr.TERMINATED) {
                return this.future == ScheduledScalar.FINISHED;
            }
            if (key == Attr.BUFFERED) {
                return 1;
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
        public void request(final long n) {
            if (Operators.validate(n) && ScheduledScalar.ONCE.compareAndSet(this, 0, 1)) {
                try {
                    final Disposable f = this.scheduler.schedule(this);
                    if (!ScheduledScalar.FUTURE.compareAndSet(this, null, f) && this.future != ScheduledScalar.FINISHED && this.future != OperatorDisposables.DISPOSED) {
                        f.dispose();
                    }
                }
                catch (final RejectedExecutionException ree) {
                    if (this.future != ScheduledScalar.FINISHED && this.future != OperatorDisposables.DISPOSED) {
                        this.actual.onError(Operators.onRejectedExecution(ree, this, null, this.value, this.actual.currentContext()));
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            ScheduledScalar.ONCE.lazySet(this, 1);
            Disposable f = this.future;
            if (f != OperatorDisposables.DISPOSED && this.future != ScheduledScalar.FINISHED) {
                f = ScheduledScalar.FUTURE.getAndSet(this, OperatorDisposables.DISPOSED);
                if (f != null && f != OperatorDisposables.DISPOSED && f != ScheduledScalar.FINISHED) {
                    f.dispose();
                }
            }
        }
        
        @Override
        public void run() {
            try {
                if (this.fusionState == 1) {
                    this.fusionState = 2;
                }
                this.actual.onNext(this.value);
                this.actual.onComplete();
            }
            finally {
                ScheduledScalar.FUTURE.lazySet(this, ScheduledScalar.FINISHED);
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.fusionState = 1;
                return 2;
            }
            return 0;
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
        public boolean isEmpty() {
            return this.fusionState != 2;
        }
        
        @Override
        public int size() {
            return this.isEmpty() ? 0 : 1;
        }
        
        @Override
        public void clear() {
            this.fusionState = 3;
        }
        
        static {
            ONCE = AtomicIntegerFieldUpdater.newUpdater(ScheduledScalar.class, "once");
            FUTURE = AtomicReferenceFieldUpdater.newUpdater(ScheduledScalar.class, Disposable.class, "future");
            FINISHED = Disposables.disposed();
        }
    }
    
    static final class ScheduledEmpty implements QueueSubscription<Void>, Runnable
    {
        final Subscriber<?> actual;
        volatile Disposable future;
        static final AtomicReferenceFieldUpdater<ScheduledEmpty, Disposable> FUTURE;
        static final Disposable FINISHED;
        
        ScheduledEmpty(final Subscriber<?> actual) {
            this.actual = actual;
        }
        
        @Override
        public void request(final long n) {
            Operators.validate(n);
        }
        
        @Override
        public void cancel() {
            Disposable f = this.future;
            if (f != OperatorDisposables.DISPOSED && f != ScheduledEmpty.FINISHED) {
                f = ScheduledEmpty.FUTURE.getAndSet(this, OperatorDisposables.DISPOSED);
                if (f != null && f != OperatorDisposables.DISPOSED && f != ScheduledEmpty.FINISHED) {
                    f.dispose();
                }
            }
        }
        
        @Override
        public void run() {
            try {
                this.actual.onComplete();
            }
            finally {
                ScheduledEmpty.FUTURE.lazySet(this, ScheduledEmpty.FINISHED);
            }
        }
        
        void setFuture(final Disposable f) {
            if (!ScheduledEmpty.FUTURE.compareAndSet(this, null, f)) {
                final Disposable a = this.future;
                if (a != ScheduledEmpty.FINISHED && a != OperatorDisposables.DISPOSED) {
                    f.dispose();
                }
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return requestedMode & 0x2;
        }
        
        @Nullable
        @Override
        public Void poll() {
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public void clear() {
        }
        
        static {
            FUTURE = AtomicReferenceFieldUpdater.newUpdater(ScheduledEmpty.class, Disposable.class, "future");
            FINISHED = Disposables.disposed();
        }
    }
}
