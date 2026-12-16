// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Proxy;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.concurrent.Callable;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.org.redisson.connection.ServiceManager;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentMap;

public class ProxyBuilder
{
    private static final ConcurrentMap<Tuple<Method, Class<?>>, Method> METHODS_MAPPING;
    
    public static <T> T create(final Callback commandExecutor, final Object instance, final Object implementation, final Class<T> clazz, final ServiceManager serviceManager) {
        final InvocationHandler handler = new InvocationHandler() {
            @Override
            public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                final Method instanceMethod = getMethod(method, instance, implementation);
                if (instanceMethod.getName().endsWith("Async")) {
                    final Callable<RFuture<Object>> callable = (Callable<RFuture<Object>>)(() -> {
                        final Object val$instance = instance;
                        return instanceMethod.invoke(instance, args);
                    });
                    return commandExecutor.execute(callable, method);
                }
                if (implementation != null && instanceMethod.getDeclaringClass().isAssignableFrom(implementation.getClass())) {
                    return instanceMethod.invoke(implementation, args);
                }
                return instanceMethod.invoke(instance, args);
            }
        };
        return (T)Proxy.newProxyInstance(clazz.getClassLoader(), new Class[] { clazz }, handler);
    }
    
    private static Method getMethod(final Method method, final Object instance, final Object implementation) throws NoSuchMethodException {
        final Tuple<Method, Class<?>> key = new Tuple<Method, Class<?>>(method, instance.getClass());
        Method instanceMethod = ProxyBuilder.METHODS_MAPPING.get(key);
        if (instanceMethod == null) {
            if (implementation != null) {
                try {
                    instanceMethod = implementation.getClass().getMethod(method.getName(), method.getParameterTypes());
                }
                catch (final NoSuchMethodException e) {
                    try {
                        instanceMethod = instance.getClass().getMethod(method.getName() + "Async", method.getParameterTypes());
                    }
                    catch (final Exception e2) {
                        instanceMethod = instance.getClass().getMethod(method.getName(), method.getParameterTypes());
                    }
                }
            }
            else {
                try {
                    instanceMethod = instance.getClass().getMethod(method.getName() + "Async", method.getParameterTypes());
                }
                catch (final NoSuchMethodException e) {
                    instanceMethod = instance.getClass().getMethod(method.getName(), method.getParameterTypes());
                }
            }
            ProxyBuilder.METHODS_MAPPING.put(key, instanceMethod);
        }
        return instanceMethod;
    }
    
    static {
        METHODS_MAPPING = new ConcurrentHashMap<Tuple<Method, Class<?>>, Method>();
    }
    
    public interface Callback
    {
        Object execute(final Callable<RFuture<Object>> p0, final Method p1);
    }
}
