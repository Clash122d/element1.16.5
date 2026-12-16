// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;

final class MonoContextWrite<T> extends InternalMonoOperator<T, T> implements Fuseable
{
    final Function<Context, Context> doOnContext;
    
    MonoContextWrite(final Mono<? extends T> source, final Function<Context, Context> doOnContext) {
        super(source);
        this.doOnContext = Objects.requireNonNull(doOnContext, "doOnContext");
    }
    
    @Override
    public CoreSubscriber<? super T> subscribeOrReturn(final CoreSubscriber<? super T> actual) {
        final Context c = this.doOnContext.apply(actual.currentContext());
        return new FluxContextWrite.ContextWriteSubscriber<Object>(actual, c);
    }
    
    @Override
    public Object scanUnsafe(final Scannable.Attr key) {
        if (key == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return super.scanUnsafe(key);
    }
}
