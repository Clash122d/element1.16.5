// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternStatusListener;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import java.util.List;

public interface RPatternTopicReactive
{
    List<String> getPatternNames();
    
     <T> Mono<Integer> addListener(final Class<T> p0, final PatternMessageListener<T> p1);
    
    Mono<Integer> addListener(final PatternStatusListener p0);
    
    Mono<Void> removeListener(final int p0);
    
    Mono<List<String>> getActiveTopics();
}
