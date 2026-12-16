// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.function.Function;

final class MonoOnErrorResume<T> extends InternalMonoOperator<T, T>
{
    final Function<? super Throwable, ? extends Publisher<? extends T>> nextFactory;
    
    MonoOnErrorResume(final Mono<? extends T> source, final Function<? super Throwable, ? extends Mono<? extends T>> nextFactory) {
        super(source);
        this.nextFactory = Objects.requireNonNull(nextFactory, "nextFactory");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return (CoreSubscriber<? super T>)new FluxOnErrorResume.ResumeSubscriber((CoreSubscriber<? super Object>)actual, this.nextFactory);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
