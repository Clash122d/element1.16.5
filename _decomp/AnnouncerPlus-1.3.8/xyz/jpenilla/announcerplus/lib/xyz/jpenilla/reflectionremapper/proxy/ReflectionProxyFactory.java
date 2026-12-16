// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.ReflectionRemapper;

public final class ReflectionProxyFactory
{
    private final ReflectionRemapper reflectionRemapper;
    private final ClassLoader classLoader;
    
    private ReflectionProxyFactory(final ReflectionRemapper reflectionRemapper, final ClassLoader classLoader) {
        this.reflectionRemapper = reflectionRemapper;
        this.classLoader = classLoader;
    }
    
    public <I> I reflectionProxy(final Class<I> proxyInterface) {
        return (I)Proxy.newProxyInstance(this.classLoader, new Class[] { proxyInterface }, new ReflectionProxyInvocationHandler<Object>(proxyInterface, this.reflectionRemapper));
    }
    
    public static ReflectionProxyFactory create(final ReflectionRemapper reflectionRemapper, final ClassLoader classLoader) {
        return new ReflectionProxyFactory(reflectionRemapper, classLoader);
    }
}
