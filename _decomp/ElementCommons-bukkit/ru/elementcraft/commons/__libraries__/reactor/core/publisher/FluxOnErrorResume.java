// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class FluxOnErrorResume<T> extends InternalFluxOperator<T, T>
{
    final Function<? super Throwable, ? extends Publisher<? extends T>> nextFactory;
    
    FluxOnErrorResume(final Flux<? extends T> source, final Function<? super Throwable, ? extends Publisher<? extends T>> nextFactory) {
        super(source);
        this.nextFactory = Objects.requireNonNull(nextFactory, "nextFactory");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new ResumeSubscriber((CoreSubscriber<? super Object>)actual, this.nextFactory);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static final class ResumeSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T>
    {
        final Function<? super Throwable, ? extends Publisher<? extends T>> nextFactory;
        boolean second;
        
        ResumeSubscriber(final CoreSubscriber<? super T> actual, final Function<? super Throwable, ? extends Publisher<? extends T>> nextFactory) {
            super(actual);
            this.nextFactory = nextFactory;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (!this.second) {
                this.actual.onSubscribe(this);
            }
            this.set(s);
        }
        
        @Override
        public void onNext(final T t) {
            this.actual.onNext((Object)t);
            if (!this.second) {
                this.producedOne();
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            if (!this.second) {
                this.second = true;
                Publisher<? extends T> p;
                try {
                    p = (Publisher<? extends T>)Operators.toFluxOrMono((Publisher<Object>)Objects.requireNonNull((Publisher<T>)this.nextFactory.apply(t), "The nextFactory returned a null Publisher"));
                }
                catch (final Throwable e) {
                    Throwable _e = Operators.onOperatorError(e, this.actual.currentContext());
                    _e = Exceptions.addSuppressed(_e, t);
                    this.actual.onError(_e);
                    return;
                }
                p.subscribe(this);
            }
            else {
                this.actual.onError(t);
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
