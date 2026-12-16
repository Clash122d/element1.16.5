// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.observability;

import ru.elementcraft.commons.__libraries__.reactor.util.context.ContextView;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public interface SignalListenerFactory<T, STATE>
{
    STATE initializePublisherState(final Publisher<? extends T> p0);
    
    SignalListener<T> createListener(final Publisher<? extends T> p0, final ContextView p1, final STATE p2);
}
