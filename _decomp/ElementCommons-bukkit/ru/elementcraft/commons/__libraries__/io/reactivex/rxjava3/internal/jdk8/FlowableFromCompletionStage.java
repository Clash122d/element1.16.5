// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class FlowableFromCompletionStage<T> extends Flowable<T>
{
    final CompletionStage<T> stage;
    
    public FlowableFromCompletionStage(final CompletionStage<T> stage) {
        this.stage = stage;
    }
    
    @Override
    protected void subscribeActual(final Subscriber<? super T> s) {
        final BiConsumerAtomicReference<T> whenReference = new BiConsumerAtomicReference<T>();
        final CompletionStageHandler<T> handler = new CompletionStageHandler<T>(s, whenReference);
        whenReference.lazySet((BiConsumer<T, Throwable>)handler);
        s.onSubscribe(handler);
        this.stage.whenComplete(whenReference);
    }
    
    static final class CompletionStageHandler<T> extends DeferredScalarSubscription<T> implements BiConsumer<T, Throwable>
    {
        private static final long serialVersionUID = 4665335664328839859L;
        final BiConsumerAtomicReference<T> whenReference;
        
        CompletionStageHandler(final Subscriber<? super T> downstream, final BiConsumerAtomicReference<T> whenReference) {
            super(downstream);
            this.whenReference = whenReference;
        }
        
        @Override
        public void accept(final T item, final Throwable error) {
            if (error != null) {
                this.downstream.onError(error);
            }
            else if (item != null) {
                this.complete(item);
            }
            else {
                this.downstream.onError(new NullPointerException("The CompletionStage terminated with null."));
            }
        }
        
        @Override
        public void cancel() {
            super.cancel();
            this.whenReference.set(null);
        }
    }
    
    static final class BiConsumerAtomicReference<T> extends AtomicReference<BiConsumer<T, Throwable>> implements BiConsumer<T, Throwable>
    {
        private static final long serialVersionUID = 45838553147237545L;
        
        @Override
        public void accept(final T t, final Throwable u) {
            final BiConsumer<T, Throwable> biConsumer = this.get();
            if (biConsumer != null) {
                biConsumer.accept(t, u);
            }
        }
    }
}
