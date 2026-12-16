// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoPublishMulticast<T, R> extends InternalMonoOperator<T, R> implements Fuseable
{
    final Function<? super Mono<T>, ? extends Mono<? extends R>> transform;
    
    MonoPublishMulticast(final Mono<? extends T> source, final Function<? super Mono<T>, ? extends Mono<? extends R>> transform) {
        super(source);
        this.transform = Objects.requireNonNull(transform, "transform");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        final MonoPublishMulticaster<T> multicast = new MonoPublishMulticaster<T>(actual.currentContext());
        final Mono<? extends R> out = Mono.fromDirect((Publisher<? extends R>)Objects.requireNonNull((Publisher<? extends I>)this.transform.apply((Object)Mono.fromDirect((Publisher<?>)multicast)), "The transform returned a null Mono"));
        if (out instanceof Fuseable) {
            out.subscribe(new FluxPublishMulticast.CancelFuseableMulticaster<Object>(actual, multicast));
        }
        else {
            out.subscribe(new FluxPublishMulticast.CancelMulticaster<Object>(actual, multicast));
        }
        return multicast;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoPublishMulticaster<T> extends Mono<T> implements InnerConsumer<T>, FluxPublishMulticast.PublishMulticasterParent
    {
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<MonoPublishMulticaster, Subscription> S;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MonoPublishMulticaster> WIP;
        volatile MonoPublishMulticast.PublishMulticastInner<T>[] subscribers;
        static final AtomicReferenceFieldUpdater<MonoPublishMulticaster, MonoPublishMulticast.PublishMulticastInner[]> SUBSCRIBERS;
        static final MonoPublishMulticast.PublishMulticastInner[] EMPTY;
        static final MonoPublishMulticast.PublishMulticastInner[] TERMINATED;
        volatile boolean done;
        @Nullable
        T value;
        Throwable error;
        volatile boolean connected;
        final Context context;
        
        MonoPublishMulticaster(final Context ctx) {
            MonoPublishMulticaster.SUBSCRIBERS.lazySet(this, MonoPublishMulticaster.EMPTY);
            this.context = ctx;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ERROR) {
                return this.error;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 1;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return (this.value != null) ? 1 : 0;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of((Scannable[])this.subscribers);
        }
        
        @Override
        public Context currentContext() {
            return this.context;
        }
        
        @Override
        public void subscribe(final CoreSubscriber<? super T> actual) {
            final MonoPublishMulticast.PublishMulticastInner<T> pcs = new MonoPublishMulticast.PublishMulticastInner<T>(this, actual);
            actual.onSubscribe(pcs);
            if (this.add(pcs)) {
                if (pcs.cancelled == 1) {
                    this.remove(pcs);
                    return;
                }
                this.drain();
            }
            else {
                final Throwable ex = this.error;
                if (ex != null) {
                    actual.onError(ex);
                }
                else {
                    actual.onComplete();
                }
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(MonoPublishMulticaster.S, this, s)) {
                this.connected = true;
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.context);
                return;
            }
            this.value = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.context);
                return;
            }
            this.error = t;
            this.done = true;
            this.drain();
        }
        
        @Override
        public void onComplete() {
            this.done = true;
            this.drain();
        }
        
        void drain() {
            if (MonoPublishMulticaster.WIP.getAndIncrement(this) != 0) {
                return;
            }
            int missed = 1;
            do {
                if (this.connected) {
                    if (this.s == Operators.cancelledSubscription()) {
                        this.value = null;
                        return;
                    }
                    final T v = this.value;
                    MonoPublishMulticast.PublishMulticastInner<T>[] a = this.subscribers;
                    int n = a.length;
                    if (n != 0) {
                        if (this.s == Operators.cancelledSubscription()) {
                            this.value = null;
                            return;
                        }
                        final MonoPublishMulticast.PublishMulticastInner<T>[] castedArray = a = MonoPublishMulticaster.SUBSCRIBERS.getAndSet(this, MonoPublishMulticaster.TERMINATED);
                        n = a.length;
                        final Throwable ex = this.error;
                        if (ex != null) {
                            for (int i = 0; i < n; ++i) {
                                a[i].actual.onError(ex);
                            }
                        }
                        else if (v == null) {
                            for (int i = 0; i < n; ++i) {
                                a[i].actual.onComplete();
                            }
                        }
                        else {
                            for (int i = 0; i < n; ++i) {
                                a[i].actual.onNext(v);
                                a[i].actual.onComplete();
                            }
                            this.value = null;
                        }
                        return;
                    }
                }
                missed = MonoPublishMulticaster.WIP.addAndGet(this, -missed);
            } while (missed != 0);
        }
        
        boolean add(final MonoPublishMulticast.PublishMulticastInner<T> s) {
            while (true) {
                final MonoPublishMulticast.PublishMulticastInner<T>[] a = this.subscribers;
                if (a == MonoPublishMulticaster.TERMINATED) {
                    return false;
                }
                final int n = a.length;
                final MonoPublishMulticast.PublishMulticastInner<T>[] b = new MonoPublishMulticast.PublishMulticastInner[n + 1];
                System.arraycopy(a, 0, b, 0, n);
                b[n] = s;
                if (MonoPublishMulticaster.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return true;
                }
            }
        }
        
        void remove(final MonoPublishMulticast.PublishMulticastInner<T> s) {
            while (true) {
                final MonoPublishMulticast.PublishMulticastInner<T>[] a = this.subscribers;
                if (a == MonoPublishMulticaster.TERMINATED || a == MonoPublishMulticaster.EMPTY) {
                    return;
                }
                final int n = a.length;
                int j = -1;
                for (int i = 0; i < n; ++i) {
                    if (a[i] == s) {
                        j = i;
                        break;
                    }
                }
                if (j < 0) {
                    return;
                }
                MonoPublishMulticast.PublishMulticastInner<T>[] b;
                if (n == 1) {
                    b = MonoPublishMulticaster.EMPTY;
                }
                else {
                    b = new MonoPublishMulticast.PublishMulticastInner[n - 1];
                    System.arraycopy(a, 0, b, 0, j);
                    System.arraycopy(a, j + 1, b, j, n - j - 1);
                }
                if (MonoPublishMulticaster.SUBSCRIBERS.compareAndSet(this, a, b)) {
                    return;
                }
            }
        }
        
        @Override
        public void terminate() {
            Operators.terminate(MonoPublishMulticaster.S, this);
            if (MonoPublishMulticaster.WIP.getAndIncrement(this) == 0 && this.connected) {
                this.value = null;
            }
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(MonoPublishMulticaster.class, Subscription.class, "s");
            WIP = AtomicIntegerFieldUpdater.newUpdater(MonoPublishMulticaster.class, "wip");
            SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(MonoPublishMulticaster.class, (Class<MonoPublishMulticast.PublishMulticastInner[]>)MonoPublishMulticast.PublishMulticastInner[].class, "subscribers");
            EMPTY = new MonoPublishMulticast.PublishMulticastInner[0];
            TERMINATED = new MonoPublishMulticast.PublishMulticastInner[0];
        }
    }
    
    static final class PublishMulticastInner<T> implements InnerProducer<T>
    {
        final MonoPublishMulticaster<T> parent;
        final CoreSubscriber<? super T> actual;
        volatile int cancelled;
        static final AtomicIntegerFieldUpdater<PublishMulticastInner> CANCELLED;
        
        PublishMulticastInner(final MonoPublishMulticaster<T> parent, final CoreSubscriber<? super T> actual) {
            this.parent = parent;
            this.actual = actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled == 1;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                this.parent.drain();
            }
        }
        
        @Override
        public void cancel() {
            if (PublishMulticastInner.CANCELLED.compareAndSet(this, 0, 1)) {
                this.parent.remove(this);
                this.parent.drain();
            }
        }
        
        static {
            CANCELLED = AtomicIntegerFieldUpdater.newUpdater(PublishMulticastInner.class, "cancelled");
        }
    }
}
