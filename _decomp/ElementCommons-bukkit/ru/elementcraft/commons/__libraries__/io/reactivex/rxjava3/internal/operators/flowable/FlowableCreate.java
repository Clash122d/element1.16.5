// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Cancellable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Emitter;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscLinkedArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimplePlainQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableEmitter;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.BackpressureStrategy;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableOnSubscribe;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableCreate<T> extends Flowable<T>
{
    final FlowableOnSubscribe<T> source;
    final BackpressureStrategy backpressure;
    
    public FlowableCreate(final FlowableOnSubscribe<T> source, final BackpressureStrategy backpressure) {
        this.source = source;
        this.backpressure = backpressure;
    }
    
    public void subscribeActual(final Subscriber<? super T> t) {
        BaseEmitter<T> emitter = null;
        switch (this.backpressure) {
            case MISSING: {
                emitter = new MissingEmitter<T>(t);
                break;
            }
            case ERROR: {
                emitter = new ErrorAsyncEmitter<T>(t);
                break;
            }
            case DROP: {
                emitter = new DropAsyncEmitter<T>(t);
                break;
            }
            case LATEST: {
                emitter = new LatestAsyncEmitter<T>(t);
                break;
            }
            default: {
                emitter = new BufferAsyncEmitter<T>(t, Flowable.bufferSize());
                break;
            }
        }
        t.onSubscribe(emitter);
        try {
            this.source.subscribe(emitter);
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            emitter.onError(ex);
        }
    }
    
    static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T>
    {
        private static final long serialVersionUID = 4883307006032401862L;
        final BaseEmitter<T> emitter;
        final AtomicThrowable errors;
        final SimplePlainQueue<T> queue;
        volatile boolean done;
        
        SerializedEmitter(final BaseEmitter<T> emitter) {
            this.emitter = emitter;
            this.errors = new AtomicThrowable();
            this.queue = new SpscLinkedArrayQueue<T>(16);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.emitter.isCancelled() || this.done) {
                return;
            }
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            if (this.get() == 0 && this.compareAndSet(0, 1)) {
                this.emitter.onNext(t);
                if (this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                final SimplePlainQueue<T> q = this.queue;
                synchronized (q) {
                    q.offer(t);
                }
                if (this.getAndIncrement() != 0) {
                    return;
                }
            }
            this.drainLoop();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.tryOnError(t)) {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public boolean tryOnError(Throwable t) {
            if (this.emitter.isCancelled() || this.done) {
                return false;
            }
            if (t == null) {
                t = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
            }
            if (this.errors.tryAddThrowable(t)) {
                this.done = true;
                this.drain();
                return true;
            }
            return false;
        }
        
        @Override
        public void onComplete() {
            if (this.emitter.isCancelled() || this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (this.getAndIncrement() == 0) {
                this.drainLoop();
            }
        }
        
        void drainLoop() {
            final BaseEmitter<T> e = this.emitter;
            final SimplePlainQueue<T> q = this.queue;
            final AtomicThrowable errors = this.errors;
            int missed = 1;
            while (!e.isCancelled()) {
                if (errors.get() != null) {
                    q.clear();
                    errors.tryTerminateConsumer(e);
                    return;
                }
                final boolean d = this.done;
                final T v = q.poll();
                final boolean empty = v == null;
                if (d && empty) {
                    e.onComplete();
                    return;
                }
                if (empty) {
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    e.onNext(v);
                }
            }
            q.clear();
        }
        
        @Override
        public void setDisposable(final Disposable d) {
            this.emitter.setDisposable(d);
        }
        
        @Override
        public void setCancellable(final Cancellable c) {
            this.emitter.setCancellable(c);
        }
        
        @Override
        public long requested() {
            return this.emitter.requested();
        }
        
        @Override
        public boolean isCancelled() {
            return this.emitter.isCancelled();
        }
        
        @Override
        public FlowableEmitter<T> serialize() {
            return this;
        }
        
        @Override
        public String toString() {
            return this.emitter.toString();
        }
    }
    
    abstract static class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription
    {
        private static final long serialVersionUID = 7326289992464377023L;
        final Subscriber<? super T> downstream;
        final SequentialDisposable serial;
        
        BaseEmitter(final Subscriber<? super T> downstream) {
            this.downstream = downstream;
            this.serial = new SequentialDisposable();
        }
        
        @Override
        public void onComplete() {
            this.completeDownstream();
        }
        
        protected void completeDownstream() {
            if (this.isCancelled()) {
                return;
            }
            try {
                this.downstream.onComplete();
            }
            finally {
                this.serial.dispose();
            }
        }
        
        @Override
        public final void onError(Throwable e) {
            if (e == null) {
                e = ExceptionHelper.createNullPointerException("onError called with a null Throwable.");
            }
            if (!this.signalError(e)) {
                RxJavaPlugins.onError(e);
            }
        }
        
        @Override
        public final boolean tryOnError(Throwable e) {
            if (e == null) {
                e = ExceptionHelper.createNullPointerException("tryOnError called with a null Throwable.");
            }
            return this.signalError(e);
        }
        
        public boolean signalError(final Throwable e) {
            return this.errorDownstream(e);
        }
        
        protected boolean errorDownstream(final Throwable e) {
            if (this.isCancelled()) {
                return false;
            }
            try {
                this.downstream.onError(e);
            }
            finally {
                this.serial.dispose();
            }
            return true;
        }
        
        @Override
        public final void cancel() {
            this.serial.dispose();
            this.onUnsubscribed();
        }
        
        void onUnsubscribed() {
        }
        
        @Override
        public final boolean isCancelled() {
            return this.serial.isDisposed();
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this, n);
                this.onRequested();
            }
        }
        
        void onRequested() {
        }
        
        @Override
        public final void setDisposable(final Disposable d) {
            this.serial.update(d);
        }
        
        @Override
        public final void setCancellable(final Cancellable c) {
            this.setDisposable(new CancellableDisposable(c));
        }
        
        @Override
        public final long requested() {
            return this.get();
        }
        
        @Override
        public final FlowableEmitter<T> serialize() {
            return new SerializedEmitter<T>(this);
        }
        
        @Override
        public String toString() {
            return String.format("%s{%s}", this.getClass().getSimpleName(), super.toString());
        }
    }
    
    static final class MissingEmitter<T> extends BaseEmitter<T>
    {
        private static final long serialVersionUID = 3776720187248809713L;
        
        MissingEmitter(final Subscriber<? super T> downstream) {
            super(downstream);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.isCancelled()) {
                return;
            }
            if (t != null) {
                this.downstream.onNext(t);
                long r;
                do {
                    r = this.get();
                } while (r != 0L && !this.compareAndSet(r, r - 1L));
                return;
            }
            this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
        }
    }
    
    abstract static class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T>
    {
        private static final long serialVersionUID = 4127754106204442833L;
        
        NoOverflowBaseAsyncEmitter(final Subscriber<? super T> downstream) {
            super(downstream);
        }
        
        @Override
        public final void onNext(final T t) {
            if (this.isCancelled()) {
                return;
            }
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            if (this.get() != 0L) {
                this.downstream.onNext(t);
                BackpressureHelper.produced(this, 1L);
            }
            else {
                this.onOverflow();
            }
        }
        
        abstract void onOverflow();
    }
    
    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T>
    {
        private static final long serialVersionUID = 8360058422307496563L;
        
        DropAsyncEmitter(final Subscriber<? super T> downstream) {
            super(downstream);
        }
        
        @Override
        void onOverflow() {
        }
    }
    
    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T>
    {
        private static final long serialVersionUID = 338953216916120960L;
        
        ErrorAsyncEmitter(final Subscriber<? super T> downstream) {
            super(downstream);
        }
        
        @Override
        void onOverflow() {
            this.onError(new MissingBackpressureException("create: Could not emit value due to lack of requests"));
        }
    }
    
    static final class BufferAsyncEmitter<T> extends BaseEmitter<T>
    {
        private static final long serialVersionUID = 2427151001689639875L;
        final SpscLinkedArrayQueue<T> queue;
        Throwable error;
        volatile boolean done;
        final AtomicInteger wip;
        
        BufferAsyncEmitter(final Subscriber<? super T> actual, final int capacityHint) {
            super(actual);
            this.queue = new SpscLinkedArrayQueue<T>(capacityHint);
            this.wip = new AtomicInteger();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done || this.isCancelled()) {
                return;
            }
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            this.queue.offer(t);
            this.drain();
        }
        
        @Override
        public boolean signalError(final Throwable e) {
            if (this.done || this.isCancelled()) {
                return false;
            }
            this.error = e;
            this.done = true;
            this.drain();
            return true;
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        void onRequested() {
            this.drain();
        }
        
        @Override
        void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        
        void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SpscLinkedArrayQueue<T> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.get(), e = 0L; e != r; ++e) {
                    if (this.isCancelled()) {
                        q.clear();
                        return;
                    }
                    final boolean d = this.done;
                    final T o = q.poll();
                    final boolean empty = o == null;
                    if (d && empty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.errorDownstream(ex);
                        }
                        else {
                            this.completeDownstream();
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(o);
                }
                if (e == r) {
                    if (this.isCancelled()) {
                        q.clear();
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty2 = q.isEmpty();
                    if (d && empty2) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            this.errorDownstream(ex2);
                        }
                        else {
                            this.completeDownstream();
                        }
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this, e);
                }
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
    
    static final class LatestAsyncEmitter<T> extends BaseEmitter<T>
    {
        private static final long serialVersionUID = 4023437720691792495L;
        final AtomicReference<T> queue;
        Throwable error;
        volatile boolean done;
        final AtomicInteger wip;
        
        LatestAsyncEmitter(final Subscriber<? super T> downstream) {
            super(downstream);
            this.queue = new AtomicReference<T>();
            this.wip = new AtomicInteger();
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done || this.isCancelled()) {
                return;
            }
            if (t == null) {
                this.onError(ExceptionHelper.createNullPointerException("onNext called with a null value."));
                return;
            }
            this.queue.set(t);
            this.drain();
        }
        
        @Override
        public boolean signalError(final Throwable e) {
            if (this.done || this.isCancelled()) {
                return false;
            }
            this.error = e;
            this.done = true;
            this.drain();
            return true;
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        @Override
        void onRequested() {
            this.drain();
        }
        
        @Override
        void onUnsubscribed() {
            if (this.wip.getAndIncrement() == 0) {
                this.queue.lazySet(null);
            }
        }
        
        void drain() {
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final AtomicReference<T> q = this.queue;
            while (true) {
                long r;
                long e;
                for (r = this.get(), e = 0L; e != r; ++e) {
                    if (this.isCancelled()) {
                        q.lazySet(null);
                        return;
                    }
                    final boolean d = this.done;
                    final T o = q.getAndSet(null);
                    final boolean empty = o == null;
                    if (d && empty) {
                        final Throwable ex = this.error;
                        if (ex != null) {
                            this.errorDownstream(ex);
                        }
                        else {
                            this.completeDownstream();
                        }
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(o);
                }
                if (e == r) {
                    if (this.isCancelled()) {
                        q.lazySet(null);
                        return;
                    }
                    final boolean d = this.done;
                    final boolean empty2 = q.get() == null;
                    if (d && empty2) {
                        final Throwable ex2 = this.error;
                        if (ex2 != null) {
                            this.errorDownstream(ex2);
                        }
                        else {
                            this.completeDownstream();
                        }
                        return;
                    }
                }
                if (e != 0L) {
                    BackpressureHelper.produced(this, e);
                }
                missed = this.wip.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
    }
}
