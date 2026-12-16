// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.Callable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromCallable<T> extends Flowable<T> implements Supplier<T>
{
    final Callable<? extends T> callable;
    
    public FlowableFromCallable(final Callable<? extends T> callable) {
        this.callable = callable;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        final DeferredScalarSubscription<T> deferred = new DeferredScalarSubscription<T>(s);
        s.onSubscribe(deferred);
        T t;
        try {
            t = Objects.requireNonNull((T)this.callable.call(), "The callable returned a null value");
        }
        catch (final Throwable ex) {
            Exceptions.throwIfFatal(ex);
            if (deferred.isCancelled()) {
                RxJavaPlugins.onError(ex);
            }
            else {
                s.onError(ex);
            }
            return;
        }
        deferred.complete(t);
    }
    
    @Override
    public T get() throws Throwable {
        return Objects.requireNonNull((T)this.callable.call(), "The callable returned a null value");
    }
}
