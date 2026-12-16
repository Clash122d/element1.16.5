// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

final class BlockingFirstSubscriber<T> extends BlockingSingleSubscriber<T>
{
    public BlockingFirstSubscriber(final Context context) {
        super(context);
    }
    
    @Override
    public void onNext(final T t) {
        if (this.value == null) {
            this.value = t;
            this.dispose();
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
        return "blockFirst";
    }
}
