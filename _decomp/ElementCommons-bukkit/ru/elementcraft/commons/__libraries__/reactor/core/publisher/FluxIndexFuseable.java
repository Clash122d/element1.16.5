// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxIndexFuseable<T, I> extends InternalFluxOperator<T, I> implements Fuseable
{
    private final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
    
    FluxIndexFuseable(final Flux<T> source, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
        super(source);
        this.indexMapper = (BiFunction<? super Long, ? super T, ? extends I>)FluxIndex.NullSafeIndexMapper.create((BiFunction<? super Long, ? super Object, ?>)Objects.requireNonNull((BiFunction<? super Long, ? super Object, ? extends I>)indexMapper, "indexMapper must be non null"));
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super I> actual) {
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super I> cs = (ConditionalSubscriber)actual;
            return new IndexFuseableConditionalSubscriber<Object, Object>(cs, this.indexMapper);
        }
        return new IndexFuseableSubscriber<Object, Object>(actual, this.indexMapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class IndexFuseableSubscriber<I, T> implements InnerOperator<T, I>, QueueSubscription<I>
    {
        final CoreSubscriber<? super I> actual;
        final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
        boolean done;
        long index;
        QueueSubscription<T> s;
        int sourceMode;
        
        IndexFuseableSubscriber(final CoreSubscriber<? super I> actual, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            this.actual = actual;
            this.indexMapper = indexMapper;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                this.s = qs;
                this.actual.onSubscribe(this);
            }
        }
        
        @Nullable
        @Override
        public I poll() {
            final T v = this.s.poll();
            if (v != null) {
                final long i = this.index;
                final I indexed = (I)this.indexMapper.apply(i, v);
                this.index = i + 1L;
                return indexed;
            }
            return null;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
                if (this.done) {
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                final long i = this.index;
                try {
                    final I indexed = (I)this.indexMapper.apply(i, t);
                    this.index = i + 1L;
                    this.actual.onNext(indexed);
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                }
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
        public CoreSubscriber<? super I> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.indexMapper != Flux.TUPLE2_BIFUNCTION && (requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
    
    static final class IndexFuseableConditionalSubscriber<I, T> implements InnerOperator<T, I>, ConditionalSubscriber<T>, QueueSubscription<I>
    {
        final ConditionalSubscriber<? super I> actual;
        final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
        boolean done;
        long index;
        QueueSubscription<T> s;
        int sourceMode;
        
        IndexFuseableConditionalSubscriber(final ConditionalSubscriber<? super I> cs, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            this.actual = cs;
            this.indexMapper = indexMapper;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                final QueueSubscription<T> qs = (QueueSubscription<T>)s;
                this.s = qs;
                this.actual.onSubscribe(this);
            }
        }
        
        @Nullable
        @Override
        public I poll() {
            final T v = this.s.poll();
            if (v != null) {
                final long i = this.index;
                final I indexed = (I)this.indexMapper.apply(i, v);
                this.index = i + 1L;
                return indexed;
            }
            return null;
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
            }
            final long i = this.index;
            I indexed;
            try {
                indexed = (I)this.indexMapper.apply(i, t);
                this.index = i + 1L;
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return true;
            }
            return this.actual.tryOnNext(indexed);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
                if (this.done) {
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                final long i = this.index;
                try {
                    final I indexed = (I)this.indexMapper.apply(i, t);
                    this.index = i + 1L;
                    this.actual.onNext(indexed);
                }
                catch (final Throwable e) {
                    this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                }
            }
        }
        
        @Override
        public void onError(final Throwable throwable) {
            if (this.done) {
                Operators.onErrorDropped(throwable, this.actual.currentContext());
                return;
            }
            this.done = true;
            this.actual.onError(throwable);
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
        public CoreSubscriber<? super I> actual() {
            return this.actual;
        }
        
        @Override
        public void request(final long n) {
            this.s.request(n);
        }
        
        @Override
        public void cancel() {
            this.s.cancel();
        }
        
        @Override
        public boolean isEmpty() {
            return this.s.isEmpty();
        }
        
        @Override
        public void clear() {
            this.s.clear();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.indexMapper != Flux.TUPLE2_BIFUNCTION && (requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.done;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
