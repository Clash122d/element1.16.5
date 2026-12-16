// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxConcatArray<T> extends Flux<T> implements SourceProducer<T>
{
    static final Object WORKING;
    static final Object DONE;
    final Publisher<? extends T>[] array;
    final boolean delayError;
    
    @SafeVarargs
    FluxConcatArray(final boolean delayError, final Publisher<? extends T>... array) {
        this.array = Objects.requireNonNull(array, "array");
        this.delayError = delayError;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Publisher<? extends T>[] a = this.array;
        if (a.length == 0) {
            Operators.complete(actual);
            return;
        }
        if (a.length == 1) {
            Publisher<? extends T> p = a[0];
            if (p == null) {
                Operators.error(actual, new NullPointerException("The single source Publisher is null"));
            }
            else {
                p = Operators.toFluxOrMono(p);
                p.subscribe(actual);
            }
            return;
        }
        if (this.delayError) {
            final ConcatArrayDelayErrorSubscriber<T> parent = new ConcatArrayDelayErrorSubscriber<T>(actual, a);
            parent.onComplete();
            return;
        }
        final ConcatArraySubscriber<T> parent2 = new ConcatArraySubscriber<T>(actual, a);
        parent2.onComplete();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.DELAY_ERROR) {
            return this.delayError;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    FluxConcatArray<T> concatAdditionalSourceLast(final Publisher<? extends T> source) {
        final int n = this.array.length;
        final Publisher<? extends T>[] newArray = new Publisher[n + 1];
        System.arraycopy(this.array, 0, newArray, 0, n);
        newArray[n] = source;
        return new FluxConcatArray<T>(this.delayError, newArray);
    }
    
     <V> FluxConcatArray<V> concatAdditionalIgnoredLast(final Publisher<? extends V> source) {
        final int n = this.array.length;
        final Publisher<? extends V>[] newArray = new Publisher[n + 1];
        System.arraycopy(this.array, 0, newArray, 0, n);
        newArray[n - 1] = Mono.ignoreElements(newArray[n - 1]);
        newArray[n] = source;
        return new FluxConcatArray<V>(this.delayError, newArray);
    }
    
    FluxConcatArray<T> concatAdditionalSourceFirst(final Publisher<? extends T> source) {
        final int n = this.array.length;
        final Publisher<? extends T>[] newArray = new Publisher[n + 1];
        System.arraycopy(this.array, 0, newArray, 1, n);
        newArray[0] = source;
        return new FluxConcatArray<T>(this.delayError, newArray);
    }
    
    static <T> long activateAndGetRequested(final AtomicLongFieldUpdater<T> updater, final T instance) {
        long deactivatedRequested;
        long actualRequested;
        do {
            deactivatedRequested = updater.get(instance);
            actualRequested = (deactivatedRequested & Long.MAX_VALUE);
        } while (!updater.compareAndSet(instance, deactivatedRequested, actualRequested));
        return actualRequested;
    }
    
    static <T> void deactivateAndProduce(final long produced, final AtomicLongFieldUpdater<T> updater, final T instance) {
        long actualRequested;
        long deactivatedRequested;
        do {
            actualRequested = updater.get(instance);
            deactivatedRequested = ((actualRequested == Long.MAX_VALUE) ? -1L : (actualRequested - produced | Long.MIN_VALUE));
        } while (!updater.compareAndSet(instance, actualRequested, deactivatedRequested));
    }
    
    @Nullable
    static <T extends SubscriptionAware> Subscription addCapAndGetSubscription(final long n, final AtomicLongFieldUpdater<T> updater, final T instance) {
        while (true) {
            final long state = updater.get(instance);
            final Subscription s = instance.upstream();
            final long actualRequested = state & Long.MAX_VALUE;
            final long status = state & Long.MIN_VALUE;
            if (actualRequested == Long.MAX_VALUE) {
                return (status == Long.MIN_VALUE) ? null : s;
            }
            if (updater.compareAndSet(instance, state, Operators.addCap(actualRequested, n) | status)) {
                return (status == Long.MIN_VALUE) ? null : s;
            }
        }
    }
    
    static {
        WORKING = new Object();
        DONE = new Object();
    }
    
    static final class ConcatArraySubscriber<T> extends ThreadLocal<Object> implements InnerOperator<T, T>, SubscriptionAware
    {
        final CoreSubscriber<? super T> actual;
        final Publisher<? extends T>[] sources;
        int index;
        long produced;
        Subscription s;
        volatile long requested;
        static final AtomicLongFieldUpdater<ConcatArraySubscriber> REQUESTED;
        volatile boolean cancelled;
        
        ConcatArraySubscriber(final CoreSubscriber<? super T> actual, final Publisher<? extends T>[] sources) {
            this.actual = actual;
            this.sources = sources;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.cancelled) {
                this.remove();
                s.cancel();
                return;
            }
            final Subscription previousSubscription = this.s;
            this.s = s;
            if (previousSubscription == null) {
                this.actual.onSubscribe(this);
                return;
            }
            final long actualRequested = FluxConcatArray.activateAndGetRequested(ConcatArraySubscriber.REQUESTED, this);
            if (actualRequested > 0L) {
                s.request(actualRequested);
            }
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.remove();
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.get() == FluxConcatArray.WORKING) {
                this.set(FluxConcatArray.DONE);
                return;
            }
            final Publisher<? extends T>[] a = this.sources;
            while (true) {
                this.set(FluxConcatArray.WORKING);
                int i = this.index;
                if (i == a.length) {
                    this.remove();
                    if (this.cancelled) {
                        return;
                    }
                    this.actual.onComplete();
                }
                else {
                    Publisher<? extends T> p = a[i];
                    if (p == null) {
                        this.remove();
                        if (this.cancelled) {
                            return;
                        }
                        this.actual.onError(new NullPointerException("Source Publisher at index " + i + " is null"));
                    }
                    else {
                        final long c = this.produced;
                        if (c != 0L) {
                            this.produced = 0L;
                            FluxConcatArray.deactivateAndProduce(c, ConcatArraySubscriber.REQUESTED, this);
                        }
                        this.index = ++i;
                        if (this.cancelled) {
                            return;
                        }
                        p = Operators.toFluxOrMono(p);
                        p.subscribe(this);
                        final Object state = this.get();
                        if (state != FluxConcatArray.DONE) {
                            this.remove();
                            return;
                        }
                        continue;
                    }
                }
            }
        }
        
        @Override
        public void request(final long n) {
            final Subscription subscription = FluxConcatArray.addCapAndGetSubscription(n, ConcatArraySubscriber.REQUESTED, this);
            if (subscription == null) {
                return;
            }
            subscription.request(n);
        }
        
        @Override
        public void cancel() {
            this.remove();
            this.cancelled = true;
            if ((this.requested & Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.s.cancel();
            }
        }
        
        @Override
        public Subscription upstream() {
            return this.s;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ConcatArraySubscriber.class, "requested");
        }
    }
    
    static final class ConcatArrayDelayErrorSubscriber<T> extends ThreadLocal<Object> implements InnerOperator<T, T>, SubscriptionAware
    {
        final CoreSubscriber<? super T> actual;
        final Publisher<? extends T>[] sources;
        int index;
        long produced;
        Subscription s;
        volatile long requested;
        static final AtomicLongFieldUpdater<ConcatArrayDelayErrorSubscriber> REQUESTED;
        volatile Throwable error;
        static final AtomicReferenceFieldUpdater<ConcatArrayDelayErrorSubscriber, Throwable> ERROR;
        volatile boolean cancelled;
        
        ConcatArrayDelayErrorSubscriber(final CoreSubscriber<? super T> actual, final Publisher<? extends T>[] sources) {
            this.actual = actual;
            this.sources = sources;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (this.cancelled) {
                this.remove();
                s.cancel();
                return;
            }
            final Subscription previousSubscription = this.s;
            this.s = s;
            if (previousSubscription == null) {
                this.actual.onSubscribe(this);
                return;
            }
            final long actualRequested = FluxConcatArray.activateAndGetRequested(ConcatArrayDelayErrorSubscriber.REQUESTED, this);
            if (actualRequested > 0L) {
                s.request(actualRequested);
            }
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!Exceptions.addThrowable(ConcatArrayDelayErrorSubscriber.ERROR, this, t)) {
                this.remove();
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.onComplete();
        }
        
        @Override
        public void onComplete() {
            if (this.get() == FluxConcatArray.WORKING) {
                this.set(FluxConcatArray.DONE);
                return;
            }
            final Publisher<? extends T>[] a = this.sources;
            while (true) {
                this.set(FluxConcatArray.WORKING);
                int i = this.index;
                if (i == a.length) {
                    this.remove();
                    final Throwable e = Exceptions.terminate(ConcatArrayDelayErrorSubscriber.ERROR, this);
                    if (e == Exceptions.TERMINATED) {
                        return;
                    }
                    if (e != null) {
                        this.actual.onError(e);
                    }
                    else {
                        this.actual.onComplete();
                    }
                }
                else {
                    Publisher<? extends T> p = a[i];
                    if (p == null) {
                        this.remove();
                        if (this.cancelled) {
                            return;
                        }
                        final NullPointerException npe = new NullPointerException("Source Publisher at index " + i + " is null");
                        if (!Exceptions.addThrowable(ConcatArrayDelayErrorSubscriber.ERROR, this, npe)) {
                            Operators.onErrorDropped(npe, this.actual.currentContext());
                            return;
                        }
                        final Throwable throwable = Exceptions.terminate(ConcatArrayDelayErrorSubscriber.ERROR, this);
                        if (throwable == Exceptions.TERMINATED) {
                            return;
                        }
                        this.actual.onError(throwable);
                    }
                    else {
                        final long c = this.produced;
                        if (c != 0L) {
                            this.produced = 0L;
                            FluxConcatArray.deactivateAndProduce(c, ConcatArrayDelayErrorSubscriber.REQUESTED, this);
                        }
                        this.index = ++i;
                        if (this.cancelled) {
                            return;
                        }
                        p = Operators.toFluxOrMono(p);
                        p.subscribe(this);
                        final Object state = this.get();
                        if (state != FluxConcatArray.DONE) {
                            this.remove();
                            return;
                        }
                        continue;
                    }
                }
            }
        }
        
        @Override
        public void request(final long n) {
            final Subscription subscription = FluxConcatArray.addCapAndGetSubscription(n, ConcatArrayDelayErrorSubscriber.REQUESTED, this);
            if (subscription == null) {
                return;
            }
            subscription.request(n);
        }
        
        @Override
        public void cancel() {
            this.remove();
            this.cancelled = true;
            if ((this.requested & Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.s.cancel();
            }
            final Throwable throwable = Exceptions.terminate(ConcatArrayDelayErrorSubscriber.ERROR, this);
            if (throwable != null) {
                Operators.onErrorDropped(throwable, this.actual.currentContext());
            }
        }
        
        @Override
        public Subscription upstream() {
            return this.s;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.DELAY_ERROR) {
                return true;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.error == Exceptions.TERMINATED;
            }
            if (key == Scannable.Attr.ERROR) {
                return (this.error != Exceptions.TERMINATED) ? this.error : null;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.cancelled;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.requested;
            }
            return super.scanUnsafe(key);
        }
        
        static {
            REQUESTED = AtomicLongFieldUpdater.newUpdater(ConcatArrayDelayErrorSubscriber.class, "requested");
            ERROR = AtomicReferenceFieldUpdater.newUpdater(ConcatArrayDelayErrorSubscriber.class, Throwable.class, "error");
        }
    }
    
    interface SubscriptionAware
    {
        Subscription upstream();
    }
}
