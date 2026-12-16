// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.CompletableObserver;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;

public final class CompletableFromCompletionStage<T> extends Completable
{
    final CompletionStage<T> stage;
    
    public CompletableFromCompletionStage(final CompletionStage<T> stage) {
        this.stage = stage;
    }
    
    @Override
    protected void subscribeActual(final CompletableObserver observer) {
        final FlowableFromCompletionStage.BiConsumerAtomicReference<Object> whenReference = new FlowableFromCompletionStage.BiConsumerAtomicReference<Object>();
        final CompletionStageHandler<Object> handler = new CompletionStageHandler<Object>(observer, whenReference);
        whenReference.lazySet(handler);
        observer.onSubscribe(handler);
        this.stage.whenComplete(whenReference);
    }
    
    static final class CompletionStageHandler<T> implements Disposable, BiConsumer<T, Throwable>
    {
        final CompletableObserver downstream;
        final FlowableFromCompletionStage.BiConsumerAtomicReference<T> whenReference;
        
        CompletionStageHandler(final CompletableObserver downstream, final FlowableFromCompletionStage.BiConsumerAtomicReference<T> whenReference) {
            this.downstream = downstream;
            this.whenReference = whenReference;
        }
        
        @Override
        public void accept(final T item, final Throwable error) {
            if (error != null) {
                this.downstream.onError(error);
            }
            else {
                this.downstream.onComplete();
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
