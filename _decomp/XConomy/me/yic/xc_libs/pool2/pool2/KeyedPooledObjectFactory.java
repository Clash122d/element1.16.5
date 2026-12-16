// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

public interface KeyedPooledObjectFactory<K, V>
{
    void activateObject(final K p0, final PooledObject<V> p1) throws Exception;
    
    void destroyObject(final K p0, final PooledObject<V> p1) throws Exception;
    
    default void destroyObject(final K key, final PooledObject<V> p, final DestroyMode destroyMode) throws Exception {
        this.destroyObject(key, p);
    }
    
    PooledObject<V> makeObject(final K p0) throws Exception;
    
    void passivateObject(final K p0, final PooledObject<V> p1) throws Exception;
    
    boolean validateObject(final K p0, final PooledObject<V> p1);
}
