// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

class MonoFilterWhen<T> extends InternalMonoOperator<T, T>
{
    final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate;
    
    MonoFilterWhen(final Mono<T> source, final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate) {
        super(source);
        this.asyncPredicate = asyncPredicate;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new MonoFilterWhenMain<Object>(actual, this.asyncPredicate);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MonoFilterWhenMain<T> implements InnerOperator<T, T>, Fuseable, QueueSubscription<T>
    {
        final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate;
        final CoreSubscriber<? super T> actual;
        Subscription s;
        boolean done;
        volatile FilterWhenInner<T> asyncFilter;
        static final AtomicReferenceFieldUpdater<MonoFilterWhenMain, FilterWhenInner> ASYNC_FILTER;
        static final FilterWhenInner INNER_CANCELLED;
        static final FilterWhenInner INNER_TERMINATED;
        
        MonoFilterWhenMain(final CoreSubscriber<? super T> actual, final Function<? super T, ? extends Publisher<Boolean>> asyncPredicate) {
            this.actual = actual;
            this.asyncPredicate = asyncPredicate;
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
            this.done = true;
            Publisher<Boolean> p;
            try {
                p = Objects.requireNonNull((Publisher<Boolean>)this.asyncPredicate.apply(t), "The asyncPredicate returned a null value");
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                Operators.onDiscard(t, this.actual.currentContext());
                this.actual.onError(ex);
                return;
            }
            if (p instanceof Callable) {
                Boolean u;
                try {
                    u = ((Callable)p).call();
                }
                catch (final Throwable ex2) {
                    Exceptions.throwIfFatal(ex2);
                    Operators.onDiscard(t, this.actual.currentContext());
                    this.actual.onError(ex2);
                    return;
                }
                if (u != null && u) {
                    this.actual.onNext(t);
                    this.actual.onComplete();
                }
                else {
                    Operators.onDiscard(t, this.actual.currentContext());
                    this.actual.onComplete();
                }
            }
            else {
                final FilterWhenInner<T> inner = new FilterWhenInner<T>(this, !(p instanceof Mono), t);
                p = Operators.toFluxOrMono(p);
                p.subscribe(inner);
            }
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.actual.onComplete();
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final FilterWhenInner<T> a = this.asyncFilter;
            if (a != MonoFilterWhenMain.INNER_CANCELLED && a != MonoFilterWhenMain.INNER_TERMINATED && MonoFilterWhenMain.ASYNC_FILTER.compareAndSet(this, a, MonoFilterWhenMain.INNER_CANCELLED) && a != null) {
                a.cancel();
            }
        }
        
        public boolean trySetInner(final FilterWhenInner<T> inner) {
            final FilterWhenInner<T> a = this.asyncFilter;
            if (a == null && MonoFilterWhenMain.ASYNC_FILTER.compareAndSet(this, null, inner)) {
                return true;
            }
            Operators.onDiscard(inner.value, this.currentContext());
            return false;
        }
        
        void innerResult(final boolean item, final FilterWhenInner<T> inner) {
            final FilterWhenInner<T> a = this.asyncFilter;
            if (a == inner && MonoFilterWhenMain.ASYNC_FILTER.compareAndSet(this, inner, MonoFilterWhenMain.INNER_TERMINATED)) {
                if (item) {
                    this.actual.onNext(inner.value);
                    this.actual.onComplete();
                }
                else {
                    Operators.onDiscard(inner.value, this.currentContext());
                    this.actual.onComplete();
                }
            }
        }
        
        void innerError(final Throwable ex, final FilterWhenInner<T> inner) {
            final FilterWhenInner<T> a = this.asyncFilter;
            if (a == inner && MonoFilterWhenMain.ASYNC_FILTER.compareAndSet(this, inner, MonoFilterWhenMain.INNER_TERMINATED)) {
                Operators.onDiscard(inner.value, this.currentContext());
                this.actual.onError(ex);
            }
            Operators.onErrorDropped(ex, this.currentContext());
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 0;
            }
            if (key == Scannable.Attr.TERMINATED) {
                final FilterWhenInner<T> af = this.asyncFilter;
                return this.done && (af == null || af == MonoFilterWhenMain.INNER_TERMINATED);
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.asyncFilter == MonoFilterWhenMain.INNER_CANCELLED;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            final FilterWhenInner<T> c = this.asyncFilter;
            return (c == null || c == MonoFilterWhenMain.INNER_CANCELLED || c == MonoFilterWhenMain.INNER_TERMINATED) ? Stream.empty() : Stream.of(c);
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public void clear() {
        }
        
        static {
            ASYNC_FILTER = AtomicReferenceFieldUpdater.newUpdater(MonoFilterWhenMain.class, FilterWhenInner.class, "asyncFilter");
            INNER_CANCELLED = new FilterWhenInner(null, false, null);
            INNER_TERMINATED = new FilterWhenInner(null, false, null);
        }
    }
    
    static final class FilterWhenInner<T> implements InnerConsumer<Boolean>
    {
        final MonoFilterWhenMain<T> parent;
        final boolean cancelOnNext;
        final T value;
        boolean done;
        Subscription s;
        
        FilterWhenInner(final MonoFilterWhenMain<T> parent, final boolean cancelOnNext, final T value) {
            this.parent = parent;
            this.cancelOnNext = cancelOnNext;
            this.value = value;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (this.parent.trySetInner(this)) {
                    s.request(Long.MAX_VALUE);
                }
                else {
                    s.cancel();
                }
            }
        }
        
        @Override
        public void onNext(final Boolean t) {
            if (this.done) {
                return;
            }
            this.done = true;
            if (this.cancelOnNext) {
                this.s.cancel();
            }
            this.parent.innerResult(t, this);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.currentContext());
                return;
            }
            this.done = true;
            this.parent.innerError(t, this);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.innerResult(false, this);
        }
        
        @Override
        public Context currentContext() {
            return this.parent.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return 0;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.done ? 0 : 1;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        void cancel() {
            this.s.cancel();
        }
    }
}
