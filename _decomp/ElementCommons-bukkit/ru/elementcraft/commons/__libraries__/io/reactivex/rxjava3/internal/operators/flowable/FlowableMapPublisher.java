// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableMapPublisher<T, U> extends Flowable<U>
{
    final Publisher<T> source;
    final Function<? super T, ? extends U> mapper;
    
    public FlowableMapPublisher(final Publisher<T> source, final Function<? super T, ? extends U> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super U> s) {
        this.source.subscribe(new FlowableMap.MapSubscriber<Object, Object>(s, this.mapper));
    }
}
