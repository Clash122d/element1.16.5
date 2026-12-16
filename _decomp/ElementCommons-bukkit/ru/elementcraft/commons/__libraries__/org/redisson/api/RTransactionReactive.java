// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RTransactionReactive
{
     <V> RBucketReactive<V> getBucket(final String p0);
    
     <V> RBucketReactive<V> getBucket(final String p0, final Codec p1);
    
     <K, V> RMapReactive<K, V> getMap(final String p0);
    
     <K, V> RMapReactive<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSetReactive<V> getSet(final String p0);
    
     <V> RSetReactive<V> getSet(final String p0, final Codec p1);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0);
    
     <V> RSetCacheReactive<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0);
    
     <K, V> RMapCacheReactive<K, V> getMapCache(final String p0, final Codec p1);
    
    Mono<Void> commit();
    
    Mono<Void> rollback();
}
