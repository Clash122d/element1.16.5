// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.time.Duration;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.reactor.core.CorePublisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor;

@Deprecated
public abstract class MonoProcessor<O> extends Mono<O> implements Processor<O, O>, CoreSubscriber<O>, Disposable, Subscription, Scannable
{
    @Deprecated
    public static <T> MonoProcessor<T> create() {
        return new NextProcessor<T>(null);
    }
    
    @Deprecated
    @Override
    public void cancel() {
    }
    
    @Deprecated
    public boolean isCancelled() {
        return false;
    }
    
    @Deprecated
    @Override
    public void request(final long n) {
        Operators.validate(n);
    }
    
    @Override
    public void dispose() {
        this.onError(new CancellationException("Disposed"));
    }
    
    @Nullable
    @Override
    public O block() {
        return this.block(null);
    }
    
    @Nullable
    @Override
    public O block(@Nullable final Duration timeout) {
        return this.peek();
    }
    
    @Nullable
    public Throwable getError() {
        return null;
    }
    
    public final boolean isError() {
        return this.getError() != null;
    }
    
    public final boolean isSuccess() {
        return this.isTerminated() && !this.isError();
    }
    
    public boolean isTerminated() {
        return false;
    }
    
    @Override
    public boolean isDisposed() {
        return this.isTerminated() || this.isCancelled();
    }
    
    @Nullable
    @Deprecated
    public O peek() {
        return null;
    }
    
    @Override
    public Context currentContext() {
        final InnerProducer<?>[] innerProducersArray = this.inners().filter(InnerProducer.class::isInstance).map((Function<? super Scannable, ?>)InnerProducer.class::cast).toArray(InnerProducer[]::new);
        return Operators.multiSubscribersContext(innerProducersArray);
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        final boolean t = this.isTerminated();
        if (key == Attr.TERMINATED) {
            return t;
        }
        if (key == Attr.ERROR) {
            return this.getError();
        }
        if (key == Attr.PREFETCH) {
            return Integer.MAX_VALUE;
        }
        if (key == Attr.CANCELLED) {
            return this.isCancelled();
        }
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        return null;
    }
    
    public long downstreamCount() {
        return this.inners().count();
    }
    
    public final boolean hasDownstreams() {
        return this.downstreamCount() != 0L;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.empty();
    }
}
