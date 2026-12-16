// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

class SinkEmptyMulticast<T> extends Mono<T> implements InternalEmptySink<T>
{
    volatile Inner<T>[] subscribers;
    static final AtomicReferenceFieldUpdater<SinkEmptyMulticast, Inner[]> SUBSCRIBERS;
    static final Inner[] EMPTY;
    static final Inner[] TERMINATED_EMPTY;
    static final Inner[] TERMINATED_ERROR;
    static final int STATE_ADDED = 0;
    static final int STATE_ERROR = -1;
    static final int STATE_EMPTY = -2;
    @Nullable
    Throwable error;
    
    SinkEmptyMulticast() {
        SinkEmptyMulticast.SUBSCRIBERS.lazySet(this, SinkEmptyMulticast.EMPTY);
    }
    
    @Override
    public int currentSubscriberCount() {
        return this.subscribers.length;
    }
    
    @Override
    public Mono<T> asMono() {
        return this;
    }
    
    boolean isTerminated(final Inner<?>[] array) {
        return array == SinkEmptyMulticast.TERMINATED_EMPTY || array == SinkEmptyMulticast.TERMINATED_ERROR;
    }
    
    @Override
    public Sinks.EmitResult tryEmitEmpty() {
        Inner<T>[] array;
        do {
            array = this.subscribers;
            if (this.isTerminated(array)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        } while (!SinkEmptyMulticast.SUBSCRIBERS.compareAndSet(this, array, SinkEmptyMulticast.TERMINATED_EMPTY));
        for (final Inner<?> as : array) {
            as.complete();
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Sinks.EmitResult tryEmitError(final Throwable cause) {
        Objects.requireNonNull(cause, "onError cannot be null");
        Inner<T>[] prevSubscribers = this.subscribers;
        if (this.isTerminated(prevSubscribers)) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.error = cause;
        while (!SinkEmptyMulticast.SUBSCRIBERS.compareAndSet(this, prevSubscribers, SinkEmptyMulticast.TERMINATED_ERROR)) {
            prevSubscribers = this.subscribers;
            if (this.isTerminated(prevSubscribers)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        }
        for (final Inner<T> as : prevSubscribers) {
            as.error(cause);
        }
        return Sinks.EmitResult.OK;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.TERMINATED) {
            return this.isTerminated(this.subscribers);
        }
        if (key == Scannable.Attr.ERROR) {
            return (this.subscribers == SinkEmptyMulticast.TERMINATED_ERROR) ? this.error : null;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    @Override
    public Context currentContext() {
        return Operators.multiSubscribersContext(this.subscribers);
    }
    
    int add(final Inner<T> ps) {
        while (true) {
            final Inner<T>[] a = this.subscribers;
            if (a == SinkEmptyMulticast.TERMINATED_EMPTY) {
                return -2;
            }
            if (a == SinkEmptyMulticast.TERMINATED_ERROR) {
                return -1;
            }
            final int n = a.length;
            final Inner<T>[] b = new Inner[n + 1];
            System.arraycopy(a, 0, b, 0, n);
            b[n] = ps;
            if (SinkEmptyMulticast.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return 0;
            }
        }
    }
    
    void remove(final Inner<T> ps) {
        while (true) {
            final Inner<T>[] a = this.subscribers;
            final int n = a.length;
            if (n == 0) {
                return;
            }
            int j = -1;
            for (int i = 0; i < n; ++i) {
                if (a[i] == ps) {
                    j = i;
                    break;
                }
            }
            if (j < 0) {
                return;
            }
            Inner<T>[] b;
            if (n == 1) {
                b = SinkEmptyMulticast.EMPTY;
            }
            else {
                b = new Inner[n - 1];
                System.arraycopy(a, 0, b, 0, j);
                System.arraycopy(a, j + 1, b, j, n - j - 1);
            }
            if (SinkEmptyMulticast.SUBSCRIBERS.compareAndSet(this, a, b)) {
                return;
            }
        }
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        final Inner<T> as = new VoidInner<T>(wrapped, this);
        wrapped.onSubscribe(as);
        final int addedState = this.add(as);
        if (addedState == 0) {
            if (as.isCancelled()) {
                this.remove(as);
            }
        }
        else if (addedState == -1) {
            final Throwable ex = this.error;
            wrapped.onError(ex);
        }
        else {
            as.complete();
        }
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.of((Scannable[])this.subscribers);
    }
    
    static {
        SUBSCRIBERS = AtomicReferenceFieldUpdater.newUpdater(SinkEmptyMulticast.class, (Class<Inner[]>)Inner[].class, "subscribers");
        EMPTY = new Inner[0];
        TERMINATED_EMPTY = new Inner[0];
        TERMINATED_ERROR = new Inner[0];
    }
    
    static final class VoidInner<T> extends AtomicBoolean implements Inner<T>
    {
        final SinkEmptyMulticast<T> parent;
        final CoreSubscriber<? super T> actual;
        
        VoidInner(final CoreSubscriber<? super T> actual, final SinkEmptyMulticast<T> parent) {
            this.actual = actual;
            this.parent = parent;
        }
        
        @Override
        public void cancel() {
            if (this.getAndSet(true)) {
                return;
            }
            this.parent.remove(this);
        }
        
        @Override
        public boolean isCancelled() {
            return this.get();
        }
        
        @Override
        public void request(final long l) {
            Operators.validate(l);
        }
        
        @Override
        public void complete(final T value) {
        }
        
        @Override
        public void complete() {
            if (this.get()) {
                return;
            }
            this.actual.onComplete();
        }
        
        @Override
        public void error(final Throwable t) {
            if (this.get()) {
                Operators.onOperatorError(t, this.actual.currentContext());
                return;
            }
            this.actual.onError(t);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.get();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    interface Inner<T> extends InnerProducer<T>
    {
        void error(final Throwable p0);
        
        void complete(final T p0);
        
        void complete();
        
        boolean isCancelled();
    }
}
