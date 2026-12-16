// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.reflect.proxy;

import java.lang.reflect.Proxy;
import com.google.common.collect.Lists;
import java.util.List;
import java.lang.reflect.InvocationHandler;
import javax.annotation.Nonnull;

public final class Proxies
{
    @Nonnull
    public static <T> T create(@Nonnull final Class<T> interfaceType, @Nonnull final InvocationHandler handler) {
        return create(interfaceType.getClassLoader(), interfaceType, handler);
    }
    
    @Nonnull
    public static <T> T create(@Nonnull final ClassLoader loader, @Nonnull final Class<T> interfaceType, @Nonnull final InvocationHandler handler) {
        return interfaceType.cast(create(loader, new Class[] { interfaceType }, handler));
    }
    
    @Nonnull
    public static <T> T create(@Nonnull final ClassLoader loader, @Nonnull final Class<T> interfaceType, @Nonnull final List<Class<?>> interfaces, @Nonnull final InvocationHandler handler) {
        return create(loader, interfaceType, interfaces.toArray(new Class[interfaces.size()]), handler);
    }
    
    @Nonnull
    public static <T> T create(@Nonnull final ClassLoader loader, @Nonnull final Class<T> interfaceType, @Nonnull final Class<?>[] interfaces, @Nonnull final InvocationHandler handler) {
        return interfaceType.cast(create(loader, Lists.asList((Object)interfaceType, (Object[])interfaces), handler));
    }
    
    @Nonnull
    public static Object create(@Nonnull final ClassLoader loader, @Nonnull final List<Class<?>> interfaces, @Nonnull final InvocationHandler handler) {
        return create(loader, interfaces.toArray(new Class[interfaces.size()]), handler);
    }
    
    @Nonnull
    public static Object create(@Nonnull final ClassLoader loader, @Nonnull final Class<?>[] interfaces, @Nonnull final InvocationHandler handler) {
        return Proxy.newProxyInstance(loader, interfaces, handler);
    }
    
    private Proxies() {
    }
}
