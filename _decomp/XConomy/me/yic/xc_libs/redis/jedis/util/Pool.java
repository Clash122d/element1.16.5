// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.util;

import me.yic.xc_libs.redis.jedis.exceptions.JedisException;
import me.yic.xc_libs.pool2.pool2.PooledObjectFactory;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPoolConfig;
import me.yic.xc_libs.pool2.pool2.impl.GenericObjectPool;

public class Pool<T> extends GenericObjectPool<T>
{
    public Pool(final GenericObjectPoolConfig<T> poolConfig, final PooledObjectFactory<T> factory) {
        this(factory, poolConfig);
    }
    
    public Pool(final PooledObjectFactory<T> factory, final GenericObjectPoolConfig<T> poolConfig) {
        super(factory, poolConfig);
    }
    
    @Override
    public void close() {
        this.destroy();
    }
    
    public void destroy() {
        try {
            super.close();
        }
        catch (final RuntimeException e) {
            throw new JedisException("Could not destroy the pool", e);
        }
    }
    
    public T getResource() {
        try {
            return super.borrowObject();
        }
        catch (final JedisException je) {
            throw je;
        }
        catch (final Exception e) {
            throw new JedisException("Could not get a resource from the pool", e);
        }
    }
    
    public void returnResource(final T resource) {
        if (resource == null) {
            return;
        }
        try {
            super.returnObject(resource);
        }
        catch (final RuntimeException e) {
            throw new JedisException("Could not return the resource to the pool", e);
        }
    }
    
    public void returnBrokenResource(final T resource) {
        if (resource == null) {
            return;
        }
        try {
            super.invalidateObject(resource);
        }
        catch (final Exception e) {
            throw new JedisException("Could not return the broken resource to the pool", e);
        }
    }
    
    @Override
    public void addObjects(final int count) {
        try {
            for (int i = 0; i < count; ++i) {
                this.addObject();
            }
        }
        catch (final Exception e) {
            throw new JedisException("Error trying to add idle objects", e);
        }
    }
}
