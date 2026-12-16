// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableElementAt<T> extends AbstractFlowableWithUpstream<T, T>
{
    final long index;
    final T defaultValue;
    final boolean errorOnFewer;
    
    public FlowableElementAt(final Flowable<T> source, final long index, final T defaultValue, final boolean errorOnFewer) {
        super(source);
        this.index = index;
        this.defaultValue = defaultValue;
        this.errorOnFewer = errorOnFewer;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe(new ElementAtSubscriber<Object>((Subscriber<? super T>)s, this.index, (Object)this.defaultValue, this.errorOnFewer));
    }
    
    static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T>
    {
        private static final long serialVersionUID = 4066607327284737757L;
        final long index;
        final T defaultValue;
        final boolean errorOnFewer;
        Subscription upstream;
        long count;
        boolean done;
        
        ElementAtSubscriber(final Subscriber<? super T> actual, final long index, final T defaultValue, final boolean errorOnFewer) {
            super(actual);
            this.index = index;
            this.defaultValue = defaultValue;
            this.errorOnFewer = errorOnFewer;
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
            if (this.done) {
                return;
            }
            final long c = this.count;
            if (c == this.index) {
                this.done = true;
                this.upstream.cancel();
                this.complete(t);
                return;
            }
            this.count = c + 1L;
        }
        
        @Override
        public void onError(final Throwable t) {
            if (this.done) {
                RxJavaPlugins.onError(t);
                return;
            }
            this.done = true;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                final T v = this.defaultValue;
                if (v == null) {
                    if (this.errorOnFewer) {
                        this.downstream.onError(new NoSuchElementException());
                    }
                    else {
                        this.downstream.onComplete();
                    }
                }
                else {
                    this.complete(v);
                }
            }
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.upstream.cancel();
        }
    }
}
