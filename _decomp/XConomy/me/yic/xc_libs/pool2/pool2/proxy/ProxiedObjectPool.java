// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import java.util.NoSuchElementException;
import me.yic.xc_libs.pool2.pool2.UsageTracking;
import me.yic.xc_libs.pool2.pool2.ObjectPool;

public class ProxiedObjectPool<T> implements ObjectPool<T>
{
    private final ObjectPool<T> pool;
    private final ProxySource<T> proxySource;
    
    public ProxiedObjectPool(final ObjectPool<T> pool, final ProxySource<T> proxySource) {
        this.pool = pool;
        this.proxySource = proxySource;
    }
    
    @Override
    public void addObject() throws Exception, IllegalStateException, UnsupportedOperationException {
        this.pool.addObject();
    }
    
    @Override
    public T borrowObject() throws Exception, NoSuchElementException, IllegalStateException {
        UsageTracking<T> usageTracking = null;
        if (this.pool instanceof UsageTracking) {
            usageTracking = (UsageTracking)this.pool;
        }
        return this.proxySource.createProxy(this.pool.borrowObject(), usageTracking);
    }
    
    @Override
    public void clear() throws Exception, UnsupportedOperationException {
        this.pool.clear();
    }
    
    @Override
    public void close() {
        this.pool.close();
    }
    
    @Override
    public int getNumActive() {
        return this.pool.getNumActive();
    }
    
    @Override
    public int getNumIdle() {
        return this.pool.getNumIdle();
    }
    
    @Override
    public void invalidateObject(final T proxy) throws Exception {
        this.pool.invalidateObject(this.proxySource.resolveProxy(proxy));
    }
    
    @Override
    public void returnObject(final T proxy) throws Exception {
        this.pool.returnObject(this.proxySource.resolveProxy(proxy));
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("ProxiedObjectPool [pool=");
        builder.append(this.pool);
        builder.append(", proxySource=");
        builder.append(this.proxySource);
        builder.append("]");
        return builder.toString();
    }
}
