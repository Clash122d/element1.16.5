// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;

final class MonoDefer<T> extends Mono<T> implements SourceProducer<T>
{
    final Supplier<? extends Mono<? extends T>> supplier;
    
    MonoDefer(final Supplier<? extends Mono<? extends T>> supplier) {
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Mono<? extends T> p;
        try {
            p = Objects.requireNonNull((Mono<? extends T>)this.supplier.get(), "The Mono returned by the supplier is null");
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
            return;
        }
        Mono.fromDirect((Publisher<?>)p).subscribe((CoreSubscriber<? super Object>)actual);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
