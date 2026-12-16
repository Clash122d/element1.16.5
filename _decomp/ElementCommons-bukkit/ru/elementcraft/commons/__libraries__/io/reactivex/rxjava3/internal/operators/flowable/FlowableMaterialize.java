// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Notification;

public final class FlowableMaterialize<T> extends AbstractFlowableWithUpstream<T, Notification<T>>
{
    public FlowableMaterialize(final Flowable<T> source) {
        super(source);
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super Notification<T>> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new MaterializeSubscriber((Subscriber<? super Notification<Object>>)s));
    }
    
    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, Notification<T>>
    {
        private static final long serialVersionUID = -3740826063558713822L;
        
        MaterializeSubscriber(final Subscriber<? super Notification<T>> downstream) {
            super(downstream);
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext((Object)Notification.createOnNext(t));
        }
        
        @Override
        public void onError(final Throwable t) {
            this.complete(Notification.createOnError(t));
        }
        
        @Override
        public void onComplete() {
            this.complete(Notification.createOnComplete());
        }
        
        @Override
        protected void onDrop(final Notification<T> n) {
            if (n.isOnError()) {
                RxJavaPlugins.onError(n.getError());
            }
        }
    }
}
