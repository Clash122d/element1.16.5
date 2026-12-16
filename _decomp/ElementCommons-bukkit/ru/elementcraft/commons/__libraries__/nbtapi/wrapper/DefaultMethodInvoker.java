// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi.wrapper;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Constructor;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.nbtapi.NbtApiException;
import java.util.Arrays;
import java.lang.reflect.Method;

class DefaultMethodInvoker
{
    private static Method invokeDefaultMethod;
    
    public static Object invokeDefault(final Class<?> srcInt, final Object target, final Method method, final Object[] args) {
        if (DefaultMethodInvoker.invokeDefaultMethod != null) {
            try {
                return DefaultMethodInvoker.invokeDefaultMethod.invoke(null, target, method, args);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new NbtApiException("Error while trying to invoke a default method for Java 9+. " + target + " " + method + " " + Arrays.toString(args), e);
            }
        }
        try {
            final Constructor<MethodHandles.Lookup> constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
            constructor.setAccessible(true);
            return constructor.newInstance(srcInt).in(srcInt).unreflectSpecial(method, srcInt).bindTo(target).invokeWithArguments(args);
        }
        catch (final Throwable e2) {
            throw new NbtApiException("Error while trying to invoke a default method for Java 8. " + target + " " + method + " " + Arrays.toString(args), e2);
        }
    }
    
    static {
        try {
            (DefaultMethodInvoker.invokeDefaultMethod = InvocationHandler.class.getDeclaredMethod("invokeDefault", Object.class, Method.class, Object[].class)).setAccessible(true);
        }
        catch (final NoSuchMethodException | SecurityException ex) {}
    }
}
