// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFlatMapMaybePublisher<T, R> extends Flowable<R>
{
    final Publisher<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final boolean delayErrors;
    final int maxConcurrency;
    
    public FlowableFlatMapMaybePublisher(final Publisher<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final boolean delayError, final int maxConcurrency) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayError;
        this.maxConcurrency = maxConcurrency;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe(new FlowableFlatMapMaybe.FlatMapMaybeSubscriber<Object, Object>(s, this.mapper, this.delayErrors, this.maxConcurrency));
    }
}
