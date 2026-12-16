// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableTakePublisher<T> extends Flowable<T>
{
    final Publisher<T> source;
    final long limit;
    
    public FlowableTakePublisher(final Publisher<T> source, final long limit) {
        this.source = source;
        this.limit = limit;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new FlowableTake.TakeSubscriber<Object>(s, this.limit));
    }
}
