// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import java.util.Objects;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class MonoFlatMapMany<T, R> extends FluxFromMonoOperator<T, R>
{
    final Function<? super T, ? extends Publisher<? extends R>> mapper;
    
    MonoFlatMapMany(final Mono<? extends T> source, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
        super(source);
        this.mapper = mapper;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, false, false)) {
            return null;
        }
        return new FlatMapManyMain<Object, Object>(actual, this.mapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FlatMapManyMain<T, R> implements InnerOperator<T, R>
    {
        final CoreSubscriber<? super R> actual;
        final Function<? super T, ? extends Publisher<? extends R>> mapper;
        Subscription main;
        volatile Subscription inner;
        static final AtomicReferenceFieldUpdater<FlatMapManyMain, Subscription> INNER;
        volatile long requested;
        static final AtomicLongFieldUpdater<FlatMapManyMain> REQUESTED;
        boolean hasValue;
        
        FlatMapManyMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Publisher<? extends R>> mapper) {
            this.actual = actual;
            this.mapper = mapper;
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.main;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.inner));
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
        }
        
        @Override
        public void request(long n) {
            Subscription a = this.inner;
            if (a != null) {
                a.request(n);
            }
            else if (Operators.validate(n)) {
                Operators.addCap(FlatMapManyMain.REQUESTED, this, n);
                a = this.inner;
                if (a != null) {
                    n = FlatMapManyMain.REQUESTED.getAndSet(this, 0L);
                    if (n != 0L) {
                        a.request(n);
                    }
                }
            }
        }
        
        @Override
        public void cancel() {
            this.main.cancel();
            Operators.terminate(FlatMapManyMain.INNER, this);
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.main, s)) {
                this.main = s;
                this.actual.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        void onSubscribeInner(final Subscription s) {
            if (Operators.setOnce(FlatMapManyMain.INNER, this, s)) {
                final long r = FlatMapManyMain.REQUESTED.getAndSet(this, 0L);
                if (r != 0L) {
                    s.request(r);
                }
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.hasValue = true;
            Publisher<? extends R> p;
            try {
                p = Objects.requireNonNull((Publisher<? extends R>)this.mapper.apply(t), "The mapper returned a null Publisher.");
            }
            catch (final Throwable ex) {
                this.actual.onError(Operators.onOperatorError(this, ex, t, this.actual.currentContext()));
                return;
            }
            if (p instanceof Callable) {
                R v;
                try {
                    v = ((Callable)p).call();
                }
                catch (final Throwable ex2) {
                    this.actual.onError(Operators.onOperatorError(this, ex2, t, this.actual.currentContext()));
                    return;
                }
                if (v == null) {
                    this.actual.onComplete();
                }
                else {
                    this.onSubscribeInner(Operators.scalarSubscription(this.actual, v));
                }
                return;
            }
            p = Operators.toFluxOrMono(p);
            p.subscribe(new FlatMapManyInner<Object>(this, this.actual));
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.hasValue) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.hasValue) {
                this.actual.onComplete();
            }
        }
        
        static {
            INNER = AtomicReferenceFieldUpdater.newUpdater(FlatMapManyMain.class, Subscription.class, "inner");
            REQUESTED = AtomicLongFieldUpdater.newUpdater(FlatMapManyMain.class, "requested");
        }
    }
    
    static final class FlatMapManyInner<R> implements InnerConsumer<R>
    {
        final FlatMapManyMain<?, R> parent;
        final CoreSubscriber<? super R> actual;
        
        FlatMapManyInner(final FlatMapManyMain<?, R> parent, final CoreSubscriber<? super R> actual) {
            this.parent = parent;
            this.actual = actual;
        }
        
        @Override
        public Context currentContext() {
            return this.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.parent.inner;
            }
            if (key == Scannable.Attr.ACTUAL) {
                return this.parent;
            }
            if (key == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return this.parent.requested;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            this.parent.onSubscribeInner(s);
        }
        
        @Override
        public void onNext(final R t) {
            this.actual.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
        }
    }
}
