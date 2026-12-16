// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class FluxSubscribeOn<T> extends InternalFluxOperator<T, T>
{
    final Scheduler scheduler;
    final boolean requestOnSeparateThread;
    
    FluxSubscribeOn(final Flux<? extends T> source, final Scheduler scheduler, final boolean requestOnSeparateThread) {
        super(source);
        this.scheduler = Objects.requireNonNull(scheduler, "scheduler");
        this.requestOnSeparateThread = requestOnSeparateThread;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Scheduler.Worker worker = Objects.requireNonNull(this.scheduler.createWorker(), "The scheduler returned a null Function");
        final SubscribeOnSubscriber<T> parent = new SubscribeOnSubscriber<T>((CorePublisher<? extends T>)this.source, actual, worker, this.requestOnSeparateThread);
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
        final CorePublisher<? extends T> source;
        final Scheduler.Worker worker;
        final boolean requestOnSeparateThread;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Subscription> S;
        volatile long requested;
        static final AtomicLongFieldUpdater<SubscribeOnSubscriber> REQUESTED;
        volatile Thread thread;
        static final AtomicReferenceFieldUpdater<SubscribeOnSubscriber, Thread> THREAD;
        
        SubscribeOnSubscriber(final CorePublisher<? extends T> source, final CoreSubscriber<? super T> actual, final Scheduler.Worker worker, final boolean requestOnSeparateThread) {
            this.actual = actual;
            this.worker = worker;
            this.source = source;
            this.requestOnSeparateThread = requestOnSeparateThread;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(SubscribeOnSubscriber.S, this, s)) {
                final long r = SubscribeOnSubscriber.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    this.requestUpstream(r, s);
                }
            }
        }
        
        void requestUpstream(final long n, final Subscription s) {
            if (!this.requestOnSeparateThread || Thread.currentThread() == SubscribeOnSubscriber.THREAD.get(this)) {
                s.request(n);
            }
            else {
                try {
                    this.worker.schedule(() -> s.request(n));
                }
                catch (final RejectedExecutionException ree) {
                    if (!this.worker.isDisposed()) {
                        throw Operators.onRejectedExecution(ree, this, null, null, this.actual.currentContext());
                    }
                }
            }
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
            }
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
            this.worker.dispose();
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Subscription s = SubscribeOnSubscriber.S.get(this);
                if (s != null) {
                    this.requestUpstream(n, s);
                }
                else {
                    Operators.addCap(SubscribeOnSubscriber.REQUESTED, this, n);
                    s = SubscribeOnSubscriber.S.get(this);
                    if (s != null) {
                        final long r = SubscribeOnSubscriber.REQUESTED.getAndSet(this, 0L);
                        if (r != 0L) {
                            this.requestUpstream(r, s);
                        }
                    }
                }
            }
        }
        
        @Override
        public void run() {
            SubscribeOnSubscriber.THREAD.lazySet(this, Thread.currentThread());
            this.source.subscribe(this);
        }
        
        @Override
        public void cancel() {
            Subscription a = this.s;
            if (a != Operators.cancelledSubscription()) {
                a = SubscribeOnSubscriber.S.getAndSet(this, Operators.cancelledSubscription());
                if (a != null && a != Operators.cancelledSubscription()) {
                    a.cancel();
                }
            }
            this.worker.dispose();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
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
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Subscription.class, "s");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(SubscribeOnSubscriber.class, "requested");
            THREAD = AtomicReferenceFieldUpdater.newUpdater(SubscribeOnSubscriber.class, Thread.class, "thread");
        }
    }
}
