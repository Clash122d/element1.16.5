// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

public interface PooledObjectFactory<T>
{
    void activateObject(final PooledObject<T> p0) throws Exception;
    
    void destroyObject(final PooledObject<T> p0) throws Exception;
    
    default void destroyObject(final PooledObject<T> p, final DestroyMode destroyMode) throws Exception {
        this.destroyObject(p);
    }
    
    PooledObject<T> makeObject() throws Exception;
    
    void passivateObject(final PooledObject<T> p0) throws Exception;
    
    boolean validateObject(final PooledObject<T> p0);
}
