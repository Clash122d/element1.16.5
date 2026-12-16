// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.time.Duration;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoJust<T> extends Mono<T> implements ScalarCallable<T>, Fuseable, SourceProducer<T>
{
    final T value;
    
    MonoJust(final T value) {
        this.value = Objects.requireNonNull(value, "value");
    }
    
    @Override
    public T call() throws Exception {
        return this.value;
    }
    
    @Override
    public T block(final Duration m) {
        return this.value;
    }
    
    @Override
    public T block() {
        return this.value;
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        actual.onSubscribe(Operators.scalarSubscription(actual, this.value));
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
