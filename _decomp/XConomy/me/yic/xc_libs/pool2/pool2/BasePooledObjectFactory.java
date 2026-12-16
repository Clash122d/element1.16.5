// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

public abstract class BasePooledObjectFactory<T> extends BaseObject implements PooledObjectFactory<T>
{
    @Override
    public void activateObject(final PooledObject<T> p) throws Exception {
    }
    
    public abstract T create() throws Exception;
    
    @Override
    public void destroyObject(final PooledObject<T> p) throws Exception {
    }
    
    @Override
    public PooledObject<T> makeObject() throws Exception {
        return this.wrap(this.create());
    }
    
    @Override
    public void passivateObject(final PooledObject<T> p) throws Exception {
    }
    
    @Override
    public boolean validateObject(final PooledObject<T> p) {
        return true;
    }
    
    public abstract PooledObject<T> wrap(final T p0);
}
