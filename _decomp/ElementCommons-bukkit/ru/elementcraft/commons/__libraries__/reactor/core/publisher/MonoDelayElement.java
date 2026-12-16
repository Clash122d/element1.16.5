// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Disposables;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class MonoDelayElement<T> extends InternalMonoOperator<T, T>
{
    final Scheduler timedScheduler;
    final long delay;
    final TimeUnit unit;
    
    MonoDelayElement(final Mono<? extends T> source, final long delay, final TimeUnit unit, final Scheduler timedScheduler) {
        super(source);
        this.delay = delay;
        this.unit = Objects.requireNonNull(unit, "unit");
        this.timedScheduler = Objects.requireNonNull(timedScheduler, "timedScheduler");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new DelayElementSubscriber<Object>(actual, this.timedScheduler, this.delay, this.unit);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.timedScheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class DelayElementSubscriber<T> implements InnerOperator<T, T>, Fuseable, QueueSubscription<T>, Runnable
    {
        static final Disposable CANCELLED;
        static final Disposable TERMINATED;
        final CoreSubscriber<? super T> actual;
        final long delay;
        final Scheduler scheduler;
        final TimeUnit unit;
        Subscription s;
        T value;
        boolean done;
        volatile Disposable task;
        static final AtomicReferenceFieldUpdater<DelayElementSubscriber, Disposable> TASK;
        
        DelayElementSubscriber(final CoreSubscriber<? super T> actual, final Scheduler scheduler, final long delay, final TimeUnit unit) {
            this.actual = actual;
            this.scheduler = scheduler;
            this.delay = delay;
            this.unit = unit;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED) {
                final Disposable task = this.task;
                return this.done && (task == DelayElementSubscriber.TERMINATED || (task == null && this.value == null));
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.task == DelayElementSubscriber.CANCELLED;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 0;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.scheduler;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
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
            this.done = true;
            this.value = t;
            try {
                Disposable currentTask = this.task;
                if (currentTask == DelayElementSubscriber.CANCELLED) {
                    this.value = null;
                    Operators.onDiscard(t, this.actual.currentContext());
                    return;
                }
                final Disposable nextTask = this.scheduler.schedule(this, this.delay, this.unit);
                do {
                    currentTask = this.task;
                    if (currentTask == DelayElementSubscriber.CANCELLED) {
                        nextTask.dispose();
                        Operators.onDiscard(t, this.actual.currentContext());
                        return;
                    }
                    if (currentTask == DelayElementSubscriber.TERMINATED) {
                        return;
                    }
                } while (!DelayElementSubscriber.TASK.compareAndSet(this, null, nextTask));
            }
            catch (final RejectedExecutionException ree) {
                this.value = null;
                Operators.onDiscard(t, this.actual.currentContext());
                this.actual.onError(Operators.onRejectedExecution(ree, this, null, t, this.actual.currentContext()));
            }
        }
        
        @Override
        public void run() {
            while (true) {
                final Disposable currentTask = this.task;
                if (currentTask == DelayElementSubscriber.CANCELLED) {
                    return;
                }
                if (DelayElementSubscriber.TASK.compareAndSet(this, currentTask, DelayElementSubscriber.TERMINATED)) {
                    final T value = this.value;
                    this.value = null;
                    this.actual.onNext(value);
                    this.actual.onComplete();
                }
            }
        }
        
        @Override
        public void cancel() {
            while (true) {
                final Disposable task = this.task;
                if (task == DelayElementSubscriber.CANCELLED || task == DelayElementSubscriber.TERMINATED) {
                    return;
                }
                if (!DelayElementSubscriber.TASK.compareAndSet(this, task, DelayElementSubscriber.CANCELLED)) {
                    continue;
                }
                if (task != null) {
                    task.dispose();
                    final T value = this.value;
                    this.value = null;
                    Operators.onDiscard(value, this.actual.currentContext());
                    return;
                }
                this.s.cancel();
            }
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        static {
            CANCELLED = Disposables.disposed();
            TERMINATED = Disposables.disposed();
            TASK = AtomicReferenceFieldUpdater.newUpdater(DelayElementSubscriber.class, Disposable.class, "task");
        }
    }
}
