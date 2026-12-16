// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.ScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators.ScalarSupplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableJust<T> extends Flowable<T> implements ScalarSupplier<T>
{
    private final T value;
    
    public FlowableJust(final T value) {
        this.value = value;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        s.onSubscribe(new ScalarSubscription<Object>(s, this.value));
    }
    
    @Override
    public T get() {
        return this.value;
    }
}
