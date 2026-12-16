// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.processors.FlowableProcessor;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

final class FlowableWindowSubscribeIntercept<T> extends Flowable<T>
{
    final FlowableProcessor<T> window;
    final AtomicBoolean once;
    
    FlowableWindowSubscribeIntercept(final FlowableProcessor<T> source) {
        this.window = source;
        this.once = new AtomicBoolean();
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.window.subscribe(s);
        this.once.set(true);
    }
    
    boolean tryAbandon() {
        return !this.once.get() && this.once.compareAndSet(false, true);
    }
}
