// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ErrorMode;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableConcatMapMaybePublisher<T, R> extends Flowable<R>
{
    final Publisher<T> source;
    final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
    final ErrorMode errorMode;
    final int prefetch;
    
    public FlowableConcatMapMaybePublisher(final Publisher<T> source, final Function<? super T, ? extends MaybeSource<? extends R>> mapper, final ErrorMode errorMode, final int prefetch) {
        this.source = source;
        this.mapper = mapper;
        this.errorMode = errorMode;
        this.prefetch = prefetch;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super R> s) {
        this.source.subscribe((Subscriber<? super T>)new FlowableConcatMapMaybe.ConcatMapMaybeSubscriber((Subscriber<? super Object>)s, (Function<? super Object, ? extends MaybeSource<?>>)this.mapper, this.prefetch, this.errorMode));
    }
}
