// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Flux;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.MessageListener;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;

public interface RReliableTopicReactive extends RExpirableReactive
{
    Mono<Long> size();
    
    Mono<Long> publish(final Object p0);
    
     <M> Mono<String> addListener(final Class<M> p0, final MessageListener<M> p1);
    
    Mono<Void> removeListener(final String... p0);
    
    Mono<Void> removeAllListeners();
    
    Mono<Integer> countSubscribers();
    
     <M> Flux<M> getMessages(final Class<M> p0);
}
