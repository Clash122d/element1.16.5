// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RClientSideCaching extends RDestroyable
{
     <V> RBucket<V> getBucket(final String p0);
    
     <V> RBucket<V> getBucket(final String p0, final Codec p1);
    
     <K, V> RStream<K, V> getStream(final String p0);
    
     <K, V> RStream<K, V> getStream(final String p0, final Codec p1);
    
     <V> RSet<V> getSet(final String p0);
    
     <V> RSet<V> getSet(final String p0, final Codec p1);
    
     <K, V> RMap<K, V> getMap(final String p0);
    
     <K, V> RMap<K, V> getMap(final String p0, final Codec p1);
    
     <V> RScoredSortedSet<V> getScoredSortedSet(final String p0);
    
     <V> RScoredSortedSet<V> getScoredSortedSet(final String p0, final Codec p1);
    
     <V> RList<V> getList(final String p0);
    
     <V> RList<V> getList(final String p0, final Codec p1);
    
     <V> RQueue<V> getQueue(final String p0);
    
     <V> RQueue<V> getQueue(final String p0, final Codec p1);
    
     <V> RDeque<V> getDeque(final String p0);
    
     <V> RDeque<V> getDeque(final String p0, final Codec p1);
    
     <V> RBlockingQueue<V> getBlockingQueue(final String p0);
    
     <V> RBlockingQueue<V> getBlockingQueue(final String p0, final Codec p1);
    
     <V> RBlockingDeque<V> getBlockingDeque(final String p0);
    
     <V> RBlockingDeque<V> getBlockingDeque(final String p0, final Codec p1);
    
     <V> RGeo<V> getGeo(final String p0);
    
     <V> RGeo<V> getGeo(final String p0, final Codec p1);
}
