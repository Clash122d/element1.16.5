// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;

public final class SingleFromCompletionStage<T> extends Single<T>
{
    final CompletionStage<T> stage;
    
    public SingleFromCompletionStage(final CompletionStage<T> stage) {
        this.stage = stage;
    }
    
    @Override
    protected void subscribeActual(final SingleObserver<? super T> observer) {
        final FlowableFromCompletionStage.BiConsumerAtomicReference<T> whenReference = new FlowableFromCompletionStage.BiConsumerAtomicReference<T>();
        final CompletionStageHandler<T> handler = new CompletionStageHandler<T>(observer, whenReference);
        whenReference.lazySet((BiConsumer<T, Throwable>)handler);
        observer.onSubscribe(handler);
        this.stage.whenComplete(whenReference);
    }
    
    static final class CompletionStageHandler<T> implements Disposable, BiConsumer<T, Throwable>
    {
        final SingleObserver<? super T> downstream;
        final FlowableFromCompletionStage.BiConsumerAtomicReference<T> whenReference;
        
        CompletionStageHandler(final SingleObserver<? super T> downstream, final FlowableFromCompletionStage.BiConsumerAtomicReference<T> whenReference) {
            this.downstream = downstream;
            this.whenReference = whenReference;
        }
        
        @Override
        public void accept(final T item, final Throwable error) {
            if (error != null) {
                this.downstream.onError(error);
            }
            else if (item != null) {
                this.downstream.onSuccess(item);
            }
            else {
                this.downstream.onError(new NullPointerException("The CompletionStage terminated with null."));
            }
        }
        
        @Override
        public void dispose() {
            this.whenReference.set(null);
        }
        
        @Override
        public boolean isDisposed() {
            return this.whenReference.get() == null;
        }
    }
}
