// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;

final class ParallelPeek<T> extends ParallelFlux<T> implements SignalPeek<T>
{
    final ParallelFlux<T> source;
    final Consumer<? super T> onNext;
    final Consumer<? super T> onAfterNext;
    final Consumer<? super Throwable> onError;
    final Runnable onComplete;
    final Runnable onAfterTerminated;
    final Consumer<? super Subscription> onSubscribe;
    final LongConsumer onRequest;
    final Runnable onCancel;
    
    ParallelPeek(final ParallelFlux<T> source, @Nullable final Consumer<? super T> onNext, @Nullable final Consumer<? super T> onAfterNext, @Nullable final Consumer<? super Throwable> onError, @Nullable final Runnable onComplete, @Nullable final Runnable onAfterTerminated, @Nullable final Consumer<? super Subscription> onSubscribe, @Nullable final LongConsumer onRequest, @Nullable final Runnable onCancel) {
        this.source = ParallelFlux.from(source);
        this.onNext = onNext;
        this.onAfterNext = onAfterNext;
        this.onError = onError;
        this.onComplete = onComplete;
        this.onAfterTerminated = onAfterTerminated;
        this.onSubscribe = onSubscribe;
        this.onRequest = onRequest;
        this.onCancel = onCancel;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T>[] subscribers) {
        if (!this.validate(subscribers)) {
            return;
        }
        final int n = subscribers.length;
        final CoreSubscriber<? super T>[] parents = new CoreSubscriber[n];
        final boolean conditional = subscribers[0] instanceof Fuseable.ConditionalSubscriber;
        for (int i = 0; i < n; ++i) {
            if (conditional) {
                parents[i] = new FluxPeekFuseable.PeekConditionalSubscriber<Object>((Fuseable.ConditionalSubscriber)subscribers[i], this);
            }
            else {
                parents[i] = new FluxPeek.PeekSubscriber<Object>(subscribers[i], this);
            }
        }
        this.source.subscribe(parents);
    }
    
    @Override
    public int parallelism() {
        return this.source.parallelism();
    }
    
    @Override
    public int getPrefetch() {
        return this.source.getPrefetch();
    }
    
    @Nullable
    @Override
    public Consumer<? super Subscription> onSubscribeCall() {
        return this.onSubscribe;
    }
    
    @Nullable
    @Override
    public Consumer<? super T> onNextCall() {
        return this.onNext;
    }
    
    @Nullable
    @Override
    public Consumer<? super Throwable> onErrorCall() {
        return this.onError;
    }
    
    @Nullable
    @Override
    public Runnable onCompleteCall() {
        return this.onComplete;
    }
    
    @Override
    public Runnable onAfterTerminateCall() {
        return this.onAfterTerminated;
    }
    
    @Nullable
    @Override
    public LongConsumer onRequestCall() {
        return this.onRequest;
    }
    
    @Nullable
    @Override
    public Runnable onCancelCall() {
        return this.onCancel;
    }
    
    @Nullable
    @Override
    public Consumer<? super T> onAfterNextCall() {
        return this.onAfterNext;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return this.source;
        }
        if (key == Scannable.Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
}
