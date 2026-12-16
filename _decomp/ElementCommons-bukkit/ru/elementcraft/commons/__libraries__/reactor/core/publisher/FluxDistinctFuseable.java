// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class FluxDistinctFuseable<T, K, C> extends InternalFluxOperator<T, T> implements Fuseable
{
    final Function<? super T, ? extends K> keyExtractor;
    final Supplier<C> collectionSupplier;
    final BiPredicate<C, K> distinctPredicate;
    final Consumer<C> cleanupCallback;
    
    FluxDistinctFuseable(final Flux<? extends T> source, final Function<? super T, ? extends K> keyExtractor, final Supplier<C> collectionSupplier, final BiPredicate<C, K> distinctPredicate, final Consumer<C> cleanupCallback) {
        super(source);
        this.keyExtractor = Objects.requireNonNull(keyExtractor, "keyExtractor");
        this.collectionSupplier = Objects.requireNonNull(collectionSupplier, "collectionSupplier");
        this.distinctPredicate = Objects.requireNonNull(distinctPredicate, "distinctPredicate");
        this.cleanupCallback = Objects.requireNonNull(cleanupCallback, "cleanupCallback");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final C collection = Objects.requireNonNull(this.collectionSupplier.get(), "The collectionSupplier returned a null collection");
        return new FluxDistinct.DistinctFuseableSubscriber<Object, Object, Object>(actual, collection, this.keyExtractor, this.distinctPredicate, this.cleanupCallback);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
