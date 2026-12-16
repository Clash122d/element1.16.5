// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxError<T> extends Flux<T> implements Fuseable.ScalarCallable, SourceProducer<T>
{
    final Throwable error;
    
    FluxError(final Throwable error) {
        this.error = Objects.requireNonNull(error);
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
