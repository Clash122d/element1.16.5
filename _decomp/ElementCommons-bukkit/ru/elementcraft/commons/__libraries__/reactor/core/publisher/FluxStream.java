// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxStream<T> extends Flux<T> implements Fuseable, SourceProducer<T>
{
    final Supplier<? extends Stream<? extends T>> streamSupplier;
    
    FluxStream(final Supplier<? extends Stream<? extends T>> streamSupplier) {
        this.streamSupplier = Objects.requireNonNull(streamSupplier, "streamSupplier");
    }
    
    @Override
    public void subscribe(final CoreSubscriber<? super T> actual) {
        Stream<? extends T> stream;
        try {
            stream = Objects.requireNonNull((Stream<? extends T>)this.streamSupplier.get(), "The stream supplier returned a null Stream");
        }
        catch (final Throwable e) {
            Operators.error(actual, Operators.onOperatorError(e, actual.currentContext()));
            return;
        }
        boolean knownToBeFinite;
        Spliterator<? extends T> sp;
        try {
            final Spliterator<? extends T> spliterator = Objects.requireNonNull(stream.spliterator(), "The stream returned a null Spliterator");
            knownToBeFinite = spliterator.hasCharacteristics(64);
            sp = spliterator;
        }
        catch (final Throwable e2) {
            Operators.error(actual, Operators.onOperatorError(e2, actual.currentContext()));
            return;
        }
        FluxIterable.subscribe((CoreSubscriber<? super Object>)actual, (Spliterator<?>)sp, knownToBeFinite, stream::close);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
