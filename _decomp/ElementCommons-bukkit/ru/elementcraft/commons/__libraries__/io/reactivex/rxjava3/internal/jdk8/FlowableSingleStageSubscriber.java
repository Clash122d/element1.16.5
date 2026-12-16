// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.NoSuchElementException;

public final class FlowableSingleStageSubscriber<T> extends FlowableStageSubscriber<T>
{
    final boolean hasDefault;
    final T defaultItem;
    
    public FlowableSingleStageSubscriber(final boolean hasDefault, final T defaultItem) {
        this.hasDefault = hasDefault;
        this.defaultItem = defaultItem;
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value != null) {
            this.value = null;
            this.completeExceptionally(new IllegalArgumentException("Sequence contains more than one element!"));
        }
        else {
            this.value = t;
        }
    }
    
    @Override
    public void onComplete() {
        if (!this.isDone()) {
            final T v = this.value;
            this.clear();
            if (v != null) {
                this.complete(v);
            }
            else if (this.hasDefault) {
                this.complete(this.defaultItem);
            }
            else {
                this.completeExceptionally(new NoSuchElementException());
            }
        }
    }
    
    @Override
    protected void afterSubscribe(final Subscription s) {
        s.request(2L);
    }
}
