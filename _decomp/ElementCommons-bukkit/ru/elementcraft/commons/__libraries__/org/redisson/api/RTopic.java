// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import java.util.List;

public interface RTopic extends RTopicAsync
{
    List<String> getChannelNames();
    
    long publish(final Object p0);
    
     <M> int addListener(final Class<M> p0, final MessageListener<? extends M> p1);
    
    int addListener(final StatusListener p0);
    
    void removeListener(final MessageListener<?> p0);
    
    void removeListener(final Integer... p0);
    
    void removeAllListeners();
    
    int countListeners();
    
    long countSubscribers();
}
