// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import java.util.concurrent.Callable;

final class FluxCallable<T> extends Flux<T> implements Callable<T>, Fuseable, SourceProducer<T>
{
    final Callable<T> callable;
    
    FluxCallable(final Callable<T> callable) {
        this.callable = callable;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        actual.onSubscribe(new MonoCallable.MonoCallableSubscription<Object>(actual, this.callable));
    }
    
    @Nullable
    @Override
    public T call() throws Exception {
        return this.callable.call();
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
