// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RTransaction
{
     <V> RBucket<V> getBucket(final String p0);
    
     <V> RBucket<V> getBucket(final String p0, final Codec p1);
    
    RBuckets getBuckets();
    
    RBuckets getBuckets(final Codec p0);
    
     <K, V> RMap<K, V> getMap(final String p0);
    
     <K, V> RMap<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSet<V> getSet(final String p0);
    
     <V> RSet<V> getSet(final String p0, final Codec p1);
    
     <V> RSetCache<V> getSetCache(final String p0);
    
     <V> RSetCache<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCache<K, V> getMapCache(final String p0);
    
     <K, V> RMapCache<K, V> getMapCache(final String p0, final Codec p1);
    
     <K, V> RLocalCachedMap<K, V> getLocalCachedMap(final RLocalCachedMap<K, V> p0);
    
    void commit();
    
    RFuture<Void> commitAsync();
    
    void rollback();
    
    RFuture<Void> rollbackAsync();
}
