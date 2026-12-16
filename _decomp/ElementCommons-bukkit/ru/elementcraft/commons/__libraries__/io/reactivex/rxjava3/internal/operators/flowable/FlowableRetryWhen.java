// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.UnicastProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.SerializedSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;

public final class FlowableRetryWhen<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler;
    
    public FlowableRetryWhen(final Flowable<T> source, final Function<? super Flowable<Throwable>, ? extends Publisher<?>> handler) {
        super(source);
        this.handler = handler;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final SerializedSubscriber<T> z = new SerializedSubscriber<T>(s);
        final FlowableProcessor<Throwable> processor = UnicastProcessor.create(8).toSerialized();
        Publisher<?> when;
        try {
            when = Objects.requireNonNull((Publisher<?>)this.handler.apply(processor), "handler returned a null Publisher");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            EmptySubscription.error(ex, s);
            return;
        }
        final FlowableRepeatWhen.WhenReceiver<T, Throwable> receiver = new FlowableRepeatWhen.WhenReceiver<T, Throwable>((Publisher<T>)this.source);
        final RetryWhenSubscriber<T> subscriber = new RetryWhenSubscriber<T>(z, processor, receiver);
        s.onSubscribe(receiver.subscriber = (FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable>)subscriber);
        when.subscribe(receiver);
        receiver.onNext(0);
    }
    
    static final class RetryWhenSubscriber<T> extends FlowableRepeatWhen.WhenSourceSubscriber<T, Throwable>
    {
        private static final long serialVersionUID = -2680129890138081029L;
        
        RetryWhenSubscriber(final Subscriber<? super T> actual, final FlowableProcessor<Throwable> processor, final Subscription receiver) {
            super((Subscriber<? super Object>)actual, processor, receiver);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.again(t);
        }
        
        @Override
        public void onComplete() {
            this.receiver.cancel();
            this.downstream.onComplete();
        }
    }
}
