// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxUsing<T, S> extends Flux<T> implements Fuseable, SourceProducer<T>
{
    final Callable<S> resourceSupplier;
    final Function<? super S, ? extends Publisher<? extends T>> sourceFactory;
    final Consumer<? super S> resourceCleanup;
    final boolean eager;
    
    FluxUsing(final Callable<S> resourceSupplier, final Function<? super S, ? extends Publisher<? extends T>> sourceFactory, final Consumer<? super S> resourceCleanup, final boolean eager) {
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
        Publisher<? extends T> p;
        try {
            p = Objects.requireNonNull((Publisher<? extends T>)this.sourceFactory.apply(resource), "The sourceFactory returned a null value");
        }
        catch (final Throwable e2) {
            Throwable _e = Operators.onOperatorError(e2, actual.currentContext());
            try {
                this.resourceCleanup.accept(resource);
            }
            catch (final Throwable ex) {
                _e = Exceptions.addSuppressed(ex, _e);
            }
            Operators.error(actual, _e);
            return;
        }
        if (p instanceof Fuseable) {
            Flux.from((Publisher<?>)p).subscribe(new UsingFuseableSubscriber<Object, Object>((CoreSubscriber<? super Object>)actual, this.resourceCleanup, resource, this.eager));
        }
        else if (actual instanceof ConditionalSubscriber) {
            Flux.from((Publisher<?>)p).subscribe(new UsingConditionalSubscriber<Object, Object>((ConditionalSubscriber)actual, this.resourceCleanup, resource, this.eager));
        }
        else {
            Flux.from((Publisher<?>)p).subscribe(new UsingSubscriber<Object, Object>((CoreSubscriber<? super Object>)actual, this.resourceCleanup, resource, this.eager));
        }
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class UsingSubscriber<T, S> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final Consumer<? super S> resourceCleanup;
        final S resource;
        final boolean eager;
        Subscription s;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<UsingSubscriber> WIP;
        
        UsingSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super S> resourceCleanup, final S resource, final boolean eager) {
            this.actual = actual;
            this.resourceCleanup = resourceCleanup;
            this.resource = resource;
            this.eager = eager;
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
            if (UsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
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
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.eager && UsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    final Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    t = Exceptions.addSuppressed(_e, t);
                }
            }
            this.actual.onError(t);
            if (!this.eager && UsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.eager && UsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
            }
            this.actual.onComplete();
            if (!this.eager && UsingSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(UsingSubscriber.class, "wip");
        }
    }
    
    static final class UsingFuseableSubscriber<T, S> implements InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final Consumer<? super S> resourceCleanup;
        final S resource;
        final boolean eager;
        QueueSubscription<T> s;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<UsingFuseableSubscriber> WIP;
        int mode;
        
        UsingFuseableSubscriber(final CoreSubscriber<? super T> actual, final Consumer<? super S> resourceCleanup, final S resource, final boolean eager) {
            this.actual = actual;
            this.resourceCleanup = resourceCleanup;
            this.resource = resource;
            this.eager = eager;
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
            if (UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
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
                this.s = (QueueSubscription)s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.eager && UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    final Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    t = Exceptions.addSuppressed(_e, t);
                }
            }
            this.actual.onError(t);
            if (!this.eager && UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.eager && UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
            }
            this.actual.onComplete();
            if (!this.eager && UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.s.poll();
            if (v == null && this.mode == 1 && UsingFuseableSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.resourceCleanup.accept(this.resource);
            }
            return v;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            final int m = this.s.requestFusion(requestedMode);
            return this.mode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(UsingFuseableSubscriber.class, "wip");
        }
    }
    
    static final class UsingConditionalSubscriber<T, S> implements ConditionalSubscriber<T>, InnerOperator<T, T>, QueueSubscription<T>
    {
        final ConditionalSubscriber<? super T> actual;
        final Consumer<? super S> resourceCleanup;
        final S resource;
        final boolean eager;
        Subscription s;
        volatile int wip;
        static final AtomicIntegerFieldUpdater<UsingConditionalSubscriber> WIP;
        
        UsingConditionalSubscriber(final ConditionalSubscriber<? super T> actual, final Consumer<? super S> resourceCleanup, final S resource, final boolean eager) {
            this.actual = actual;
            this.resourceCleanup = resourceCleanup;
            this.resource = resource;
            this.eager = eager;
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
            if (UsingConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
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
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext(t);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            return this.actual.tryOnNext(t);
        }
        
        @Override
        public void onError(Throwable t) {
            if (this.eager && UsingConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    final Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    t = Exceptions.addSuppressed(_e, t);
                }
            }
            this.actual.onError(t);
            if (!this.eager && UsingConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.eager && UsingConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
                try {
                    this.resourceCleanup.accept(this.resource);
                }
                catch (final Throwable e) {
                    this.actual.onError(Operators.onOperatorError(e, this.actual.currentContext()));
                    return;
                }
            }
            this.actual.onComplete();
            if (!this.eager && UsingConditionalSubscriber.WIP.compareAndSet(this, 0, 1)) {
                this.cleanup();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        static {
            WIP = AtomicIntegerFieldUpdater.newUpdater(UsingConditionalSubscriber.class, "wip");
        }
    }
}
