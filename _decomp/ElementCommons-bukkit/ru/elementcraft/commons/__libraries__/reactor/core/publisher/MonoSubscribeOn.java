// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class MonoSubscribeOn<T> extends InternalMonoOperator<T, T>
{
    final Scheduler scheduler;
    
    MonoSubscribeOn(final Mono<? extends T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Scheduler.Worker worker = this.scheduler.createWorker();
        final SubscribeOnSubscriber<T> parent = new SubscribeOnSubscriber<T>((Publisher<? extends T>)this.source, actual, worker);
        actual.onSubscribe(parent);
        try {
            worker.schedule(parent);
        }
        catch (final RejectedExecutionException ree) {
            if (parent.s != Operators.cancelledSubscription()) {
                actual.onError(Operators.onRejectedExecution(ree, parent, null, null, actual.currentContext()));
            }
        }
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_ON) {
            return this.scheduler;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class SubscribeOnSubscriber<T> implements InnerOperator<T, T>, Runnable
    {
        final CoreSubscriber<? super T> actual;
        final Publisher<? extends T> parent;
        final Scheduler.Worker worker;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Subscription> S;
        volatile long requested;
        static final AtomicLongFieldUpdater<SubscribeOnSubscriber> REQUESTED;
        volatile Thread thread;
        static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Thread> THREAD;
        
        SubscribeOnSubscriber(final Publisher<? extends T> parent, final CoreSubscriber<? super T> actual, final Scheduler.Worker worker) {
            this.actual = actual;
            this.parent = parent;
            this.worker = worker;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_ON) {
                return this.worker;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.ASYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void run() {
            SubscribeOnSubscriber.THREAD.lazySet(this, Thread.currentThread());
            this.parent.subscribe(this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(SubscribeOnSubscriber.S, this, s)) {
                final long r = SubscribeOnSubscriber.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    this.trySchedule(r, s);
                }
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            try {
                this.actual.onError(t);
            }
            finally {
                this.worker.dispose();
                SubscribeOnSubscriber.THREAD.lazySet(this, null);
            }
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
            this.worker.dispose();
            SubscribeOnSubscriber.THREAD.lazySet(this, null);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Subscription a = this.s;
                if (a != null) {
                    this.trySchedule(n, a);
                }
                else {
                    Operators.addCap(SubscribeOnSubscriber.REQUESTED, this, n);
                    a = this.s;
                    if (a != null) {
                        final long r = SubscribeOnSubscriber.REQUESTED.getAndSet(this, 0L);
                        if (r != 0L) {
                            this.trySchedule(n, a);
                        }
                    }
                }
            }
        }
        
        void trySchedule(final long n, final Subscription s) {
            if (Thread.currentThread() == SubscribeOnSubscriber.THREAD.get(this)) {
                s.request(n);
            }
            else {
                try {
                    this.worker.schedule(() -> s.request(n));
                }
                catch (final RejectedExecutionException ree) {
                    if (!this.worker.isDisposed()) {
                        this.actual.onError(Operators.onRejectedExecution(ree, this, null, null, this.actual.currentContext()));
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            Operators.terminate(SubscribeOnSubscriber.S, this);
            this.worker.dispose();
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Subscription.class, "s");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SubscribeOnSubscriber.class, "requested");
            THREAD = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Thread.class, "thread");
        }
    }
}
