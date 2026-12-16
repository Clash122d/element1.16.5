// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.BackpressureHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.QueueOverflowException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SpscArrayQueue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.QueueSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.SimpleQueue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLong;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableFlattenIterable<T, R> extends AbstractFlowableWithUpstream<T, R>
{
    final Function<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    
    public FlowableFlattenIterable(final Flowable<T> source, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
        super(source);
        this.mapper = mapper;
        this.prefetch = prefetch;
    }
    
    public void subscribeActual(final Subscriber<? super R> s) {
        if (!(this.source instanceof Supplier)) {
            this.source.subscribe(new FlattenIterableSubscriber<Object, Object>(s, this.mapper, this.prefetch));
            return;
        }
        T v;
        try {
            v = ((Supplier)this.source).get();
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        if (v == null) {
            EmptySubscription.complete(s);
            return;
        }
        Iterator<? extends R> it;
        try {
            final Iterable<? extends R> iterable = (Iterable<? extends R>)this.mapper.apply(v);
            it = iterable.iterator();
        }
        catch (final Throwable ex2) {
            Exceptions.throwIfFatal(ex2);
            EmptySubscription.error(ex2, s);
            return;
        }
        FlowableFromIterable.subscribe((Subscriber<? super Object>)s, (Iterator<?>)it);
    }
    
    public static <T, R> Subscriber<T> subscribe(final Subscriber<? super R> downstream, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
        return new FlattenIterableSubscriber<T, Object>(downstream, mapper, prefetch);
    }
    
    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -3096000382929934955L;
        final Subscriber<? super R> downstream;
        final Function<? super T, ? extends Iterable<? extends R>> mapper;
        final int prefetch;
        final int limit;
        final AtomicLong requested;
        Subscription upstream;
        SimpleQueue<T> queue;
        volatile boolean done;
        volatile boolean cancelled;
        final AtomicReference<Throwable> error;
        Iterator<? extends R> current;
        int consumed;
        int fusionMode;
        
        FlattenIterableSubscriber(final Subscriber<? super R> actual, final Function<? super T, ? extends Iterable<? extends R>> mapper, final int prefetch) {
            this.downstream = actual;
            this.mapper = mapper;
            this.prefetch = prefetch;
            this.limit = prefetch - (prefetch >> 2);
            this.error = new AtomicReference<Throwable>();
            this.requested = new AtomicLong();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                if (s instanceof QueueSubscription) {
                    final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                    final int m = qs.requestFusion(3);
                    if (m == 1) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (m == 2) {
                        this.fusionMode = m;
                        this.queue = qs;
                        this.downstream.onSubscribe(this);
                        s.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue<T>(this.prefetch);
                this.downstream.onSubscribe(this);
                s.request(this.prefetch);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0 && !this.queue.offer(t)) {
                this.onError(new QueueOverflowException());
                return;
            }
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.done && ExceptionHelper.addThrowable(this.error, t)) {
                this.done = true;
                this.drain();
            }
            else {
                RxJavaPlugins.onError(t);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.drain();
        }
        
        @Override
        public void request(final long n) {
            if (SubscriptionHelper.validate(n)) {
                BackpressureHelper.add(this.requested, n);
                this.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (this.getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }
        
        void drain() {
            if (this.getAndIncrement() != 0) {
                return;
            }
            final Subscriber<? super R> a = this.downstream;
            final SimpleQueue<T> q = this.queue;
            final boolean replenish = this.fusionMode != 1;
            int missed = 1;
            Iterator<? extends R> it = this.current;
            while (true) {
                if (it == null) {
                    final boolean d = this.done;
                    T t;
                    try {
                        t = q.poll();
                    }
                    catch (Throwable ex) {
                        Exceptions.throwIfFatal(ex);
                        this.upstream.cancel();
                        ExceptionHelper.addThrowable(this.error, ex);
                        ex = ExceptionHelper.terminate(this.error);
                        this.current = null;
                        q.clear();
                        a.onError(ex);
                        return;
                    }
                    final boolean empty = t == null;
                    if (this.checkTerminated(d, empty, a, q)) {
                        return;
                    }
                    if (t != null) {
                        boolean b;
                        try {
                            final Iterable<? extends R> iterable = (Iterable<? extends R>)this.mapper.apply(t);
                            it = iterable.iterator();
                            b = it.hasNext();
                        }
                        catch (Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            this.upstream.cancel();
                            ExceptionHelper.addThrowable(this.error, ex2);
                            ex2 = ExceptionHelper.terminate(this.error);
                            a.onError(ex2);
                            return;
                        }
                        if (!b) {
                            it = null;
                            this.consumedOne(replenish);
                            continue;
                        }
                        this.current = it;
                    }
                }
                if (it != null) {
                    final long r = this.requested.get();
                    long e = 0L;
                    while (e != r) {
                        if (this.checkTerminated(this.done, false, a, q)) {
                            return;
                        }
                        R v;
                        try {
                            v = Objects.requireNonNull((R)it.next(), "The iterator returned a null value");
                        }
                        catch (Throwable ex2) {
                            Exceptions.throwIfFatal(ex2);
                            this.current = null;
                            this.upstream.cancel();
                            ExceptionHelper.addThrowable(this.error, ex2);
                            ex2 = ExceptionHelper.terminate(this.error);
                            a.onError(ex2);
                            return;
                        }
                        a.onNext(v);
                        if (this.checkTerminated(this.done, false, a, q)) {
                            return;
                        }
                        ++e;
                        boolean b2;
                        try {
                            b2 = it.hasNext();
                        }
                        catch (Throwable ex3) {
                            Exceptions.throwIfFatal(ex3);
                            this.current = null;
                            this.upstream.cancel();
                            ExceptionHelper.addThrowable(this.error, ex3);
                            ex3 = ExceptionHelper.terminate(this.error);
                            a.onError(ex3);
                            return;
                        }
                        if (!b2) {
                            this.consumedOne(replenish);
                            it = null;
                            this.current = null;
                            break;
                        }
                    }
                    if (e == r) {
                        final boolean d2 = this.done;
                        final boolean empty2 = q.isEmpty() && it == null;
                        if (this.checkTerminated(d2, empty2, a, q)) {
                            return;
                        }
                    }
                    if (e != 0L && r != Long.MAX_VALUE) {
                        this.requested.addAndGet(-e);
                    }
                    if (it == null) {
                        continue;
                    }
                }
                missed = this.addAndGet(-missed);
                if (missed == 0) {
                    return;
                }
            }
        }
        
        void consumedOne(final boolean enabled) {
            if (enabled) {
                final int c = this.consumed + 1;
                if (c == this.limit) {
                    this.consumed = 0;
                    this.upstream.request(c);
                }
                else {
                    this.consumed = c;
                }
            }
        }
        
        boolean checkTerminated(final boolean d, final boolean empty, final Subscriber<?> a, final SimpleQueue<?> q) {
            if (this.cancelled) {
                this.current = null;
                q.clear();
                return true;
            }
            if (d) {
                Throwable ex = this.error.get();
                if (ex != null) {
                    ex = ExceptionHelper.terminate(this.error);
                    this.current = null;
                    q.clear();
                    a.onError(ex);
                    return true;
                }
                if (empty) {
                    a.onComplete();
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void clear() {
            this.current = null;
            this.queue.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.current == null && this.queue.isEmpty();
        }
        
        @Nullable
        @Override
        public R poll() throws Throwable {
            Iterator<? extends R> it;
            for (it = this.current; it == null; it = null) {
                final T v = this.queue.poll();
                if (v == null) {
                    return null;
                }
                it = ((Iterable)this.mapper.apply(v)).iterator();
                if (it.hasNext()) {
                    this.current = it;
                    break;
                }
            }
            final R r = Objects.requireNonNull((R)it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.current = null;
            }
            return r;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if ((requestedMode & 0x1) != 0x0 && this.fusionMode == 1) {
                return 1;
            }
            return 0;
        }
    }
}
