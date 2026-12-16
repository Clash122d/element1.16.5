// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import java.util.NoSuchElementException;
import me.yic.xc_libs.pool2.pool2.UsageTracking;
import me.yic.xc_libs.pool2.pool2.KeyedObjectPool;

public class ProxiedKeyedObjectPool<K, V> implements KeyedObjectPool<K, V>
{
    private final KeyedObjectPool<K, V> pool;
    private final ProxySource<V> proxySource;
    
    public ProxiedKeyedObjectPool(final KeyedObjectPool<K, V> pool, final ProxySource<V> proxySource) {
        this.pool = pool;
        this.proxySource = proxySource;
    }
    
    @Override
    public void addObject(final K key) throws Exception, IllegalStateException, UnsupportedOperationException {
        this.pool.addObject(key);
    }
    
    @Override
    public V borrowObject(final K key) throws Exception, NoSuchElementException, IllegalStateException {
        UsageTracking<V> usageTracking = null;
        if (this.pool instanceof UsageTracking) {
            usageTracking = (UsageTracking)this.pool;
        }
        return this.proxySource.createProxy(this.pool.borrowObject(key), usageTracking);
    }
    
    @Override
    public void clear() throws Exception, UnsupportedOperationException {
        this.pool.clear();
    }
    
    @Override
    public void clear(final K key) throws Exception, UnsupportedOperationException {
        this.pool.clear(key);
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
    public int getNumActive(final K key) {
        return this.pool.getNumActive(key);
    }
    
    @Override
    public int getNumIdle() {
        return this.pool.getNumIdle();
    }
    
    @Override
    public int getNumIdle(final K key) {
        return this.pool.getNumIdle(key);
    }
    
    @Override
    public void invalidateObject(final K key, final V proxy) throws Exception {
        this.pool.invalidateObject(key, this.proxySource.resolveProxy(proxy));
    }
    
    @Override
    public void returnObject(final K key, final V proxy) throws Exception {
        this.pool.returnObject(key, this.proxySource.resolveProxy(proxy));
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("ProxiedKeyedObjectPool [pool=");
        builder.append(this.pool);
        builder.append(", proxySource=");
        builder.append(this.proxySource);
        builder.append("]");
        return builder.toString();
    }
}
