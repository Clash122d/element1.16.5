// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternStatusListener;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import java.util.List;

public interface RPatternTopicRx
{
    List<String> getPatternNames();
    
     <T> Single<Integer> addListener(final Class<T> p0, final PatternMessageListener<T> p1);
    
    Single<Integer> addListener(final PatternStatusListener p0);
    
    void removeListener(final int p0);
    
    Single<List<String>> getActiveTopics();
}
