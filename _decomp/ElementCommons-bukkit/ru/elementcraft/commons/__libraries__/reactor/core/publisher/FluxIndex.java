// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.BiFunction;

final class FluxIndex<T, I> extends InternalFluxOperator<T, I>
{
    private final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
    
    FluxIndex(final Flux<T> source, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
        super(source);
        this.indexMapper = (BiFunction<? super Long, ? super T, ? extends I>)NullSafeIndexMapper.create((BiFunction<? super Long, ? super Object, ?>)Objects.requireNonNull((BiFunction<? super Long, ? super Object, ? extends I>)indexMapper, "indexMapper must be non null"));
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super I> actual) {
        if (actual instanceof Fuseable.ConditionalSubscriber) {
            final Fuseable.ConditionalSubscriber<? super I> cs = (Fuseable.ConditionalSubscriber)actual;
            return new IndexConditionalSubscriber<Object, Object>(cs, this.indexMapper);
        }
        return new IndexSubscriber<Object, Object>(actual, this.indexMapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class IndexSubscriber<T, I> implements InnerOperator<T, I>
    {
        final CoreSubscriber<? super I> actual;
        final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
        boolean done;
        Subscription s;
        long index;
        
        IndexSubscriber(final CoreSubscriber<? super I> actual, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            this.index = 0L;
            this.actual = actual;
            this.indexMapper = indexMapper;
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
            final long i = this.index;
            try {
                final I typedIndex = (I)this.indexMapper.apply(i, t);
                this.index = i + 1L;
                this.actual.onNext(typedIndex);
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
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
    
    static final class IndexConditionalSubscriber<T, I> implements InnerOperator<T, I>, Fuseable.ConditionalSubscriber<T>
    {
        final Fuseable.ConditionalSubscriber<? super I> actual;
        final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
        Subscription s;
        boolean done;
        long index;
        
        IndexConditionalSubscriber(final Fuseable.ConditionalSubscriber<? super I> cs, final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            this.actual = cs;
            this.indexMapper = indexMapper;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
            }
            final long i = this.index;
            I typedIndex;
            try {
                typedIndex = (I)this.indexMapper.apply(i, t);
                this.index = i + 1L;
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
                return true;
            }
            return this.actual.tryOnNext(typedIndex);
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            final long i = this.index;
            try {
                final I typedIndex = (I)this.indexMapper.apply(i, t);
                this.index = i + 1L;
                this.actual.onNext(typedIndex);
            }
            catch (final Throwable e) {
                this.onError(Operators.onOperatorError(this.s, e, t, this.actual.currentContext()));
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
    
    static class NullSafeIndexMapper<T, I> implements BiFunction<Long, T, I>
    {
        private final BiFunction<? super Long, ? super T, ? extends I> indexMapper;
        
        private NullSafeIndexMapper(final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            this.indexMapper = indexMapper;
        }
        
        @Override
        public I apply(final Long i, final T t) {
            final I typedIndex = (I)this.indexMapper.apply(i, t);
            if (typedIndex == null) {
                throw new NullPointerException("indexMapper returned a null value at raw index " + i + " for value " + t);
            }
            return typedIndex;
        }
        
        static <T, I> BiFunction<? super Long, ? super T, ? extends I> create(final BiFunction<? super Long, ? super T, ? extends I> indexMapper) {
            if (indexMapper == Flux.TUPLE2_BIFUNCTION) {
                return indexMapper;
            }
            return (BiFunction<? super Long, ? super T, ? extends I>)new NullSafeIndexMapper<Object, I>(indexMapper);
        }
    }
}
