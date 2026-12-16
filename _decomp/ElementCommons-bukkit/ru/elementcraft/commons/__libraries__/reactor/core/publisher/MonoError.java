// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.time.Duration;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoError<T> extends Mono<T> implements Fuseable.ScalarCallable, SourceProducer<T>
{
    final Throwable error;
    
    MonoError(final Throwable error) {
        this.error = Objects.requireNonNull(error, "error");
    }
    
    @Override
    public T block(final Duration m) {
        throw Exceptions.propagate(this.error);
    }
    
    @Override
    public T block() {
        throw Exceptions.propagate(this.error);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Operators.error(actual, this.error);
    }
    
    @Override
    public Object call() throws Exception {
        if (this.error instanceof Exception) {
            throw (Exception)this.error;
        }
        throw Exceptions.propagate(this.error);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
