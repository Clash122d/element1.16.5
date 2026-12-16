// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

final class BlockingLastSubscriber<T> extends BlockingSingleSubscriber<T>
{
    public BlockingLastSubscriber(final Context context) {
        super(context);
    }
    
    @Override
    public void onNext(final T t) {
        this.value = t;
    }
    
    @Override
    public void onError(final Throwable t) {
        this.value = null;
        this.error = t;
        this.countDown();
    }
    
    @Override
    public String stepName() {
        return "blockLast";
    }
}
