// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxJust<T> extends Flux<T> implements ScalarCallable<T>, Fuseable, SourceProducer<T>
{
    final T value;
    
    FluxJust(final T value) {
        this.value = Objects.requireNonNull(value, "value");
    }
    
    @Override
    public T call() throws Exception {
        return this.value;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        actual.onSubscribe(Operators.scalarSubscription(actual, this.value, "just"));
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.BUFFERED) {
            return 1;
        }
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
