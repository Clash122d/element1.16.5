// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxContextWrite<T> extends InternalFluxOperator<T, T> implements Fuseable
{
    final Function<Context, Context> doOnContext;
    
    FluxContextWrite(final Flux<? extends T> source, final Function<Context, Context> doOnContext) {
        super(source);
        this.doOnContext = Objects.requireNonNull(doOnContext, "doOnContext");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Context c = this.doOnContext.apply(actual.currentContext());
        return new ContextWriteSubscriber<Object>(actual, c);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ContextWriteSubscriber<T> implements ConditionalSubscriber<T>, InnerOperator<T, T>, QueueSubscription<T>
    {
        final CoreSubscriber<? super T> actual;
        final ConditionalSubscriber<? super T> actualConditional;
        final Context context;
        QueueSubscription<T> qs;
        Subscription s;
        
        ContextWriteSubscriber(final CoreSubscriber<? super T> actual, final Context context) {
            this.actual = actual;
            this.context = context;
            if (actual instanceof ConditionalSubscriber) {
                this.actualConditional = (ConditionalSubscriber)actual;
            }
            else {
                this.actualConditional = null;
            }
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
        
        @Override
        public Context currentContext() {
            return this.context;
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
            this.actual.onNext(t);
        }
        
        @Override
        public boolean tryOnNext(final T t) {
            if (this.actualConditional != null) {
                return this.actualConditional.tryOnNext(t);
            }
            this.actual.onNext(t);
            return true;
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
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
            this.s.cancel();
        }
        
        @Override
        public int requestFusion(final int requestedMode) {
            if (this.qs == null) {
                return 0;
            }
            return this.qs.requestFusion(requestedMode);
        }
        
        @Nullable
        @Override
        public T poll() {
            if (this.qs != null) {
                return this.qs.poll();
            }
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.qs == null || this.qs.isEmpty();
        }
        
        @Override
        public void clear() {
            if (this.qs != null) {
                this.qs.clear();
            }
        }
        
        @Override
        public int size() {
            return (this.qs != null) ? this.qs.size() : 0;
        }
    }
}
