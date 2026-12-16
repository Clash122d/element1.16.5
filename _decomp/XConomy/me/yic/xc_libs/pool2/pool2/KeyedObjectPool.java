// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Collection;
import java.io.Closeable;

public interface KeyedObjectPool<K, V> extends Closeable
{
    void addObject(final K p0) throws Exception, IllegalStateException, UnsupportedOperationException;
    
    default void addObjects(final Collection<K> keys, final int count) throws Exception, IllegalArgumentException {
        if (keys == null) {
            throw new IllegalArgumentException("keys must not be null.");
        }
        final Iterator<K> iter = keys.iterator();
        while (iter.hasNext()) {
            this.addObjects(iter.next(), count);
        }
    }
    
    default void addObjects(final K key, final int count) throws Exception, IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("key must not be null.");
        }
        for (int i = 0; i < count; ++i) {
            this.addObject(key);
        }
    }
    
    V borrowObject(final K p0) throws Exception, NoSuchElementException, IllegalStateException;
    
    void clear() throws Exception, UnsupportedOperationException;
    
    void clear(final K p0) throws Exception, UnsupportedOperationException;
    
    void close();
    
    int getNumActive();
    
    int getNumActive(final K p0);
    
    int getNumIdle();
    
    int getNumIdle(final K p0);
    
    void invalidateObject(final K p0, final V p1) throws Exception;
    
    default void invalidateObject(final K key, final V obj, final DestroyMode destroyMode) throws Exception {
        this.invalidateObject(key, obj);
    }
    
    void returnObject(final K p0, final V p1) throws Exception;
}
