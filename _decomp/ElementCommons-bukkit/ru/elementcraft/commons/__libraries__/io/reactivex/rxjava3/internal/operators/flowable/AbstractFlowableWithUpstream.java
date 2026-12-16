// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.HasUpstreamPublisher;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T>
{
    protected final Flowable<T> source;
    
    AbstractFlowableWithUpstream(final Flowable<T> source) {
        this.source = Objects.requireNonNull(source, "source is null");
    }
    
    @Override
    public final Publisher<T> source() {
        return this.source;
    }
}
