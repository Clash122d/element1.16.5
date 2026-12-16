// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.CancellableQueueFuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromRunnable<T> extends Flowable<T> implements Supplier<T>
{
    final Runnable run;
    
    public FlowableFromRunnable(final Runnable run) {
        this.run = run;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> subscriber) {
        final CancellableQueueFuseable<T> qs = new CancellableQueueFuseable<T>();
        subscriber.onSubscribe(qs);
        if (!qs.isDisposed()) {
            try {
                this.run.run();
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                if (!qs.isDisposed()) {
                    subscriber.onError(ex);
                }
                else {
                    RxJavaPlugins.onError(ex);
                }
                return;
            }
            if (!qs.isDisposed()) {
                subscriber.onComplete();
            }
        }
    }
    
    @Override
    public T get() throws Throwable {
        this.run.run();
        return null;
    }
}
