// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.util;

import java.util.Set;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.lang.reflect.Constructor;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.proxy.annotation.Proxies;
import java.util.function.UnaryOperator;
import java.lang.reflect.Method;

public final class Util
{
    private static final Method PRIVATE_LOOKUP_IN;
    private static final Method DESCRIPTOR_STRING;
    
    private Util() {
    }
    
    public static boolean mojangMapped() {
        return classExists("net.minecraft.server.level.ServerPlayer");
    }
    
    public static boolean classExists(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final ClassNotFoundException ex) {
            return false;
        }
    }
    
    public static <E extends Throwable> E sneakyThrow(final Throwable ex) throws E, Throwable {
        throw ex;
    }
    
    public static <T> T sneakyThrows(final ThrowingSupplier<T> supplier) {
        try {
            return supplier.get();
        }
        catch (final Throwable ex) {
            throw (RuntimeException)sneakyThrow(ex);
        }
    }
    
    public static boolean isSynthetic(final int modifiers) {
        return (modifiers & 0x1000) != 0x0;
    }
    
    public static Class<?> findProxiedClass(final Class<?> proxyInterface, final UnaryOperator<String> classMapper) {
        if (!proxyInterface.isInterface()) {
            throw new IllegalArgumentException(proxyInterface.getTypeName() + " is not an interface annotated with @Proxies.");
        }
        final Proxies proxies = proxyInterface.getDeclaredAnnotation(Proxies.class);
        if (proxies == null) {
            throw new IllegalArgumentException("interface " + proxyInterface.getTypeName() + " is not annotated with @Proxies.");
        }
        if (proxies.value() == Object.class && proxies.className().isEmpty()) {
            throw new IllegalArgumentException("@Proxies annotation must either have value() or className() set. Interface: " + proxyInterface.getTypeName());
        }
        if (proxies.value() != Object.class) {
            return proxies.value();
        }
        try {
            return Class.forName(classMapper.apply(proxies.className()));
        }
        catch (final ClassNotFoundException ex) {
            throw new IllegalArgumentException("Could not find class for @Proxied className() " + proxies.className() + ".");
        }
    }
    
    private static Method findMethod(final Class<?> holder, final String name, final Class<?>... paramTypes) {
        try {
            return holder.getDeclaredMethod(name, paramTypes);
        }
        catch (final ReflectiveOperationException ex) {
            return null;
        }
    }
    
    public static MethodHandle handleForDefaultMethod(final Class<?> interfaceClass, final Method method) throws Throwable {
        if (Util.PRIVATE_LOOKUP_IN == null) {
            final Constructor<MethodHandles.Lookup> constructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class);
            constructor.setAccessible(true);
            return constructor.newInstance(interfaceClass).in(interfaceClass).unreflectSpecial(method, interfaceClass);
        }
        return ((MethodHandles.Lookup)Util.PRIVATE_LOOKUP_IN.invoke(null, interfaceClass, MethodHandles.lookup())).findSpecial(interfaceClass, method.getName(), MethodType.methodType(method.getReturnType(), method.getParameterTypes()), interfaceClass);
    }
    
    public static List<Class<?>> topDownInterfaceHierarchy(final Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalStateException("Expected an interface, got " + cls);
        }
        final Set<Class<?>> set = new LinkedHashSet<Class<?>>();
        set.add(cls);
        interfaces(cls, set);
        final List<Class<?>> list = new ArrayList<Class<?>>(set);
        Collections.reverse(list);
        return Collections.unmodifiableList((List<? extends Class<?>>)list);
    }
    
    private static void interfaces(final Class<?> cls, final Collection<Class<?>> list) {
        for (final Class<?> iface : cls.getInterfaces()) {
            list.add(iface);
            interfaces(iface, list);
        }
    }
    
    public static String descriptorString(final Class<?> clazz) {
        if (Util.DESCRIPTOR_STRING != null) {
            try {
                return (String)Util.DESCRIPTOR_STRING.invoke(clazz, new Object[0]);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException("Failed to call Class#descriptorString", ex);
            }
        }
        if (clazz == Long.TYPE) {
            return "J";
        }
        if (clazz == Integer.TYPE) {
            return "I";
        }
        if (clazz == Character.TYPE) {
            return "C";
        }
        if (clazz == Short.TYPE) {
            return "S";
        }
        if (clazz == Byte.TYPE) {
            return "B";
        }
        if (clazz == Double.TYPE) {
            return "D";
        }
        if (clazz == Float.TYPE) {
            return "F";
        }
        if (clazz == Boolean.TYPE) {
            return "Z";
        }
        if (clazz == Void.TYPE) {
            return "V";
        }
        if (clazz.isArray()) {
            return "[" + descriptorString(clazz.getComponentType());
        }
        return 'L' + clazz.getName().replace('.', '/') + ';';
    }
    
    static {
        PRIVATE_LOOKUP_IN = findMethod(MethodHandles.class, "privateLookupIn", Class.class, MethodHandles.Lookup.class);
        DESCRIPTOR_STRING = findMethod(Class.class, "descriptorString", (Class<?>[])new Class[0]);
    }
    
    @FunctionalInterface
    public interface ThrowingSupplier<T>
    {
        T get() throws Throwable;
    }
}
