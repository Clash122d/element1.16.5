// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableNever extends Flowable<Object>
{
    public static final Flowable<Object> INSTANCE;
    
    private FlowableNever() {
    }
    
    public void subscribeActual(final Subscriber<? super Object> s) {
        s.onSubscribe(EmptySubscription.INSTANCE);
    }
    
    static {
        INSTANCE = new FlowableNever();
    }
}
