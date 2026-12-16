// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import java.util.Arrays;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import me.yic.xc_libs.pool2.pool2.UsageTracking;

public class JdkProxySource<T> implements ProxySource<T>
{
    private final ClassLoader classLoader;
    private final Class<?>[] interfaces;
    
    public JdkProxySource(final ClassLoader classLoader, final Class<?>[] interfaces) {
        this.classLoader = classLoader;
        System.arraycopy(interfaces, 0, this.interfaces = new Class[interfaces.length], 0, interfaces.length);
    }
    
    @Override
    public T createProxy(final T pooledObject, final UsageTracking<T> usageTracking) {
        return (T)Proxy.newProxyInstance(this.classLoader, this.interfaces, new JdkProxyHandler<Object>(pooledObject, usageTracking));
    }
    
    @Override
    public T resolveProxy(final T proxy) {
        return (T)((JdkProxyHandler)Proxy.getInvocationHandler(proxy)).disableProxy();
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        builder.append("JdkProxySource [classLoader=");
        builder.append(this.classLoader);
        builder.append(", interfaces=");
        builder.append(Arrays.toString(this.interfaces));
        builder.append("]");
        return builder.toString();
    }
}
