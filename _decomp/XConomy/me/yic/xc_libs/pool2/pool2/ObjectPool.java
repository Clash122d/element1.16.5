// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

import java.util.NoSuchElementException;
import java.io.Closeable;

public interface ObjectPool<T> extends Closeable
{
    void addObject() throws Exception, IllegalStateException, UnsupportedOperationException;
    
    default void addObjects(final int count) throws Exception {
        for (int i = 0; i < count; ++i) {
            this.addObject();
        }
    }
    
    T borrowObject() throws Exception, NoSuchElementException, IllegalStateException;
    
    void clear() throws Exception, UnsupportedOperationException;
    
    void close();
    
    int getNumActive();
    
    int getNumIdle();
    
    void invalidateObject(final T p0) throws Exception;
    
    default void invalidateObject(final T obj, final DestroyMode destroyMode) throws Exception {
        this.invalidateObject(obj);
    }
    
    void returnObject(final T p0) throws Exception;
}
