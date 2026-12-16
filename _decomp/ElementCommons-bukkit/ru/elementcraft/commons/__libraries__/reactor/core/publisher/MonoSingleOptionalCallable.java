// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.Optional;

final class MonoSingleOptionalCallable<T> extends Mono<Optional<T>> implements Callable<Optional<T>>, SourceProducer<Optional<T>>
{
    final Callable<? extends T> callable;
    
    MonoSingleOptionalCallable(final Callable<? extends T> source) {
        this.callable = Objects.requireNonNull(source, "source");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super Optional<T>> actual) {
        final Operators.MonoInnerProducerBase<Optional<T>> sds = new Operators.MonoInnerProducerBase<Optional<T>>(actual);
        actual.onSubscribe(sds);
        if (sds.isCancelled()) {
            return;
        }
        try {
            final T t = (T)this.callable.call();
            sds.complete(Optional.ofNullable(t));
        }
        catch (final Throwable e) {
            actual.onError(Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public Optional<T> block() {
        return this.block(Duration.ZERO);
    }
    
    @Override
    public Optional<T> block(final Duration m) {
        T v;
        try {
            v = (T)this.callable.call();
        }
        catch (final Throwable e) {
            throw Exceptions.propagate(e);
        }
        return Optional.ofNullable(v);
    }
    
    @Override
    public Optional<T> call() throws Exception {
        final T v = (T)this.callable.call();
        return Optional.ofNullable(v);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
