// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class SinkManyBestEffort<T> extends Flux<T> implements InternalManySink<T>, Scannable, DirectInnerContainer<T>
{
    static final DirectInner[] EMPTY;
    static final DirectInner[] TERMINATED;
    final boolean allOrNothing;
    Throwable error;
    volatile DirectInner<T>[] subscribers;
    static final AtomicReferenceFieldUpdater<SinkManyBestEffort, DirectInner[]> SUBSCRIBERS;
    
    static final <T> SinkManyBestEffort<T> createBestEffort() {
        return new SinkManyBestEffort<T>(false);
    }
    
    static final <T> SinkManyBestEffort<T> createAllOrNothing() {
        return new SinkManyBestEffort<T>(true);
    }
    
    SinkManyBestEffort(final boolean allOrNothing) {
        this.allOrNothing = allOrNothing;
        SinkManyBestEffort.SUBSCRIBERS.lazySet(this, SinkManyBestEffort.EMPTY);
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED) {
            return this.subscribers == SinkManyBestEffort.TERMINATED;
        }
        if (key == Attr.ERROR) {
            return this.error;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public Sinks.EmitResult tryEmitNext(final T t) {
        Objects.requireNonNull(t, "tryEmitNext(null) is forbidden");
        final DirectInner<T>[] subs = this.subscribers;
        if (subs == SinkManyBestEffort.EMPTY) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        if (subs == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        final int expectedEmitted = subs.length;
        int cancelledCount = 0;
        if (this.allOrNothing) {
            long commonRequest = Long.MAX_VALUE;
            for (final DirectInner<T> sub : subs) {
                final long subRequest = sub.requested;
                if (sub.isCancelled()) {
                    ++cancelledCount;
                }
                else if (subRequest < commonRequest) {
                    commonRequest = subRequest;
                }
            }
            if (commonRequest == 0L) {
                return Sinks.EmitResult.FAIL_OVERFLOW;
            }
            if (cancelledCount == expectedEmitted) {
                return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
            }
        }
        int emittedCount = 0;
        cancelledCount = 0;
        for (final DirectInner<T> sub2 : subs) {
            if (sub2.isCancelled()) {
                ++cancelledCount;
            }
            else if (sub2.tryEmitNext(t)) {
                ++emittedCount;
            }
            else if (sub2.isCancelled()) {
                ++cancelledCount;
            }
        }
        if (cancelledCount == expectedEmitted) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        if (cancelledCount + emittedCount == expectedEmitted) {
            return Sinks.EmitResult.OK;
        }
        if (emittedCount > 0 && !this.allOrNothing) {
            return Sinks.EmitResult.OK;
        }
        return Sinks.EmitResult.FAIL_OVERFLOW;
    }
    
    @Override
    public Sinks.EmitResult tryEmitComplete() {
        final DirectInner<T>[] subs = SinkManyBestEffort.SUBSCRIBERS.getAndSet(this, SinkManyBestEffort.TERMINATED);
        if (subs == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        for (final DirectInner<?> s : subs) {
            s.emitComplete();
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable error) {
        Objects.requireNonNull(error, "tryEmitError(null) is forbidden");
        final DirectInner<T>[] subs = SinkManyBestEffort.SUBSCRIBERS.getAndSet(this, SinkManyBestEffort.TERMINATED);
        if (subs == SinkManyBestEffort.TERMINATED) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.error = error;
        for (final DirectInner<?> s : subs) {
            s.emitError(error);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.subscribers.length;
    }
    
    @Override
    public Flux<T> asFlux() {
        return this;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Objects.requireNonNull(actual, "subscribe(null) is forbidden");
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final DirectInner<T> p = new DirectInner<T>(wrapped, this);
        wrapped.onSubscribe(p);
        if (p.isCancelled()) {
            return;
        }
        if (this.add(p)) {
            if (p.isCancelled()) {
                this.remove(p);
            }
        }
        else {
            final Throwable e = this.error;
            if (e != null) {
                wrapped.onError(e);
            }
            else {
                wrapped.onComplete();
            }
        }
    }
    
    @Override
    public boolean add(final DirectInner<T> s) {
        DirectInner<T>[] a = this.subscribers;
        if (a == SinkManyBestEffort.TERMINATED) {
            return false;
        }
        while (true) {
            a = this.subscribers;
            if (a == SinkManyBestEffort.TERMINATED) {
                return false;
            }
            final int len = a.length;
            final DirectInner<T>[] b = new DirectInner[len + 1];
            System.arraycopy(a, 0, b, 0, len);
            b[len] = s;
            if (SinkManyBestEffort.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return true;
            }
        }
    }
    
    @Override
    public void remove(final DirectInner<T> s) {
        DirectInner<T>[] a = this.subscribers;
        if (a == SinkManyBestEffort.TERMINATED || a == SinkManyBestEffort.EMPTY) {
            return;
        }
        while (true) {
            a = this.subscribers;
            if (a == SinkManyBestEffort.TERMINATED || a == SinkManyBestEffort.EMPTY) {
                return;
            }
            final int len = a.length;
            int j = -1;
            for (int i = 0; i < len; ++i) {
                if (a[i] == s) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            DirectInner<T>[] b;
            if (len == 1) {
                b = SinkManyBestEffort.EMPTY;
            }
            else {
                b = new DirectInner[len - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, len - j - 1);
            }
            if (SinkManyBestEffort.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return;
            }
        }
    }
    
    static {
        EMPTY = new DirectInner[0];
        TERMINATED = new DirectInner[0];
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(SinkManyBestEffort.class, (Class<DirectInner[]>)DirectInner[].class, "subscribers");
    }
    
    static class DirectInner<T> extends AtomicBoolean implements InnerProducer<T>
    {
        final CoreSubscriber<? super T> actual;
        final DirectInnerContainer<T> parent;
        volatile long requested;
        static final AtomicLongFieldUpdater<DirectInner> REQUESTED;
        
        DirectInner(final CoreSubscriber<? super T> actual, final DirectInnerContainer<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(DirectInner.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }
        
        boolean isCancelled() {
            return this.get();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Attr key) {
            if (key == Attr.PARENT) {
                return this.parent;
            }
            if (key == Attr.CANCELLED) {
                return this.isCancelled();
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        boolean tryEmitNext(final T value) {
            if (this.requested == 0L) {
                return false;
            }
            if (this.isCancelled()) {
                return false;
            }
            this.actual.onNext(value);
            if (this.requested != Long.MAX_VALUE) {
                DirectInner.REQUESTED.decrementAndGet(this);
            }
            return true;
        }
        
        void directEmitNext(final T value) {
            if (this.requested != 0L) {
                this.actual.onNext(value);
                if (this.requested != Long.MAX_VALUE) {
                    DirectInner.REQUESTED.decrementAndGet(this);
                }
                return;
            }
            this.parent.remove(this);
            this.actual.onError(Exceptions.failWithOverflow("Can't deliver value due to lack of requests"));
        }
        
        void emitError(final Throwable e) {
            if (this.isCancelled()) {
                return;
            }
            this.actual.onError(e);
        }
        
        void emitComplete() {
            if (this.isCancelled()) {
                return;
            }
            this.actual.onComplete();
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(DirectInner.class, "requested");
        }
    }
}
