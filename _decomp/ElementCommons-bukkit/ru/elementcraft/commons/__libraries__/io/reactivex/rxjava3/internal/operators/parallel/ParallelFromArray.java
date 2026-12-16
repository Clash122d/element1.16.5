// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel.ParallelFlowable;

public final class ParallelFromArray<T> extends ParallelFlowable<T>
{
    final Publisher<T>[] sources;
    
    public ParallelFromArray(final Publisher<T>[] sources) {
        this.sources = sources;
    }
    
    @Override
    public int parallelism() {
        return this.sources.length;
    }
    
    @Override
    public void subscribe(Subscriber<? super T>[] subscribers) {
        subscribers = RxJavaPlugins.onSubscribe((ParallelFlowable<Object>)this, (Subscriber<? super Object>[])subscribers);
        if (!this.validate(subscribers)) {
            return;
        }
        for (int n = subscribers.length, i = 0; i < n; ++i) {
            this.sources[i].subscribe(subscribers[i]);
        }
    }
}
