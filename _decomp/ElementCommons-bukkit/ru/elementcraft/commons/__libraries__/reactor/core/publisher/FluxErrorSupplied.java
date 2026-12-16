// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxErrorSupplied<T> extends Flux<T> implements Fuseable.ScalarCallable, SourceProducer<T>
{
    final Supplier<? extends Throwable> errorSupplier;
    
    FluxErrorSupplied(final Supplier<? extends Throwable> errorSupplier) {
        this.errorSupplier = Objects.requireNonNull(errorSupplier, "errorSupplier");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "errorSupplier produced a null Throwable");
        Operators.error(actual, error);
    }
    
    @Override
    public Object call() throws Exception {
        final Throwable error = Objects.requireNonNull((Throwable)this.errorSupplier.get(), "errorSupplier produced a null Throwable");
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
