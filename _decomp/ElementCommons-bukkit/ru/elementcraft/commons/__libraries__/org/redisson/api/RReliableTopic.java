// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;

public interface RReliableTopic extends RExpirable, RReliableTopicAsync
{
    long size();
    
    long publish(final Object p0);
    
     <M> String addListener(final Class<M> p0, final MessageListener<M> p1);
    
    void removeListener(final String... p0);
    
    void removeAllListeners();
    
    int countListeners();
    
    int countSubscribers();
}
