// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.util.retry.Retry;

final class MonoRetryWhen<T> extends InternalMonoOperator<T, T>
{
    final Retry whenSourceFactory;
    
    MonoRetryWhen(final Mono<? extends T> source, final Retry whenSourceFactory) {
        super(Mono.fromDirect((Publisher<? extends I>)source));
        this.whenSourceFactory = Objects.requireNonNull(whenSourceFactory, "whenSourceFactory");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        FluxRetryWhen.subscribe((CoreSubscriber<? super Object>)actual, this.whenSourceFactory, (CorePublisher<?>)this.source);
        return null;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
