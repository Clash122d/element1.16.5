// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.StatusListener;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import java.util.List;

public interface RTopicReactive
{
    List<String> getChannelNames();
    
    Mono<Long> publish(final Object p0);
    
    Mono<Integer> addListener(final StatusListener p0);
    
     <M> Mono<Integer> addListener(final Class<M> p0, final MessageListener<M> p1);
    
    Mono<Void> removeListener(final Integer... p0);
    
    Mono<Void> removeListener(final MessageListener<?> p0);
    
     <M> Flux<M> getMessages(final Class<M> p0);
    
    Mono<Long> countSubscribers();
    
    Mono<Void> removeAllListeners();
}
