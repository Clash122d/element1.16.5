// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoUsing<T, S> extends Mono<T> implements Fuseable, SourceProducer<T>
{
    final Callable<S> resourceSupplier;
    final Function<? super S, ? extends Mono<? extends T>> sourceFactory;
    final Consumer<? super S> resourceCleanup;
    final boolean eager;
    
    MonoUsing(final Callable<S> resourceSupplier, final Function<? super S, ? extends Mono<? extends T>> sourceFactory, final Consumer<? super S> resourceCleanup, final boolean eager) {
        this.resourceSupplier = Objects.requireNonNull(resourceSupplier, "resourceSupplier");
        this.sourceFactory = Objects.requireNonNull(sourceFactory, "sourceFactory");
        this.resourceCleanup = Objects.requireNonNull(resourceCleanup, "resourceCleanup");
        this.eager = eager;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        S resource;
        try {
            resource = this.resourceSupplier.call();
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
            return;
        }
        Mono<? extends T> p;
        try {
            p = Mono.fromDirect((Publisher<? extends T>)Objects.requireNonNull((Publisher<? extends I>)this.sourceFactory.apply(resource), "The sourceFactory returned a null value"));
        }
        catch (final Throwable e2) {
            try {
                this.resourceCleanup.accept(resource);
            }
            catch (final Throwable ex) {
                e2 = Exceptions.addSuppressed(ex, Operators.onOperatorError(e2, actual.currentContext()));
            }
            Operators.error(actual, Operators.onOperatorError(e2, actual.currentContext()));
            return;
        }
        if (p instanceof Fuseable) {
            p.subscribe(new MonoUsingSubscriber<Object, Object>(actual, this.resourceCleanup, resource, this.eager, true));
        }
        else {
            p.subscribe(new MonoUsingSubscriber<Object, Object>(actual, this.resourceCleanup, resource, this.eager, false));
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoUsingSubscriber<T, S> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final Consumer<? super S> resourceCleanup;
        final S resource;
        final boolean eager;
        final boolean allowFusion;
        Subscription s;
        @Nullable
        QueueSubscription<T> qs;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<MonoUsingSubscriber> WIP;
        int mode;
        boolean valued;
        
        MonoUsingSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super S> resourceCleanup, final S resource, final boolean eager, final boolean allowFusion) {
            this.actual = actual;
            this.resourceCleanup = resourceCleanup;
            this.resource = resource;
            this.eager = eager;
            this.allowFusion = allowFusion;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.TERMINATED || key == Scannable.Attr.CANCELLED) {
                return this.wip == 1;
            }
            if (key == Scannable.Attr.PARENT) {
                return this.s;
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
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            if (MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.s.cancel();
                this.cleanup();
            }
        }
        
        void cleanup() {
            try {
                this.resourceCleanup.accept(this.resource);
            }
            catch (final Throwable e) {
                Operators.onErrorDropped(e, this.actual.currentContext());
            }
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (s instanceof QueueSubscription) {
                    this.qs = (QueueSubscription)s;
                }
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.mode == 2) {
                this.actual.onNext(null);
                return;
            }
            this.valued = true;
            if (this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    final Context ctx = this.actual.currentContext();
                    this.actual.onError(Operators.onOperatorError(e, ctx));
                    Operators.onDiscard(t, ctx);
                    return;
                }
            }
            this.actual.onNext(t);
            this.actual.onComplete();
            if (!this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.valued && this.mode != 2) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            if (this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    final Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    t = Exceptions.addSuppressed(_e, t);
                }
            }
            this.actual.onError(t);
            if (!this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.valued && this.mode != 2) {
                return;
            }
            if (this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
            }
            this.actual.onComplete();
            if (!this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    Operators.onErrorDropped(e, this.actual.currentContext());
                }
            }
        }
        
        @Override
        public void clear() {
            if (this.qs != null) {
                this.qs.clear();
            }
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs == null || this.qs.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.mode == 0 || this.qs == null) {
                return null;
            }
            final T v = this.qs.poll();
            if (v != null) {
                this.valued = true;
                if (!this.eager || !MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                    return v;
                }
                try {
                    this.resourceCleanup.accept(this.resource);
                    return v;
                }
                catch (final Throwable t) {
                    Operators.onDiscard(v, this.actual.currentContext());
                    throw t;
                }
            }
            if (this.mode == 1 && !this.eager && MonoUsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable t) {
                    if (!this.valued) {
                        throw t;
                    }
                    Operators.onErrorDropped(t, this.actual.currentContext());
                }
            }
            return v;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.qs == null) {
                return this.mode = 0;
            }
            final int m = this.qs.requestFusion(requestedMode);
            return this.mode = m;
        }
        
        @Override
        public int size() {
            if (this.qs == null) {
                return 0;
            }
            return this.qs.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(MonoUsingSubscriber.class, "wip");
        }
    }
}
