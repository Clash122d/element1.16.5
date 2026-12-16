// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableConditionalSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.BasicFuseableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ConditionalSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableMapOptional<T, R> extends Flowable<R>
{
    final Flowable<T> source;
    final Function<? super T, Optional<? extends R>> mapper;
    
    public FlowableMapOptional(final Flowable<T> source, final Function<? super T, Optional<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        if (s instanceof ConditionalSubscriber) {
            this.source.subscribe(new MapOptionalConditionalSubscriber<Object, Object>((ConditionalSubscriber)s, (Function<? super T, Optional<?>>)this.mapper));
        }
        else {
            this.source.subscribe(new MapOptionalSubscriber<Object, Object>(s, (Function<? super T, Optional<?>>)this.mapper));
        }
    }
    
    static final class MapOptionalSubscriber<T, R> extends BasicFuseableSubscriber<T, R> implements ConditionalSubscriber<T>
    {
        final Function<? super T, Optional<? extends R>> mapper;
        
        MapOptionalSubscriber(final Subscriber<? super R> downstream, final Function<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.mapper = mapper;
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return true;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return true;
            }
            Optional<? extends R> result;
            try {
                result = Objects.requireNonNull(this.mapper.apply(t), "The mapper returned a null Optional");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return true;
            }
            if (result.isPresent()) {
                this.downstream.onNext((Object)result.get());
                return true;
            }
            return false;
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Override
        public R poll() throws Throwable {
            while (true) {
                final T item = this.qs.poll();
                if (item == null) {
                    return null;
                }
                final Optional<? extends R> result = Objects.requireNonNull(this.mapper.apply(item), "The mapper returned a null Optional");
                if (result.isPresent()) {
                    return (R)result.get();
                }
                if (this.sourceMode != 2) {
                    continue;
                }
                this.qs.request(1L);
            }
        }
    }
    
    static final class MapOptionalConditionalSubscriber<T, R> extends BasicFuseableConditionalSubscriber<T, R>
    {
        final Function<? super T, Optional<? extends R>> mapper;
        
        MapOptionalConditionalSubscriber(final ConditionalSubscriber<? super R> downstream, final Function<? super T, Optional<? extends R>> mapper) {
            super(downstream);
            this.mapper = mapper;
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.tryOnNext(t)) {
                this.upstream.request(1L);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                return true;
            }
            if (this.sourceMode != 0) {
                this.downstream.onNext(null);
                return true;
            }
            Optional<? extends R> result;
            try {
                result = Objects.requireNonNull(this.mapper.apply(t), "The mapper returned a null Optional");
            }
            catch (final Throwable ex) {
                this.fail(ex);
                return true;
            }
            return result.isPresent() && this.downstream.tryOnNext((Object)result.get());
        }
        
        @Override
        public int requestFusion(final int mode) {
            return this.transitiveBoundaryFusion(mode);
        }
        
        @Override
        public R poll() throws Throwable {
            while (true) {
                final T item = this.qs.poll();
                if (item == null) {
                    return null;
                }
                final Optional<? extends R> result = Objects.requireNonNull(this.mapper.apply(item), "The mapper returned a null Optional");
                if (result.isPresent()) {
                    return (R)result.get();
                }
                if (this.sourceMode != 2) {
                    continue;
                }
                this.qs.request(1L);
            }
        }
    }
}
