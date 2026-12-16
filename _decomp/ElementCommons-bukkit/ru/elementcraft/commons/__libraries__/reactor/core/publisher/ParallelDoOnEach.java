// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class ParallelDoOnEach<T> extends ParallelFlux<T> implements Scannable
{
    final ParallelFlux<T> source;
    final BiConsumer<Context, ? super T> onNext;
    final BiConsumer<Context, ? super Throwable> onError;
    final Consumer<Context> onComplete;
    
    ParallelDoOnEach(final ParallelFlux<T> source, @Nullable final BiConsumer<Context, ? super T> onNext, @Nullable final BiConsumer<Context, ? super Throwable> onError, @Nullable final Consumer<Context> onComplete) {
        this.source = ParallelFlux.from(source);
        this.onNext = onNext;
        this.onError = onError;
        this.onComplete = onComplete;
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
            final CoreSubscriber<? super T> subscriber = subscribers[i];
            final SignalPeek<T> signalPeek = new DoOnEachSignalPeek(subscriber.currentContext());
            if (conditional) {
                parents[i] = new FluxPeekFuseable.PeekConditionalSubscriber<Object>((Fuseable.ConditionalSubscriber)subscriber, signalPeek);
            }
            else {
                parents[i] = new FluxPeek.PeekSubscriber<Object>(subscriber, signalPeek);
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
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.PARENT) {
            return this.source;
        }
        if (key == Attr.PREFETCH) {
            return this.getPrefetch();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    private class DoOnEachSignalPeek implements SignalPeek<T>
    {
        Consumer<? super T> onNextCall;
        Consumer<? super Throwable> onErrorCall;
        Runnable onCompleteCall;
        
        public DoOnEachSignalPeek(final Context ctx) {
            this.onNextCall = ((ParallelDoOnEach.this.onNext != null) ? (v -> ParallelDoOnEach.this.onNext.accept(ctx, (Object)v)) : null);
            this.onErrorCall = ((ParallelDoOnEach.this.onError != null) ? (e -> ParallelDoOnEach.this.onError.accept(ctx, e)) : null);
            this.onCompleteCall = ((ParallelDoOnEach.this.onComplete != null) ? (() -> ParallelDoOnEach.this.onComplete.accept(ctx)) : null);
        }
        
        @Override
        public Consumer<? super Subscription> onSubscribeCall() {
            return null;
        }
        
        @Override
        public Consumer<? super T> onNextCall() {
            return this.onNextCall;
        }
        
        @Override
        public Consumer<? super Throwable> onErrorCall() {
            return this.onErrorCall;
        }
        
        @Override
        public Runnable onCompleteCall() {
            return this.onCompleteCall;
        }
        
        @Override
        public Runnable onAfterTerminateCall() {
            return null;
        }
        
        @Override
        public LongConsumer onRequestCall() {
            return null;
        }
        
        @Override
        public Runnable onCancelCall() {
            return null;
        }
        
        @Override
        public Object scanUnsafe(final Attr key) {
            return null;
        }
    }
}
