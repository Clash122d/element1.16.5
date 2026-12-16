// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Maybe;

public final class FlowableElementAtMaybePublisher<T> extends Maybe<T>
{
    final Publisher<T> source;
    final long index;
    
    public FlowableElementAtMaybePublisher(final Publisher<T> source, final long index) {
        this.source = source;
        this.index = index;
    }
    
    @Override
    protected void subscribeActual(final MaybeObserver<? super T> observer) {
        this.source.subscribe(new FlowableElementAtMaybe.ElementAtSubscriber<Object>(observer, this.index));
    }
}
