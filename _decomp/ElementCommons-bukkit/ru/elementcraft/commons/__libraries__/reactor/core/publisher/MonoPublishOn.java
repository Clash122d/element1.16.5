// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.RejectedExecutionException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.scheduler.Scheduler;

final class MonoPublishOn<T> extends InternalMonoOperator<T, T>
{
    final Scheduler scheduler;
    
    MonoPublishOn(final Mono<? extends T> source, final Scheduler scheduler) {
        super(source);
        this.scheduler = scheduler;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new PublishOnSubscriber<Object>(actual, this.scheduler);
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
    
    static final class PublishOnSubscriber<T> implements InnerOperator<T, T>, Runnable
    {
        final CoreSubscriber<? super T> actual;
        final Scheduler scheduler;
        Subscription s;
        volatile Disposable future;
        static final AtomicReferenceFieldUpdater<PublishOnSubscriber, Disposable> FUTURE;
        volatile T value;
        static final AtomicReferenceFieldUpdater<PublishOnSubscriber, Object> VALUE;
        volatile Throwable error;
        
        PublishOnSubscriber(final CoreSubscriber<? super T> actual, final Scheduler scheduler) {
            this.actual = actual;
            this.scheduler = scheduler;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.CANCELLED) {
                return this.future == OperatorDisposables.DISPOSED;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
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
            this.trySchedule(this, null, this.value = t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.trySchedule(null, this.error = t, null);
        }
        
        @Override
        public void onComplete() {
            if (this.value == null) {
                this.trySchedule(null, null, null);
            }
        }
        
        void trySchedule(@Nullable final Subscription subscription, @Nullable final Throwable suppressed, @Nullable final Object dataSignal) {
            if (this.future != null) {
                return;
            }
            try {
                this.future = this.scheduler.schedule(this);
            }
            catch (final RejectedExecutionException ree) {
                this.actual.onError(Operators.onRejectedExecution(ree, subscription, suppressed, dataSignal, this.actual.currentContext()));
            }
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            Disposable c = this.future;
            if (c != OperatorDisposables.DISPOSED) {
                c = PublishOnSubscriber.FUTURE.getAndSet(this, OperatorDisposables.DISPOSED);
                if (c != null && !OperatorDisposables.isDisposed(c)) {
                    c.dispose();
                }
                this.value = null;
            }
            this.s.cancel();
        }
        
        @Override
        public void run() {
            if (OperatorDisposables.isDisposed(this.future)) {
                return;
            }
            final T v = (T)PublishOnSubscriber.VALUE.getAndSet(this, null);
            if (v != null) {
                this.actual.onNext(v);
                this.actual.onComplete();
            }
            else {
                final Throwable e = this.error;
                if (e != null) {
                    this.actual.onError(e);
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
        
        static {
            FUTURE = AtomicReferenceFieldUpdater.newUpdater(PublishOnSubscriber.class, Disposable.class, "future");
            VALUE = AtomicReferenceFieldUpdater.newUpdater(PublishOnSubscriber.class, Object.class, "value");
        }
    }
}
