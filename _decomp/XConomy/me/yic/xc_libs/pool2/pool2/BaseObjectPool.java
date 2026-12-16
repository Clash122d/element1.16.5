// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2;

public abstract class BaseObjectPool<T> extends BaseObject implements ObjectPool<T>
{
    private volatile boolean closed;
    
    @Override
    public void addObject() throws Exception, UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
    
    protected final void assertOpen() throws IllegalStateException {
        if (this.isClosed()) {
            throw new IllegalStateException("Pool not open");
        }
    }
    
    @Override
    public abstract T borrowObject() throws Exception;
    
    @Override
    public void clear() throws Exception, UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void close() {
        this.closed = true;
    }
    
    @Override
    public int getNumActive() {
        return -1;
    }
    
    @Override
    public int getNumIdle() {
        return -1;
    }
    
    @Override
    public abstract void invalidateObject(final T p0) throws Exception;
    
    public final boolean isClosed() {
        return this.closed;
    }
    
    @Override
    public abstract void returnObject(final T p0) throws Exception;
    
    @Override
    protected void toStringAppendFields(final StringBuilder builder) {
        builder.append("closed=");
        builder.append(this.closed);
    }
}
