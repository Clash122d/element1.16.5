// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Exceptions;
import java.time.Duration;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.Callable;

final class MonoSingleCallable<T> extends Mono<T> implements Callable<T>, SourceProducer<T>
{
    final Callable<? extends T> callable;
    @Nullable
    final T defaultValue;
    
    MonoSingleCallable(final Callable<? extends T> source) {
        this.callable = Objects.requireNonNull(source, "source");
        this.defaultValue = null;
    }
    
    MonoSingleCallable(final Callable<? extends T> source, final T defaultValue) {
        this.callable = Objects.requireNonNull(source, "source");
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        final Operators.MonoInnerProducerBase<T> sds = new Operators.MonoInnerProducerBase<T>(actual);
        actual.onSubscribe(sds);
        if (sds.isCancelled()) {
            return;
        }
        try {
            final T t = (T)this.callable.call();
            if (t == null && this.defaultValue == null) {
                actual.onError(new NoSuchElementException("Source was empty"));
            }
            else if (t == null) {
                sds.complete(this.defaultValue);
            }
            else {
                sds.complete(t);
            }
        }
        catch (final Throwable e) {
            actual.onError(Operators.onOperatorError(e, actual.currentContext()));
        }
    }
    
    @Override
    public T block() {
        return this.block(Duration.ZERO);
    }
    
    @Override
    public T block(final Duration m) {
        T v;
        try {
            v = (T)this.callable.call();
        }
        catch (final Throwable e) {
            throw Exceptions.propagate(e);
        }
        if (v == null && this.defaultValue == null) {
            throw new NoSuchElementException("Source was empty");
        }
        if (v == null) {
            return this.defaultValue;
        }
        return v;
    }
    
    @Override
    public T call() throws Exception {
        final T v = (T)this.callable.call();
        if (v == null && this.defaultValue == null) {
            throw new NoSuchElementException("Source was empty");
        }
        if (v == null) {
            return this.defaultValue;
        }
        return v;
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
