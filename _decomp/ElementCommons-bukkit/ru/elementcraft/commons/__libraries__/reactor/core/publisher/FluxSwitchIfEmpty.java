// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

final class FluxSwitchIfEmpty<T> extends InternalFluxOperator<T, T>
{
    final Publisher<? extends T> other;
    
    FluxSwitchIfEmpty(final Flux<? extends T> source, final Publisher<? extends T> other) {
        super(source);
        this.other = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)other, "other"));
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final SwitchIfEmptySubscriber<T> parent = new SwitchIfEmptySubscriber<T>(actual, this.other);
        actual.onSubscribe(parent);
        return (CoreSubscriber<? super T>)parent;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class SwitchIfEmptySubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Publisher<? extends T> other;
        boolean once;
        
        SwitchIfEmptySubscriber(final CoreSubscriber<? super T> actual, final Publisher<? extends T> other) {
            super(actual);
            this.other = other;
        }
        
        @Override
        public void onNext(final T t) {
            if (!this.once) {
                this.once = true;
            }
            this.actual.onNext((Object)t);
        }
        
        @Override
        public void onComplete() {
            if (!this.once) {
                this.once = true;
                this.other.subscribe(this);
            }
            else {
                this.actual.onComplete();
            }
        }
        
        @Override
        public Object scanUnsafe(final Scannable.Attr key) {
            if (key == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return super.scanUnsafe(key);
        }
    }
}
