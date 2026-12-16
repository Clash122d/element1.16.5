// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import net.sf.cglib.proxy.Factory;
import net.sf.cglib.proxy.Callback;
import net.sf.cglib.proxy.Enhancer;
import me.yic.xc_libs.pool2.pool2.UsageTracking;

public class CglibProxySource<T> implements ProxySource<T>
{
    private final Class<? extends T> superclass;
    
    public CglibProxySource(final Class<? extends T> superclass) {
        this.superclass = superclass;
    }
    
    @Override
    public T createProxy(final T pooledObject, final UsageTracking<T> usageTracking) {
        final Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass((Class)this.superclass);
        final CglibProxyHandler<T> proxyInterceptor = new CglibProxyHandler<T>(pooledObject, usageTracking);
        enhancer.setCallback((Callback)proxyInterceptor);
        return (T)enhancer.create();
    }
    
    @Override
    public T resolveProxy(final T proxy) {
        final CglibProxyHandler<T> cglibProxyHandler = (CglibProxyHandler<T>)((Factory)proxy).getCallback(0);
        return cglibProxyHandler.disableProxy();
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("CglibProxySource [superclass=");
        builder.append(this.superclass);
        builder.append("]");
        return builder.toString();
    }
}
