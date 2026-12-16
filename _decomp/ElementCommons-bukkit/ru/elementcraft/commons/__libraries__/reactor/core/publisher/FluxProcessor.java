// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.concurrent.CancellationException;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Processor;

@Deprecated
public abstract class FluxProcessor<IN, OUT> extends Flux<OUT> implements Processor<IN, OUT>, CoreSubscriber<IN>, Scannable, Disposable, ContextHolder
{
    @Deprecated
    public static <T> FluxProcessor<Publisher<? extends T>, T> switchOnNext() {
        final UnicastProcessor<Publisher<? extends T>> emitter = UnicastProcessor.create();
        final FluxProcessor<Publisher<? extends T>, T> p = wrap((Subscriber<Publisher<? extends T>>)emitter, (Publisher<T>)Flux.switchOnNext((Publisher<? extends Publisher<?>>)emitter));
        return p;
    }
    
    public static <IN, OUT> FluxProcessor<IN, OUT> wrap(final Subscriber<IN> upstream, final Publisher<OUT> downstream) {
        return new DelegateProcessor<IN, OUT>(downstream, upstream);
    }
    
    @Override
    public void dispose() {
        this.onError(new CancellationException("Disposed"));
    }
    
    public long downstreamCount() {
        return this.inners().count();
    }
    
    public int getBufferSize() {
        return Integer.MAX_VALUE;
    }
    
    @Nullable
    public Throwable getError() {
        return null;
    }
    
    public boolean hasDownstreams() {
        return this.downstreamCount() != 0L;
    }
    
    public final boolean hasCompleted() {
        return this.isTerminated() && this.getError() == null;
    }
    
    public final boolean hasError() {
        return this.isTerminated() && this.getError() != null;
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Stream.empty();
    }
    
    public boolean isTerminated() {
        return false;
    }
    
    public boolean isSerialized() {
        return false;
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.TERMINATED) {
            return this.isTerminated();
        }
        if (key == Attr.ERROR) {
            return this.getError();
        }
        if (key == Attr.CAPACITY) {
            return this.getBufferSize();
        }
        return null;
    }
    
    @Override
    public Context currentContext() {
        return Context.empty();
    }
    
    public final FluxProcessor<IN, OUT> serialize() {
        return new DelegateProcessor<IN, OUT>(this, (Subscriber<IN>)Operators.serialize((CoreSubscriber<? super Object>)this));
    }
    
    @Deprecated
    public final FluxSink<IN> sink() {
        return this.sink(FluxSink.OverflowStrategy.IGNORE);
    }
    
    @Deprecated
    public final FluxSink<IN> sink(FluxSink.OverflowStrategy strategy) {
        Objects.requireNonNull(strategy, "strategy");
        if (this.getBufferSize() == Integer.MAX_VALUE) {
            strategy = FluxSink.OverflowStrategy.IGNORE;
        }
        final FluxCreate.BaseSink<IN> s = FluxCreate.createSink((CoreSubscriber<? super IN>)this, strategy);
        this.onSubscribe(s);
        if (s.isCancelled() || (this.isSerialized() && this.getBufferSize() == Integer.MAX_VALUE)) {
            return s;
        }
        if (this.serializeAlways()) {
            return new FluxCreate.SerializedFluxSink<IN>(s);
        }
        return new FluxCreate.SerializeOnRequestSink<IN>(s);
    }
    
    protected boolean serializeAlways() {
        return true;
    }
    
    protected boolean isIdentityProcessor() {
        return false;
    }
}
