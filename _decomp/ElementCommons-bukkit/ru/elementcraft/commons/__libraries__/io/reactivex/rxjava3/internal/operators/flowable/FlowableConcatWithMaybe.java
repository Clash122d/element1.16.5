// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.MaybeSource;

public final class FlowableConcatWithMaybe<T> extends AbstractFlowableWithUpstream<T, T>
{
    final MaybeSource<? extends T> other;
    
    public FlowableConcatWithMaybe(final Flowable<T> source, final MaybeSource<? extends T> other) {
        super(source);
        this.other = other;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        this.source.subscribe((FlowableSubscriber<? super T>)new ConcatWithSubscriber((Subscriber<? super Object>)s, this.other));
    }
    
    static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements MaybeObserver<T>
    {
        private static final long serialVersionUID = -7346385463600070225L;
        final AtomicReference<Disposable> otherDisposable;
        MaybeSource<? extends T> other;
        boolean inMaybe;
        
        ConcatWithSubscriber(final Subscriber<? super T> actual, final MaybeSource<? extends T> other) {
            super(actual);
            this.other = other;
            this.otherDisposable = new AtomicReference<Disposable>();
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            DisposableHelper.setOnce(this.otherDisposable, d);
        }
        
        @Override
        public void onNext(final T t) {
            ++this.produced;
            this.downstream.onNext((Object)t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.downstream.onError(t);
        }
        
        @Override
        public void onSuccess(final T t) {
            this.complete(t);
        }
        
        @Override
        public void onComplete() {
            if (this.inMaybe) {
                this.downstream.onComplete();
            }
            else {
                this.inMaybe = true;
                this.upstream = SubscriptionHelper.CANCELLED;
                final MaybeSource<? extends T> ms = this.other;
                this.other = null;
                ms.subscribe(this);
            }
        }
        
        @Override
        public void cancel() {
            super.cancel();
            DisposableHelper.dispose(this.otherDisposable);
        }
    }
}
