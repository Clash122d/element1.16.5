// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxDetach<T> extends InternalFluxOperator<T, T>
{
    FluxDetach(final Flux<? extends T> source) {
        super(source);
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new DetachSubscriber<Object>(actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class DetachSubscriber<T> implements InnerOperator<T, T>
    {
        CoreSubscriber<? super T> actual;
        Subscription s;
        
        DetachSubscriber(final CoreSubscriber<? super T> actual) {
            this.actual = actual;
        }
        
        @Override
        public Context currentContext() {
            return (this.actual == null) ? Context.empty() : this.actual.currentContext();
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.TERMINATED) {
                return this.actual == null;
            }
            if (key == Scannable.Attr.CANCELLED) {
                return this.actual == null && this.s == null;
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
            final Subscriber<? super T> a = this.actual;
            if (a != null) {
                a.onNext(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            final Subscriber<? super T> a = this.actual;
            if (a != null) {
                this.actual = null;
                this.s = null;
                a.onError(t);
            }
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public void onComplete() {
            final Subscriber<? super T> a = this.actual;
            if (a != null) {
                this.actual = null;
                this.s = null;
                a.onComplete();
            }
        }
        
        @Override
        public void request(final long n) {
            final Subscription a = this.s;
            if (a != null) {
                a.request(n);
            }
        }
        
        @Override
        public void cancel() {
            final Subscription a = this.s;
            if (a != null) {
                this.actual = null;
                this.s = null;
                a.cancel();
            }
        }
    }
}
