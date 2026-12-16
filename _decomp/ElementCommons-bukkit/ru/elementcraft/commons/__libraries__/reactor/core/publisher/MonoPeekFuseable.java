// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.LongConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoPeekFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable, SignalPeek<T>
{
    final Consumer<? super Subscription> onSubscribeCall;
    final Consumer<? super T> onNextCall;
    final LongConsumer onRequestCall;
    final Runnable onCancelCall;
    
    MonoPeekFuseable(final Mono<? extends T> source, @Nullable final Consumer<? super Subscription> onSubscribeCall, @Nullable final Consumer<? super T> onNextCall, @Nullable final LongConsumer onRequestCall, @Nullable final Runnable onCancelCall) {
        super(source);
        this.onSubscribeCall = onSubscribeCall;
        this.onNextCall = onNextCall;
        this.onRequestCall = onRequestCall;
        this.onCancelCall = onCancelCall;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        if (actual instanceof ConditionalSubscriber) {
            return new FluxPeekFuseable.PeekFuseableConditionalSubscriber<Object>((ConditionalSubscriber)actual, this);
        }
        return new FluxPeekFuseable.PeekFuseableSubscriber<Object>(actual, this);
    }
    
    @Nullable
    @Override
    public Consumer<? super Subscription> onSubscribeCall() {
        return this.onSubscribeCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super T> onNextCall() {
        return this.onNextCall;
    }
    
    @Nullable
    @Override
    public Consumer<? super Throwable> onErrorCall() {
        return null;
    }
    
    @Nullable
    @Override
    public Runnable onCompleteCall() {
        return null;
    }
    
    @Nullable
    @Override
    public Runnable onAfterTerminateCall() {
        return null;
    }
    
    @Nullable
    @Override
    public LongConsumer onRequestCall() {
        return this.onRequestCall;
    }
    
    @Nullable
    @Override
    public Runnable onCancelCall() {
        return this.onCancelCall;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
