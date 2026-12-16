// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Collection;

final class FluxBufferBoundary<T, U, C extends Collection<? super T>> extends InternalFluxOperator<T, C>
{
    final Publisher<U> other;
    final Supplier<C> bufferSupplier;
    
    FluxBufferBoundary(final Flux<? extends T> source, final Publisher<U> other, final Supplier<C> bufferSupplier) {
        super(source);
        this.other = (Publisher<U>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
        this.bufferSupplier = Objects.requireNonNull(bufferSupplier, "bufferSupplier");
    }
    
    @Override
    public int getPrefetch() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super C> actual) {
        final C buffer = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
        final BufferBoundaryMain<T, U, C> parent = new BufferBoundaryMain<T, U, C>((this.source instanceof FluxInterval) ? actual : Operators.serialize(actual), buffer, this.bufferSupplier);
        actual.onSubscribe(parent);
        this.other.subscribe(parent.other);
        return parent;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class BufferBoundaryMain<T, U, C extends Collection<? super T>> implements InnerOperator<T, C>
    {
        final Supplier<C> bufferSupplier;
        final CoreSubscriber<? super C> actual;
        final Context ctx;
        final BufferBoundaryOther<U> other;
        C buffer;
        volatile Subscription s;
        static final AtomicReferenceFieldUpdater<BufferBoundaryMain, Subscription> S;
        volatile long requested;
        static final AtomicLongFieldUpdater<BufferBoundaryMain> REQUESTED;
        
        BufferBoundaryMain(final CoreSubscriber<? super C> actual, final C buffer, final Supplier<C> bufferSupplier) {
            this.actual = actual;
            this.ctx = actual.currentContext();
            this.buffer = buffer;
            this.bufferSupplier = bufferSupplier;
            this.other = new BufferBoundaryOther<U>(this);
        }
        
        @Override
        public CoreSubscriber<? super C> actual() {
            return this.actual;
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
            if (key == Scannable.Attr.CAPACITY) {
                final C buffer = this.buffer;
                return (buffer != null) ? buffer.size() : 0;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n)) {
                Operators.addCap(BufferBoundaryMain.REQUESTED, this, n);
            }
        }
        
        @Override
        public void cancel() {
            Operators.terminate(BufferBoundaryMain.S, this);
            Operators.onDiscardMultiple(this.buffer, this.ctx);
            this.other.cancel();
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.setOnce(BufferBoundaryMain.S, this, s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            synchronized (this) {
                final C b = this.buffer;
                if (b != null) {
                    b.add(t);
                    return;
                }
            }
            Operators.onNextDropped(t, this.ctx);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (Operators.terminate(BufferBoundaryMain.S, this)) {
                final C b;
                synchronized (this) {
                    b = this.buffer;
                    this.buffer = null;
                }
                this.other.cancel();
                this.actual.onError(t);
                Operators.onDiscardMultiple(b, this.ctx);
                return;
            }
            Operators.onErrorDropped(t, this.ctx);
        }
        
        @Override
        public void onComplete() {
            if (Operators.terminate(BufferBoundaryMain.S, this)) {
                final C b;
                synchronized (this) {
                    b = this.buffer;
                    this.buffer = null;
                }
                this.other.cancel();
                if (!b.isEmpty()) {
                    if (this.emit(b)) {
                        this.actual.onComplete();
                    }
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
        
        void otherComplete() {
            final Subscription s = BufferBoundaryMain.S.getAndSet(this, Operators.cancelledSubscription());
            if (s != Operators.cancelledSubscription()) {
                final C b;
                synchronized (this) {
                    b = this.buffer;
                    this.buffer = null;
                }
                if (s != null) {
                    s.cancel();
                }
                if (b != null && !b.isEmpty()) {
                    if (this.emit(b)) {
                        this.actual.onComplete();
                    }
                }
                else {
                    this.actual.onComplete();
                }
            }
        }
        
        void otherError(final Throwable t) {
            final Subscription s = BufferBoundaryMain.S.getAndSet(this, Operators.cancelledSubscription());
            if (s != Operators.cancelledSubscription()) {
                final C b;
                synchronized (this) {
                    b = this.buffer;
                    this.buffer = null;
                }
                if (s != null) {
                    s.cancel();
                }
                this.actual.onError(t);
                Operators.onDiscardMultiple(b, this.ctx);
                return;
            }
            Operators.onErrorDropped(t, this.ctx);
        }
        
        void otherNext() {
            C c;
            try {
                c = Objects.requireNonNull(this.bufferSupplier.get(), "The bufferSupplier returned a null buffer");
            }
            catch (final Throwable e) {
                this.otherError(Operators.onOperatorError(this.other, e, this.ctx));
                return;
            }
            final C b;
            synchronized (this) {
                b = this.buffer;
                this.buffer = c;
            }
            if (b == null || b.isEmpty()) {
                return;
            }
            this.emit(b);
        }
        
        boolean emit(final C b) {
            final long r = this.requested;
            if (r != 0L) {
                this.actual.onNext(b);
                if (r != Long.MAX_VALUE) {
                    BufferBoundaryMain.REQUESTED.decrementAndGet(this);
                }
                return true;
            }
            this.actual.onError(Operators.onOperatorError(this, Exceptions.failWithOverflow(), b, this.ctx));
            Operators.onDiscardMultiple(b, this.ctx);
            return false;
        }
        
        static {
            S = AtomicReferenceFieldUpdater.newUpdater(BufferBoundaryMain.class, Subscription.class, "s");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(BufferBoundaryMain.class, "requested");
        }
    }
    
    static final class BufferBoundaryOther<U> extends Operators.DeferredSubscription implements InnerConsumer<U>
    {
        final BufferBoundaryMain<?, U, ?> main;
        
        BufferBoundaryOther(final BufferBoundaryMain<?, U, ?> main) {
            this.main = main;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.set(s)) {
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public Context currentContext() {
            return this.main.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.ACTUAL) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public void onNext(final U t) {
            this.main.otherNext();
        }
        
        @Override
        public void onError(final Throwable t) {
            this.main.otherError(t);
        }
        
        @Override
        public void onComplete() {
            this.main.otherComplete();
        }
    }
}
