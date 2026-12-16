// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations;

import java.lang.reflect.InvocationTargetException;
import java.lang.invoke.SerializedLambda;
import java.util.function.Function;
import java.lang.reflect.Method;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.ref.MethodRefrence2;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.ref.MethodRefrence1;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.annotations.ref.MethodRefrence;
import java.util.HashSet;

public class FAUtil
{
    private static HashSet<String> cache;
    
    public static <T> T getAnnotation(final MethodRefrence method, final Class<T> annotation) {
        return getInternalMethod(method).getAnnotation(annotation);
    }
    
    public static <T, Z> T getAnnotation(final MethodRefrence1<Z> method, final Class<T> annotation) {
        return getInternalMethod(method).getAnnotation(annotation);
    }
    
    public static <T, Z, X> T getAnnotation(final MethodRefrence2<Z, X> method, final Class<T> annotation) {
        return getInternalMethod(method).getAnnotation(annotation);
    }
    
    public static Method getMethod(final MethodRefrence method) {
        return getInternalMethod(method);
    }
    
    public static <Z> Method getMethod(final MethodRefrence1<Z> method) {
        return getInternalMethod(method);
    }
    
    public static <T, Z> Method getMethod(final MethodRefrence2<T, Z> method) {
        return getInternalMethod(method);
    }
    
    public static void check(final MethodRefrence method, final Function<Method, Boolean> checker) {
        checkLambda(method, checker);
    }
    
    public static <T> T check(final MethodRefrence1<T> method, final Function<Method, Boolean> checker) {
        checkLambda(method, checker);
        return null;
    }
    
    public static <T, Z> T check(final MethodRefrence2<T, Z> method, final Function<Method, Boolean> checker) {
        checkLambda(method, checker);
        return null;
    }
    
    private static void checkLambda(final Object obj, final Function<Method, Boolean> callable) {
        if (FAUtil.cache.contains(obj.toString().split("/")[0])) {
            return;
        }
        final Method method = getInternalMethod(obj);
        if (method != null) {
            final Boolean noRechecking = callable.apply(method);
            if (noRechecking) {
                FAUtil.cache.add(obj.toString().split("/")[0]);
            }
        }
        FAUtil.cache.add(obj.toString().split("/")[0]);
    }
    
    private static Method getInternalMethod(final Object obj) {
        for (Class<?> cl = obj.getClass(); cl != null; cl = cl.getSuperclass()) {
            try {
                final Method m = cl.getDeclaredMethod("writeReplace", (Class<?>[])new Class[0]);
                m.setAccessible(true);
                final Object replacement = m.invoke(obj, new Object[0]);
                if (!(replacement instanceof SerializedLambda)) {
                    break;
                }
                final SerializedLambda l = (SerializedLambda)replacement;
                for (final Method method : Class.forName(l.getImplClass().replace('/', '.')).getDeclaredMethods()) {
                    if (method.getName().equals(l.getImplMethodName())) {
                        return method;
                    }
                }
            }
            catch (final IllegalAccessException | InvocationTargetException e) {
                break;
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    static {
        FAUtil.cache = new HashSet<String>();
    }
}
