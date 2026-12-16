// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableMap<T, U> extends AbstractFlowableWithUpstream<T, U>
{
    final Function<? super T, ? extends U> mapper;
    
    public FlowableMap(final Flowable<T> source, final Function<? super T, ? extends U> mapper) {
        super(source);
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super U> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe(new MapConditionalSubscriber<Object, Object>((ConditionalSubscriber)s, this.mapper));
        }
        else {
            this.source.subscribe(new MapSubscriber<Object, Object>(s, this.mapper));
        }
    }
    
    static final class MapSubscriber<T, U> extends BasicFuseableSubscriber<T, U>
    {
        final Function<? super T, ? extends U> mapper;
        
        MapSubscriber(final Subscriber<? super U> actual, final Function<? super T, ? extends U> mapper) {
            super(actual);
            this.mapper = mapper;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            U v;
            try {
                v = Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return;
            }
            this.downstream.onNext(v);
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public U poll() throws Throwable {
            final T t = this.qs.poll();
            return (t != null) ? Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.") : null;
        }
    }
    
    static final class MapConditionalSubscriber<T, U> extends BasicFuseableConditionalSubscriber<T, U>
    {
        final Function<? super T, ? extends U> mapper;
        
        MapConditionalSubscriber(final ConditionalSubscriber<? super U> actual, final Function<? super T, ? extends U> function) {
            super(actual);
            this.mapper = function;
        }
        
        @Override
        public void onNext(final T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return;
            }
            U v;
            try {
                v = Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return;
            }
            this.downstream.onNext(v);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return true;
            }
            if (this.sourceMode != 0) {
                this.downstream.tryOnNext(null);
                return true;
            }
            U v;
            try {
                v = Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return true;
            }
            return this.downstream.tryOnNext(v);
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Nullable
        @Override
        public U poll() throws Throwable {
            final T t = this.qs.poll();
            return (t != null) ? Objects.requireNonNull((U)this.mapper.apply(t), "The mapper function returned a null value.") : null;
        }
    }
}
