// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class FlowableOnBackpressureLatest<T> extends AbstractFlowableWithUpstream<T, T>
{
    final Consumer<? super T> onDropped;
    
    public FlowableOnBackpressureLatest(final Flowable<T> source, final Consumer<? super T> onDropped) {
        super(source);
        this.onDropped = onDropped;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new BackpressureLatestSubscriber((Subscriber<? super Object>)s, (Consumer<? super Object>)this.onDropped));
    }
    
    static final class BackpressureLatestSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T>
    {
        private static final long serialVersionUID = 163080509307634843L;
        final Consumer<? super T> onDropped;
        
        BackpressureLatestSubscriber(final Subscriber<? super T> downstream, final Consumer<? super T> onDropped) {
            super(downstream);
            this.onDropped = onDropped;
        }
        
        @Override
        public void onNext(final T t) {
            final T oldValue = (T)this.current.getAndSet((R)t);
            if (this.onDropped != null && oldValue != null) {
                try {
                    this.onDropped.accept(oldValue);
                }
                catch (final Throwable ex) {
                    Exceptions.throwIfFatal(ex);
                    this.upstream.cancel();
                    this.downstream.onError(ex);
                }
            }
            this.drain();
        }
    }
}
