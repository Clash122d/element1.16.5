// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Scheduler;

public final class FlowableObserveOn<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Scheduler scheduler;
    final boolean delayError;
    final int prefetch;
    
    public FlowableObserveOn(final Flowable<T> source, final Scheduler scheduler, final boolean delayError, final int prefetch) {
        super(source);
        this.scheduler = scheduler;
        this.delayError = delayError;
        this.prefetch = prefetch;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final Scheduler.Worker worker = this.scheduler.createWorker();
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe(new ObserveOnConditionalSubscriber<Object>((ConditionalSubscriber)s, worker, this.delayError, this.prefetch));
        }
        else {
            this.source.subscribe(new ObserveOnSubscriber<Object>((Subscriber<? super T>)s, worker, this.delayError, this.prefetch));
        }
    }
    
    abstract static class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>, Runnable
    {
        private static final long serialVersionUID = -8241002408341274697L;
        final Scheduler.Worker worker;
        final boolean delayError;
        final int prefetch;
        final int limit;
        final AtomicLong requested;
        Subscription upstream;
        SimpleQueue<T> queue;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        int sourceMode;
        long produced;
        boolean outputFused;
        
        BaseObserveOnSubscriber(final Scheduler.Worker worker, final boolean delayError, final int prefetch) {
            this.worker = worker;
            this.delayError = delayError;
            this.prefetch = prefetch;
            this.requested = new AtomicLong();
            this.limit = prefetch - (prefetch >> 2);
        }
        
        @Override
        public final void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                this.trySchedule();
                return;
            }
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                this.error = new QueueOverflowException();
                this.done = true;
            }
            this.trySchedule();
        }
        
        @Override
        public final void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.error = t;
            this.done = true;
            this.trySchedule();
        }
        
        @Override
        public final void onComplete() {
            if (!this.done) {
                this.done = true;
                this.trySchedule();
            }
        }
        
        @Override
        public final void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.trySchedule();
            }
        }
        
        @Override
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (!this.outputFused && this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        
        final void trySchedule() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            this.worker.schedule(this);
        }
        
        @Override
        public final void run() {
            if (this.outputFused) {
                this.runBackfused();
            }
            else if (this.sourceMode == 1) {
                this.runSync();
            }
            else {
                this.runAsync();
            }
        }
        
        abstract void runBackfused();
        
        abstract void runSync();
        
        abstract void runAsync();
        
        final boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a) {
            if (this.cancelled) {
                this.clear();
                return true;
            }
            if (d) {
                if (this.delayError) {
                    if (empty) {
                        this.cancelled = true;
                        final Throwable e = this.error;
                        if (e != null) {
                            a.onError(e);
                        }
                        else {
                            a.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                }
                else {
                    final Throwable e = this.error;
                    if (e != null) {
                        this.cancelled = true;
                        this.clear();
                        a.onError(e);
                        this.worker.dispose();
                        return true;
                    }
                    if (empty) {
                        this.cancelled = true;
                        a.onComplete();
                        this.worker.dispose();
                        return true;
                    }
                }
            }
            return false;
        }
        
        @Override
        public final int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x2) != 0x0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }
        
        @Override
        public final void clear() {
            this.queue.clear();
        }
        
        @Override
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }
    
    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T>
    {
        private static final long serialVersionUID = -4547113800637756442L;
        final Subscriber<? super T> downstream;
        
        ObserveOnSubscriber(final Subscriber<? super T> actual, final Scheduler.Worker worker, final boolean delayError, final int prefetch) {
            super(worker, delayError, prefetch);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                        this.downstream.onSubscribe(this);
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = (SimpleQueue<T>)new SpscArrayQueue<Object>(this.prefetch);
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        void runSync() {
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SimpleQueue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                for (long r = this.requested.get(); e != r; ++e) {
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelled = true;
                        this.upstream.cancel();
                        a.onError(ex);
                        this.worker.dispose();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (v == null) {
                        this.cancelled = true;
                        a.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    a.onNext(v);
                }
                if (this.cancelled) {
                    return;
                }
                if (q.isEmpty()) {
                    this.cancelled = true;
                    a.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = e;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        void runAsync() {
            int missed = 1;
            final Subscriber<? super T> a = this.downstream;
            final SimpleQueue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                long r = this.requested.get();
                while (e != r) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelled = true;
                        this.upstream.cancel();
                        q.clear();
                        a.onError(ex);
                        this.worker.dispose();
                        return;
                    }
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    a.onNext(v);
                    ++e;
                    if (e != this.limit) {
                        continue;
                    }
                    if (r != Long.MAX_VALUE) {
                        r = this.requested.addAndGet(-e);
                    }
                    this.upstream.request(e);
                    e = 0L;
                }
                if (e == r && this.checkTerminated(this.done, q.isEmpty(), a)) {
                    return;
                }
                final int w = this.get();
                if (missed == w) {
                    this.produced = e;
                    missed = this.addAndGet(-missed);
                    if (missed == 0) {
                        return;
                    }
                    continue;
                }
                else {
                    missed = w;
                }
            }
        }
        
        @Override
        void runBackfused() {
            int missed = 1;
            while (!this.cancelled) {
                final boolean d = this.done;
                this.downstream.onNext(null);
                if (d) {
                    this.cancelled = true;
                    final Throwable e = this.error;
                    if (e != null) {
                        this.downstream.onError(e);
                    }
                    else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = this.queue.poll();
            if (v != null && this.sourceMode != 1) {
                final long p = this.produced + 1L;
                if (p == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(p);
                }
                else {
                    this.produced = p;
                }
            }
            return v;
        }
    }
    
    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T>
    {
        private static final long serialVersionUID = 644624475404284533L;
        final ConditionalSubscriber<? super T> downstream;
        long consumed;
        
        ObserveOnConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Scheduler.Worker worker, final boolean delayError, final int prefetch) {
            super(worker, delayError, prefetch);
            this.downstream = actual;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> f = (QueueSubscription<T>)s;
                    final int m = f.requestFusion(7);
                    if (m == 1) {
                        this.sourceMode = 1;
                        this.queue = f;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.sourceMode = 2;
                        this.queue = f;
                        this.downstream.onSubscribe(this);
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = (SimpleQueue<T>)new SpscArrayQueue<Object>(this.prefetch);
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        void runSync() {
            int missed = 1;
            final ConditionalSubscriber<? super T> a = this.downstream;
            final SimpleQueue<T> q = this.queue;
            long e = this.produced;
            while (true) {
                final long r = this.requested.get();
                while (e != r) {
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelled = true;
                        this.upstream.cancel();
                        a.onError(ex);
                        this.worker.dispose();
                        return;
                    }
                    if (this.cancelled) {
                        return;
                    }
                    if (v == null) {
                        this.cancelled = true;
                        a.onComplete();
                        this.worker.dispose();
                        return;
                    }
                    if (!a.tryOnNext(v)) {
                        continue;
                    }
                    ++e;
                }
                if (this.cancelled) {
                    return;
                }
                if (q.isEmpty()) {
                    this.cancelled = true;
                    a.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = e;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        void runAsync() {
            int missed = 1;
            final ConditionalSubscriber<? super T> a = this.downstream;
            final SimpleQueue<T> q = this.queue;
            long emitted = this.produced;
            long polled = this.consumed;
            while (true) {
                final long r = this.requested.get();
                while (emitted != r) {
                    final boolean d = this.done;
                    T v;
                    try {
                        v = q.poll();
                    }
                    catch (final Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.cancelled = true;
                        this.upstream.cancel();
                        q.clear();
                        a.onError(ex);
                        this.worker.dispose();
                        return;
                    }
                    final boolean empty = v == null;
                    if (this.checkTerminated(d, empty, a)) {
                        return;
                    }
                    if (empty) {
                        break;
                    }
                    if (a.tryOnNext(v)) {
                        ++emitted;
                    }
                    ++polled;
                    if (polled != this.limit) {
                        continue;
                    }
                    this.upstream.request(polled);
                    polled = 0L;
                }
                if (emitted == r && this.checkTerminated(this.done, q.isEmpty(), a)) {
                    return;
                }
                this.produced = emitted;
                this.consumed = polled;
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Override
        void runBackfused() {
            int missed = 1;
            while (!this.cancelled) {
                final boolean d = this.done;
                this.downstream.onNext(null);
                if (d) {
                    this.cancelled = true;
                    final Throwable e = this.error;
                    if (e != null) {
                        this.downstream.onError(e);
                    }
                    else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        @Nullable
        @Override
        public T poll() throws Throwable {
            final T v = this.queue.poll();
            if (v != null && this.sourceMode != 1) {
                final long p = this.consumed + 1L;
                if (p == this.limit) {
                    this.consumed = 0L;
                    this.upstream.request(p);
                }
                else {
                    this.consumed = p;
                }
            }
            return v;
        }
    }
}
