// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public interface CorePublisher<T> extends Publisher<T>
{
    void subscribe(final CoreSubscriber<? super T> p0);
}
