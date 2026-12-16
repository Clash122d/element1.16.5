// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import net.sf.cglib.proxy.MethodProxy;
import java.lang.reflect.Method;
import me.yic.xc_libs.pool2.pool2.UsageTracking;
import net.sf.cglib.proxy.MethodInterceptor;

class CglibProxyHandler<T> extends BaseProxyHandler<T> implements MethodInterceptor
{
    CglibProxyHandler(final T pooledObject, final UsageTracking<T> usageTracking) {
        super(pooledObject, usageTracking);
    }
    
    public Object intercept(final Object object, final Method method, final Object[] args, final MethodProxy methodProxy) throws Throwable {
        return this.doInvoke(method, args);
    }
}
