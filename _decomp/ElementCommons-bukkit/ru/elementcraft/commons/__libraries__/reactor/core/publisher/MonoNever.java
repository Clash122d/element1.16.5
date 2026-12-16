// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;

final class MonoNever extends Mono<Object> implements SourceProducer<Object>
{
    static final Mono<Object> INSTANCE;
    
    @Override
    public void subscribe(final CoreSubscriber<? super Object> actual) {
        actual.onSubscribe(Operators.emptySubscription());
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static <T> Mono<T> instance() {
        return (Mono<T>)MonoNever.INSTANCE;
    }
    
    static {
        INSTANCE = new MonoNever();
    }
}
