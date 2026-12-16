// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.BooleanSupplier;
import java.util.AbstractQueue;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxMaterialize<T> extends InternalFluxOperator<T, Signal<T>>
{
    FluxMaterialize(final Flux<T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super Signal<T>> actual) {
        return new MaterializeSubscriber<Object>((CoreSubscriber<? super Signal<? super T>>)actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MaterializeSubscriber<T> extends AbstractQueue<Signal<T>> implements InnerOperator<T, Signal<T>>, BooleanSupplier
    {
        final CoreSubscriber<? super Signal<T>> actual;
        final Context cachedContext;
        Signal<T> terminalSignal;
        volatile boolean cancelled;
        volatile long requested;
        static final AtomicLongFieldUpdater<MaterializeSubscriber> REQUESTED;
        long produced;
        Subscription s;
        static final Signal empty;
        
        MaterializeSubscriber(final CoreSubscriber<? super Signal<T>> subscriber) {
            this.actual = subscriber;
            this.cachedContext = this.actual.currentContext();
        }
        
        @Override
        public Context currentContext() {
            return this.cachedContext;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.terminalSignal != null;
            }
            if (key == Scannable.Attr.ERROR) {
                return (this.terminalSignal != null) ? this.terminalSignal.getThrowable() : null;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.getAsBoolean();
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public CoreSubscriber<? super Signal<T>> actual() {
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
        public void onNext(final T ev) {
            if (this.terminalSignal != null) {
                Operators.onNextDropped(ev, this.cachedContext);
                return;
            }
            ++this.produced;
            this.actual.onNext(Signal.next(ev, this.cachedContext));
        }
        
        @Override
        public void onError(final Throwable ev) {
            if (this.terminalSignal != null) {
                Operators.onErrorDropped(ev, this.cachedContext);
                return;
            }
            this.terminalSignal = Signal.error(ev, this.cachedContext);
            final long p = this.produced;
            if (p != 0L) {
                Operators.addCap(MaterializeSubscriber.REQUESTED, this, -p);
            }
            DrainUtils.postComplete(this.actual, this, MaterializeSubscriber.REQUESTED, this, this);
        }
        
        @Override
        public void onComplete() {
            if (this.terminalSignal != null) {
                return;
            }
            this.terminalSignal = Signal.complete(this.cachedContext);
            final long p = this.produced;
            if (p != 0L) {
                Operators.addCap(MaterializeSubscriber.REQUESTED, this, -p);
            }
            DrainUtils.postComplete(this.actual, this, MaterializeSubscriber.REQUESTED, this, this);
        }
        
        @Override
        public void request(final long n) {
            if (Operators.validate(n) && !DrainUtils.postCompleteRequest(n, this.actual, this, MaterializeSubscriber.REQUESTED, this, this)) {
                this.s.request(n);
            }
        }
        
        @Override
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.s.cancel();
        }
        
        @Override
        public boolean getAsBoolean() {
            return this.cancelled;
        }
        
        @Override
        public boolean offer(final Signal<T> e) {
            throw new UnsupportedOperationException();
        }
        
        @Nullable
        @Override
        public Signal<T> poll() {
            final Signal<T> v = this.terminalSignal;
            if (v != null && v != MaterializeSubscriber.empty) {
                this.terminalSignal = MaterializeSubscriber.empty;
                return v;
            }
            return null;
        }
        
        @Nullable
        @Override
        public Signal<T> peek() {
            return (MaterializeSubscriber.empty == this.terminalSignal) ? null : this.terminalSignal;
        }
        
        @Override
        public Iterator<Signal<T>> iterator() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int size() {
            return (this.terminalSignal != null && this.terminalSignal != MaterializeSubscriber.empty) ? 1 : 0;
        }
        
        @Override
        public String toString() {
            return "MaterializeSubscriber";
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(MaterializeSubscriber.class, "requested");
            empty = new ImmutableSignal(Context.empty(), SignalType.ON_NEXT, null, null, null);
        }
    }
}
