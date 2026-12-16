// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.CompositeException;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableUsing<T, D> extends Flowable<T>
{
    final Supplier<? extends D> resourceSupplier;
    final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier;
    final Consumer<? super D> disposer;
    final boolean eager;
    
    public FlowableUsing(final Supplier<? extends D> resourceSupplier, final Function<? super D, ? extends Publisher<? extends T>> sourceSupplier, final Consumer<? super D> disposer, final boolean eager) {
        this.resourceSupplier = resourceSupplier;
        this.sourceSupplier = sourceSupplier;
        this.disposer = disposer;
        this.eager = eager;
    }
    
    public void subscribeActual(final Subscriber<? super T> s) {
        D resource;
        try {
            resource = (D)this.resourceSupplier.get();
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptySubscription.error(e, s);
            return;
        }
        Publisher<? extends T> source;
        try {
            source = Objects.requireNonNull((Publisher<? extends T>)this.sourceSupplier.apply(resource), "The sourceSupplier returned a null Publisher");
        }
        catch (final Throwable e2) {
            Exceptions.throwIfFatal(e2);
            try {
                this.disposer.accept(resource);
            }
            catch (final Throwable ex) {
                Exceptions.throwIfFatal(ex);
                EmptySubscription.error(new CompositeException(new Throwable[] { e2, ex }), s);
                return;
            }
            EmptySubscription.error(e2, s);
            return;
        }
        final UsingSubscriber<T, D> us = new UsingSubscriber<T, D>(s, resource, this.disposer, this.eager);
        source.subscribe(us);
    }
    
    static final class UsingSubscriber<T, D> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription
    {
        private static final long serialVersionUID = 5904473792286235046L;
        final Subscriber<? super T> downstream;
        final D resource;
        final Consumer<? super D> disposer;
        final boolean eager;
        Subscription upstream;
        
        UsingSubscriber(final Subscriber<? super T> actual, final D resource, final Consumer<? super D> disposer, final boolean eager) {
            this.downstream = actual;
            this.resource = resource;
            this.disposer = disposer;
            this.eager = eager;
        }
        
        @Override
        public void onSubscribe(final Subscription s) {
            if (SubscriptionHelper.validate(this.upstream, s)) {
                this.upstream = s;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void onNext(final T t) {
            this.downstream.onNext(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.eager) {
                Throwable innerError = null;
                if (this.compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        innerError = e;
                    }
                }
                if (innerError != null) {
                    this.downstream.onError(new CompositeException(new Throwable[] { t, innerError }));
                }
                else {
                    this.downstream.onError(t);
                }
            }
            else {
                this.downstream.onError(t);
                this.disposeResource();
            }
        }
        
        @Override
        public void onComplete() {
            if (this.eager) {
                if (this.compareAndSet(false, true)) {
                    try {
                        this.disposer.accept(this.resource);
                    }
                    catch (final Throwable e) {
                        Exceptions.throwIfFatal(e);
                        this.downstream.onError(e);
                        return;
                    }
                }
                this.downstream.onComplete();
            }
            else {
                this.downstream.onComplete();
                this.disposeResource();
            }
        }
        
        @Override
        public void request(final long n) {
            this.upstream.request(n);
        }
        
        @Override
        public void cancel() {
            if (this.eager) {
                this.disposeResource();
                this.upstream.cancel();
                this.upstream = SubscriptionHelper.CANCELLED;
            }
            else {
                this.upstream.cancel();
                this.upstream = SubscriptionHelper.CANCELLED;
                this.disposeResource();
            }
        }
        
        void disposeResource() {
            if (this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                }
                catch (final Throwable e) {
                    Exceptions.throwIfFatal(e);
                    RxJavaPlugins.onError(e);
                }
            }
        }
    }
}
