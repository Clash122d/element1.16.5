// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoEmpty extends Mono<Object> implements Fuseable.ScalarCallable<Object>, SourceProducer<Object>
{
    static final Publisher<Object> INSTANCE;
    
    @Override
    public void subscribe(final CoreSubscriber<? super Object> actual) {
        Operators.complete(actual);
    }
    
    static <T> Mono<T> instance() {
        return (Mono)MonoEmpty.INSTANCE;
    }
    
    @Nullable
    @Override
    public Object call() throws Exception {
        return null;
    }
    
    @Nullable
    @Override
    public Object block(final Duration m) {
        return null;
    }
    
    @Nullable
    @Override
    public Object block() {
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
    
    static {
        INSTANCE = new MonoEmpty();
    }
}
