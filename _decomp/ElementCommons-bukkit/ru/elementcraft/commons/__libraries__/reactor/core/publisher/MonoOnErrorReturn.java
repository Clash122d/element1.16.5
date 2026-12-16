// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Predicate;

final class MonoOnErrorReturn<T> extends InternalMonoOperator<T, T>
{
    @Nullable
    final Predicate<? super Throwable> resumableErrorPredicate;
    @Nullable
    final T fallbackValue;
    
    MonoOnErrorReturn(final Mono<? extends T> source, @Nullable final Predicate<? super Throwable> predicate, @Nullable final T value) {
        super(source);
        this.resumableErrorPredicate = predicate;
        this.fallbackValue = value;
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        return new FluxOnErrorReturn.ReturnSubscriber<Object>(actual, this.resumableErrorPredicate, this.fallbackValue, false);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
