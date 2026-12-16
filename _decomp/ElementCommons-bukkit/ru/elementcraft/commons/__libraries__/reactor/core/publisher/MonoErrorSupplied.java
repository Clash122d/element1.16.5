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
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoErrorSupplied<T> extends Mono<T> implements Fuseable.ScalarCallable<T>, SourceProducer<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    MonoErrorSupplied(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = Objects.requireNonNull(errorSupplier, "errorSupplier");
    }
    
    @Override
    public T block(final Duration m) {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "the errorSupplier returned null");
        throw Exceptions.propagate(error);
    }
    
    @Override
    public T block() {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "the errorSupplier returned null");
        throw Exceptions.propagate(error);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "the errorSupplier returned null");
        Operators.error(actual, error);
    }
    
    @Override
    public T call() throws Exception {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "the errorSupplier returned null");
        if (error instanceof Exception) {
            throw (Exception)error;
        }
        throw Exceptions.propagate(error);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
