// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromPublisher<T> extends Flowable<T>
{
    final Publisher<? extends T> publisher;
    
    public FlowableFromPublisher(final Publisher<? extends T> publisher) {
        this.publisher = publisher;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.publisher.subscribe(s);
    }
}
