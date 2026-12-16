// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Queue;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.ArrayDeque;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class FluxSkipLast<T> extends InternalFluxOperator<T, T>
{
    final int n;
    
    FluxSkipLast(final Flux<? extends T> source, final int n) {
        super(source);
        if (n < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + n);
        }
        this.n = n;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new SkipLastSubscriber<Object>(actual, this.n);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class SkipLastSubscriber<T> extends ArrayDeque<T> implements InnerOperator<T, T>
    {
        final CoreSubscriber<? super T> actual;
        final int n;
        Subscription s;
        
        SkipLastSubscriber(final CoreSubscriber<? super T> actual, final int n) {
            this.actual = actual;
            this.n = n;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (Operators.validate(this.s, s)) {
                this.s = s;
                this.actual.onSubscribe(this);
                s.request(this.n);
            }
        }
        
        @Override
        public void onNext(final T t) {
            if (this.size() == this.n) {
                this.actual.onNext(this.pollFirst());
            }
            this.offerLast(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.actual.onError(t);
            Operators.onDiscardQueueWithClear((Queue<Object>)this, this.actual.currentContext(), null);
        }
        
        @Override
        public void onComplete() {
            this.actual.onComplete();
            Operators.onDiscardQueueWithClear((Queue<Object>)this, this.actual.currentContext(), null);
        }
        
        @Nullable
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.PARENT) {
                return this.s;
            }
            if (key == Scannable.Attr.PREFETCH) {
                return this.n;
            }
            if (key == Scannable.Attr.BUFFERED) {
                return this.size();
            }
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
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
            Operators.onDiscardQueueWithClear((Queue<Object>)this, this.actual.currentContext(), null);
        }
    }
}
