// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableEmpty extends Flowable<Object> implements ScalarSupplier<Object>
{
    public static final Flowable<Object> INSTANCE;
    
    private FlowableEmpty() {
    }
    
    public void subscribeActual(final Subscriber<? super Object> s) {
        EmptySubscription.complete(s);
    }
    
    @Override
    public Object get() {
        return null;
    }
    
    static {
        INSTANCE = new FlowableEmpty();
    }
}
