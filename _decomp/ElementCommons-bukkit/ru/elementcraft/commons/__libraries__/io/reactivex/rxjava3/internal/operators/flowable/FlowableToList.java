// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import java.util.Collection;

public final class FlowableToList<T, U extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, U>
{
    final Supplier<U> collectionSupplier;
    
    public FlowableToList(final Flowable<T> source, final Supplier<U> collectionSupplier) {
        super(source);
        this.collectionSupplier = collectionSupplier;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super U> s) {
        U coll;
        try {
            coll = ExceptionHelper.nullCheck(this.collectionSupplier.get(), "The collectionSupplier returned a null Collection.");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        this.source.subscribe(new ToListSubscriber<Object, Object>(s, coll));
    }
    
    static final class ToListSubscriber<T, U extends Collection<? super T>> extends DeferredScalarSubscription<U> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = -8134157938864266736L;
        Subscription upstream;
        
        ToListSubscriber(final Subscriber<? super U> actual, final U collection) {
            super(actual);
            this.value = (T)collection;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
        
        @Override
        public void onNext(final T t) {
            final U v = (U)this.value;
            if (v != null) {
                v.add(t);
            }
        }
        
        @Override
        public void onError(final Throwable t) {
            this.value = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            this.complete((U)this.value);
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }
}
