// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import java.util.NoSuchElementException;

public final class ObservableFirstStageObserver<T> extends ObservableStageObserver<T>
{
    final boolean hasDefault;
    final T defaultItem;
    
    public ObservableFirstStageObserver(final boolean hasDefault, final T defaultItem) {
        this.hasDefault = hasDefault;
        this.defaultItem = defaultItem;
    }
    
    @Override
    public void onNext(final T t) {
        this.complete(t);
    }
    
    @Override
    public void onComplete() {
        if (!this.isDone()) {
            this.clear();
            if (this.hasDefault) {
                this.complete(this.defaultItem);
            }
            else {
                this.completeExceptionally(new NoSuchElementException());
            }
        }
    }
}
