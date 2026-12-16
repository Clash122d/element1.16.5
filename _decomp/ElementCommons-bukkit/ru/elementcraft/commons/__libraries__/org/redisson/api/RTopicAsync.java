// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;

public interface RTopicAsync
{
    RFuture<Long> publishAsync(final Object p0);
    
    RFuture<Integer> addListenerAsync(final StatusListener p0);
    
     <M> RFuture<Integer> addListenerAsync(final Class<M> p0, final MessageListener<? extends M> p1);
    
    RFuture<Void> removeListenerAsync(final Integer... p0);
    
    RFuture<Void> removeListenerAsync(final MessageListener<?> p0);
    
    RFuture<Long> countSubscribersAsync();
    
    RFuture<Void> removeAllListenersAsync();
}
