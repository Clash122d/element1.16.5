// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.Future;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

final class MonoCompletionStage<T> extends Mono<T> implements Scannable
{
    final CompletionStage<? extends T> future;
    final boolean suppressCancellation;
    
    MonoCompletionStage(final CompletionStage<? extends T> future, final boolean suppressCancellation) {
        this.future = Objects.requireNonNull(future, "future");
        this.suppressCancellation = suppressCancellation;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final CoreSubscriber<? super T> wrapped = Operators.restoreContextOnSubscriberIfAutoCPEnabled(this, (CoreSubscriber<? super Object>)actual);
        wrapped.onSubscribe(new MonoCompletionStageSubscription<Object>(wrapped, this.future, this.suppressCancellation));
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.ASYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static class MonoCompletionStageSubscription<T> implements InnerProducer<T>, BiFunction<T, Throwable, Void>
    {
        final CoreSubscriber<? super T> actual;
        final CompletionStage<? extends T> future;
        final boolean suppressCancellation;
        volatile int requestedOnce;
        static final AtomicIntegerFieldUpdater<MonoCompletionStageSubscription> REQUESTED_ONCE;
        volatile boolean cancelled;
        
        MonoCompletionStageSubscription(final CoreSubscriber<? super T> actual, final CompletionStage<? extends T> future, final boolean suppressCancellation) {
            this.actual = actual;
            this.future = future;
            this.suppressCancellation = suppressCancellation;
        }
        
        @Override
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }
        
        @Override
        public Void apply(@Nullable final T value, @Nullable final Throwable e) {
            final CoreSubscriber<? super T> actual = this.actual;
            if (this.cancelled) {
                final Context ctx = actual.currentContext();
                if (e == null || e instanceof CancellationException) {
                    Operators.onDiscard(value, ctx);
                }
                else {
                    Operators.onErrorDropped(e, ctx);
                    Operators.onDiscard(value, ctx);
                }
                return null;
            }
            try {
                if (e instanceof CompletionException) {
                    actual.onError(e.getCause());
                }
                else if (e != null) {
                    actual.onError(e);
                }
                else if (value != null) {
                    actual.onNext(value);
                    actual.onComplete();
                }
                else {
                    actual.onComplete();
                }
            }
            catch (final Throwable e2) {
                Operators.onErrorDropped(e2, actual.currentContext());
                throw Exceptions.bubble(e2);
            }
            return null;
        }
        
        @Override
        public void request(final long n) {
            if (this.cancelled) {
                return;
            }
            if (this.requestedOnce == 1 || !MonoCompletionStageSubscription.REQUESTED_ONCE.compareAndSet(this, 0, 1)) {
                return;
            }
            this.future.handle((BiFunction<? super T, Throwable, ?>)this);
        }
        
        @Override
        public void cancel() {
            this.cancelled = true;
            final CompletionStage<? extends T> future = this.future;
            if (!this.suppressCancellation && future instanceof Future) {
                try {
                    ((Future)future).cancel(true);
                }
                catch (final Throwable t) {
                    Operators.onErrorDropped(t, this.actual.currentContext());
                }
            }
        }
        
        static {
            REQUESTED_ONCE = AtomicIntegerFieldUpdater.newUpdater(MonoCompletionStageSubscription.class, "requestedOnce");
        }
    }
}
