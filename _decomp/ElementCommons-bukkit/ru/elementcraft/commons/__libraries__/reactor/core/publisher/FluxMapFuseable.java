// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxMapFuseable<T, R> extends InternalFluxOperator<T, R> implements Fuseable
{
    final Function<? super T, ? extends R> mapper;
    
    FluxMapFuseable(final Flux<? extends T> source, final Function<? super T, ? extends R> mapper) {
        super(source);
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super R> actual) {
        if (actual instanceof ConditionalSubscriber) {
            final ConditionalSubscriber<? super R> cs = (ConditionalSubscriber)actual;
            return new MapFuseableConditionalSubscriber<Object, Object>(cs, this.mapper);
        }
        return new MapFuseableSubscriber<Object, Object>(actual, this.mapper);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class MapFuseableSubscriber<T, R> implements InnerOperator<T, R>, QueueSubscription<R>
    {
        final CoreSubscriber<? super R> actual;
        final Function<? super T, ? extends R> mapper;
        boolean done;
        QueueSubscription<T> s;
        int sourceMode;
        
        MapFuseableSubscriber(final CoreSubscriber<? super R> actual, final Function<? super T, ? extends R> mapper) {
            this.actual = actual;
            this.mapper = mapper;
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
            if (this.sourceMode == 2) {
                this.actual.onNext(null);
            }
            else {
                if (this.done) {
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                R v;
                try {
                    v = (R)this.mapper.apply(t);
                    if (v == null) {
                        throw new NullPointerException("The mapper [" + this.mapper.getClass().getName() + "] returned a null value.");
                    }
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ != null) {
                        this.onError(e_);
                    }
                    else {
                        this.s.request(1L);
                    }
                    return;
                }
                this.actual.onNext(v);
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
        
        @Override
        public CoreSubscriber<? super R> actual() {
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
        public R poll() {
            while (true) {
                final T v = this.s.poll();
                if (v != null) {
                    try {
                        return Objects.requireNonNull((R)this.mapper.apply(v));
                    }
                    catch (final Throwable t) {
                        final RuntimeException e_ = Operators.onNextPollError(v, t, this.currentContext());
                        if (e_ != null) {
                            throw e_;
                        }
                        continue;
                    }
                    break;
                }
                break;
            }
            return null;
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
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
    }
    
    static final class MapFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, InnerOperator<T, R>, QueueSubscription<R>
    {
        final ConditionalSubscriber<? super R> actual;
        final Function<? super T, ? extends R> mapper;
        boolean done;
        QueueSubscription<T> s;
        int sourceMode;
        
        MapFuseableConditionalSubscriber(final ConditionalSubscriber<? super R> actual, final Function<? super T, ? extends R> mapper) {
            this.actual = actual;
            this.mapper = mapper;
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
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = (QueueSubscription)s;
                this.actual.onSubscribe(this);
            }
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
                R v;
                try {
                    v = (R)this.mapper.apply(t);
                    if (v == null) {
                        throw new NullPointerException("The mapper [" + this.mapper.getClass().getName() + "] returned a null value.");
                    }
                }
                catch (final Throwable e) {
                    final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                    if (e_ != null) {
                        this.onError(e_);
                    }
                    else {
                        this.s.request(1L);
                    }
                    return;
                }
                this.actual.onNext(v);
            }
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.done) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return true;
            }
            try {
                final R v = (R)this.mapper.apply(t);
                if (v == null) {
                    throw new NullPointerException("The mapper [" + this.mapper.getClass().getName() + "] returned a null value.");
                }
                return this.actual.tryOnNext(v);
            }
            catch (final Throwable e) {
                final Throwable e_ = Operators.onNextError(t, e, this.actual.currentContext(), this.s);
                if (e_ != null) {
                    this.onError(e_);
                    return true;
                }
                return false;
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
        public CoreSubscriber<? super R> actual() {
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
        public R poll() {
            while (true) {
                final T v = this.s.poll();
                if (v != null) {
                    try {
                        return Objects.requireNonNull((R)this.mapper.apply(v));
                    }
                    catch (final Throwable t) {
                        final RuntimeException e_ = Operators.onNextPollError(v, t, this.currentContext());
                        if (e_ != null) {
                            throw e_;
                        }
                        continue;
                    }
                    break;
                }
                break;
            }
            return null;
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
            if ((requestedMode & 0x4) != 0x0) {
                return 0;
            }
            final int m = this.s.requestFusion(requestedMode);
            return this.sourceMode = m;
        }
        
        @Override
        public int size() {
            return this.s.size();
        }
    }
}
