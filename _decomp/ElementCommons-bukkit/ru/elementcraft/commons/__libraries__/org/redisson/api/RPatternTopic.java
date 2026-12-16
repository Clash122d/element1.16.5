// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternStatusListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import java.util.List;

public interface RPatternTopic
{
    List<String> getPatternNames();
    
     <T> int addListener(final Class<T> p0, final PatternMessageListener<T> p1);
    
    int addListener(final PatternStatusListener p0);
    
    void removeListener(final Integer... p0);
    
    void removeListener(final PatternMessageListener<?> p0);
    
    void removeAllListeners();
    
    RFuture<Void> removeAllListenersAsync();
    
    RFuture<Integer> addListenerAsync(final PatternStatusListener p0);
    
     <T> RFuture<Integer> addListenerAsync(final Class<T> p0, final PatternMessageListener<T> p1);
    
    RFuture<Void> removeListenerAsync(final Integer... p0);
    
    RFuture<List<String>> getActiveTopicsAsync();
    
    List<String> getActiveTopics();
}
