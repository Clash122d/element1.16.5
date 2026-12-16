// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxEmpty extends Flux<Object> implements Fuseable.ScalarCallable<Object>, SourceProducer<Object>
{
    private static final Flux<Object> INSTANCE;
    
    private FluxEmpty() {
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Object> actual) {
        Operators.complete(actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    public static <T> Flux<T> instance() {
        return (Flux<T>)FluxEmpty.INSTANCE;
    }
    
    @Nullable
    @Override
    public Object call() throws Exception {
        return null;
    }
    
    static {
        INSTANCE = new FluxEmpty();
    }
}
