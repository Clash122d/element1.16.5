// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.CoreSubscriber;
import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;
import ru.elementcraft.commons.__libraries__.reactor.core.Fuseable;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;

@Deprecated
final class MonoCurrentContext extends Mono<Context> implements Fuseable, Scannable
{
    static final MonoCurrentContext INSTANCE;
    
    @Override
    public void subscribe(final CoreSubscriber<? super Context> actual) {
        final Context ctx = actual.currentContext();
        actual.onSubscribe(Operators.scalarSubscription(actual, ctx));
    }
    
    @Override
    public Object scanUnsafe(final Attr key) {
        if (key == Attr.RUN_STYLE) {
            return Attr.RunStyle.SYNC;
        }
        if (key == InternalProducerAttr.INSTANCE) {
            return true;
        }
        return null;
    }
    
    static {
        INSTANCE = new MonoCurrentContext();
    }
}
