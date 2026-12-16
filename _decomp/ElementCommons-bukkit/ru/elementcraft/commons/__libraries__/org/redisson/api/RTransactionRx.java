// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Completable;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;

public interface RTransactionRx
{
     <V> RBucketRx<V> getBucket(final String p0);
    
     <V> RBucketRx<V> getBucket(final String p0, final Codec p1);
    
     <K, V> RMapRx<K, V> getMap(final String p0);
    
     <K, V> RMapRx<K, V> getMap(final String p0, final Codec p1);
    
     <V> RSetRx<V> getSet(final String p0);
    
     <V> RSetRx<V> getSet(final String p0, final Codec p1);
    
     <V> RSetCacheRx<V> getSetCache(final String p0);
    
     <V> RSetCacheRx<V> getSetCache(final String p0, final Codec p1);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0);
    
     <K, V> RMapCacheRx<K, V> getMapCache(final String p0, final Codec p1);
    
    Completable commit();
    
    Completable rollback();
}
