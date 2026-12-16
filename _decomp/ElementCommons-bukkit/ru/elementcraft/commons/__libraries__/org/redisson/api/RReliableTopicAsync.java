// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;

public interface RReliableTopicAsync extends RExpirableAsync
{
    RFuture<Long> sizeAsync();
    
    RFuture<Long> publishAsync(final Object p0);
    
     <M> RFuture<String> addListenerAsync(final Class<M> p0, final MessageListener<M> p1);
    
    RFuture<Void> removeListenerAsync(final String... p0);
    
    RFuture<Void> removeAllListenersAsync();
    
    RFuture<Integer> countSubscribersAsync();
}
