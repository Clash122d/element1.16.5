// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoFlatMap<T, R> extends InternalMonoOperator<T, R> implements Fuseable
{
    final Function<? super T, ? extends Mono<? extends R>> mapper;
    
    MonoFlatMap(final Mono<? extends T> source, final Function<? super T, ? extends Mono<? extends R>> mapper) {
        super(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (FluxFlatMap.trySubscribeScalarMap((Publisher<?>)this.source, (CoreSubscriber<? super Object>)actual, (Function<? super Object, ? extends Publisher<?>>)this.mapper, true, false)) {
            return null;
        }
        return new FlatMapMain<Object, Object>(actual, this.mapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class FlatMapMain<T, R> implements InnerOperator<T, R>, Fuseable, QueueSubscription<R>
    {
        final Function<? super T, ? extends Mono<? extends R>> mapper;
        final CoreSubscriber<? super R> actual;
        boolean done;
        Subscription s;
        volatile FlatMapInner<R> second;
        static final AtomicReferenceFieldUpdater<FlatMapMain, FlatMapInner> SECOND;
        
        FlatMapMain(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends Mono<? extends R>> mapper) {
            this.actual = actual;
            this.mapper = mapper;
        }
        
        @Override
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.second);
        }
        
        @Override
        public CoreSubscriber<? super R> actual() {
            return this.actual;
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
            if (key == Scannable.Attr.CANCELLED) {
                return this.second == FlatMapInner.CANCELLED;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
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
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            Mono<? extends R> m;
            try {
                m = Objects.requireNonNull((Mono<? extends R>)this.mapper.apply(t), "The mapper returned a null Mono");
            }
            catch (final Throwable ex) {
                this.actual.onError(Operators.onOperatorError(this.s, ex, t, this.actual.currentContext()));
                return;
            }
            if (m instanceof Callable) {
                final Callable<R> c = (Callable)m;
                R v;
                try {
                    v = c.call();
                }
                catch (final Throwable ex2) {
                    this.actual.onError(Operators.onOperatorError(this.s, ex2, t, this.actual.currentContext()));
                    return;
                }
                if (v == null) {
                    this.actual.onComplete();
                }
                else {
                    this.actual.onNext(v);
                    this.actual.onComplete();
                }
                return;
            }
            try {
                Mono.fromDirect((Publisher<?>)m).subscribe(new FlatMapInner<Object>((FlatMapMain<?, ? super Object>)this));
            }
            catch (final Throwable e) {
                this.actual.onError(Operators.onOperatorError(this, e, t, this.actual.currentContext()));
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(t);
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
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
            final FlatMapInner<R> second = this.second;
            if (second == FlatMapInner.CANCELLED || !FlatMapMain.SECOND.compareAndSet(this, second, FlatMapInner.CANCELLED)) {
                return;
            }
            if (second != null) {
                second.s.cancel();
            }
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            return 0;
        }
        
        @Override
        public R poll() {
            return null;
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
        
        boolean setSecond(final FlatMapInner<R> inner) {
            return this.second == null && FlatMapMain.SECOND.compareAndSet(this, null, inner);
        }
        
        void secondError(final Throwable ex) {
            this.actual.onError(ex);
        }
        
        void secondComplete(final R t) {
            this.actual.onNext(t);
            this.actual.onComplete();
        }
        
        void secondComplete() {
            this.actual.onComplete();
        }
        
        static {
            SECOND = AtomicReferenceFieldUpdater.newUpdater(FlatMapMain.class, FlatMapInner.class, "second");
        }
    }
    
    static final class FlatMapInner<R> implements InnerConsumer<R>
    {
        static final FlatMapInner<?> CANCELLED;
        final FlatMapMain<?, R> parent;
        Subscription s;
        boolean done;
        
        FlatMapInner(final FlatMapMain<?, R> parent) {
            this.parent = parent;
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
            if (key == Scannable.Attr.CANCELLED) {
                return this.s == Operators.cancelledSubscription();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                if (this.parent.setSecond(this)) {
                    s.request(Long.MAX_VALUE);
                }
                else {
                    s.cancel();
                }
            }
        }
        
        @Override
        public void onNext(final R t) {
            if (this.done) {
                Operators.onNextDropped(t, this.parent.currentContext());
                return;
            }
            this.done = true;
            this.parent.secondComplete(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                Operators.onErrorDropped(t, this.parent.currentContext());
                return;
            }
            this.done = true;
            this.parent.secondError(t);
        }
        
        @Override
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.secondComplete();
        }
        
        static {
            CANCELLED = new FlatMapInner<Object>(null);
        }
    }
}
