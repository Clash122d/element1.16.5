// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.mixed;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class FlowableSwitchMapCompletablePublisher<T> extends Completable
{
    final Publisher<T> source;
    final Function<? super T, ? extends CompletableSource> mapper;
    final boolean delayErrors;
    
    public FlowableSwitchMapCompletablePublisher(final Publisher<T> source, final Function<? super T, ? extends CompletableSource> mapper, final boolean delayErrors) {
        this.source = source;
        this.mapper = mapper;
        this.delayErrors = delayErrors;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        this.source.subscribe(new FlowableSwitchMapCompletable.SwitchMapCompletableObserver<Object>(observer, this.mapper, this.delayErrors));
    }
}
