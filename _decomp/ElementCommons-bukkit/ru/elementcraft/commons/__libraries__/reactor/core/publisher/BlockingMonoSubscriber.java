// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

final class BlockingMonoSubscriber<T> extends BlockingSingleSubscriber<T>
{
    public BlockingMonoSubscriber(final Context context) {
        super(context);
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value == null) {
            this.value = t;
            this.countDown();
        }
    }
    
    @Override
    public void onError(final Throwable t) {
        if (this.value == null) {
            this.error = t;
        }
        this.countDown();
    }
    
    @Override
    public String stepName() {
        return "block";
    }
}
