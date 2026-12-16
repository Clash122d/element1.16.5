// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

@Deprecated
final class DelegateProcessor<IN, OUT> extends FluxProcessor<IN, OUT>
{
    final Publisher<OUT> downstream;
    final Subscriber<IN> upstream;
    
    DelegateProcessor(final Publisher<OUT> downstream, final Subscriber<IN> upstream) {
        this.downstream = Objects.requireNonNull(downstream, "Downstream must not be null");
        this.upstream = Objects.requireNonNull(upstream, "Upstream must not be null");
    }
    
    @Override
    public Context currentContext() {
        if (this.upstream instanceof CoreSubscriber) {
            return ((CoreSubscriber)this.upstream).currentContext();
        }
        return Context.empty();
    }
    
    @Override
    public void onComplete() {
        this.upstream.onComplete();
    }
    
    @Override
    public void onError(final Throwable t) {
        this.upstream.onError(t);
    }
    
    @Override
    public void onNext(final IN in) {
        this.upstream.onNext(in);
    }
    
    @Override
    public void onSubscribe(final Subscription s) {
        this.upstream.onSubscribe(s);
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super OUT> actual) {
        Objects.requireNonNull(actual, "subscribe");
        this.downstream.subscribe(actual);
    }
    
    @Override
    public boolean isSerialized() {
        return this.upstream instanceof SerializedSubscriber || (this.upstream instanceof FluxProcessor && ((FluxProcessor)this.upstream).isSerialized());
    }
    
    @Override
    public Stream<? extends Scannable> inners() {
        return Scannable.from(this.upstream).inners();
    }
    
    @Override
    public int getBufferSize() {
        return Scannable.from(this.upstream).scanOrDefault(Scannable.Attr.CAPACITY, super.getBufferSize());
    }
    
    @Nullable
    @Override
    public Throwable getError() {
        return Scannable.from(this.upstream).scanOrDefault(Scannable.Attr.ERROR, super.getError());
    }
    
    @Override
    public boolean isTerminated() {
        return Scannable.from(this.upstream).scanOrDefault(Scannable.Attr.TERMINATED, super.isTerminated());
    }
    
    @Nullable
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.PARENT) {
            return this.downstream;
        }
        return Scannable.from(this.upstream).scanUnsafe(key);
    }
}
