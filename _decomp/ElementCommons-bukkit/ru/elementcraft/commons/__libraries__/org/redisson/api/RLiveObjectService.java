// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.List;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;

public interface RLiveObjectService
{
     <T> T get(final Class<T> p0, final Object p1);
    
     <T> Collection<T> find(final Class<T> p0, final Condition p1);
    
    long count(final Class<?> p0, final Condition p1);
    
     <K> Iterable<K> findIds(final Class<?> p0);
    
     <K> Iterable<K> findIds(final Class<?> p0, final int p1);
    
     <T> T attach(final T p0);
    
     <T> T merge(final T p0);
    
     <T> List<T> merge(final T... p0);
    
     <T> T persist(final T p0);
    
     <T> List<T> persist(final T... p0);
    
     <T> T detach(final T p0);
    
     <T> void delete(final T p0);
    
     <T> long delete(final Class<T> p0, final Object... p1);
    
     <T> RLiveObject asLiveObject(final T p0);
    
     <T, K, V> RMap<K, V> asRMap(final T p0);
    
     <T> boolean isLiveObject(final T p0);
    
     <T> boolean isExists(final T p0);
    
    void registerClass(final Class<?> p0);
    
    void unregisterClass(final Class<?> p0);
    
    boolean isClassRegistered(final Class<?> p0);
}
