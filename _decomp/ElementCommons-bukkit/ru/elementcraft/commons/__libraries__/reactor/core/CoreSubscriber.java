// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;
import ru.elementcraft.commons.__libraries__.reactor.util.context.Context;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscriber;

public interface CoreSubscriber<T> extends Subscriber<T>
{
    default Context currentContext() {
        return Context.empty();
    }
    
    void onSubscribe(final Subscription p0);
}
