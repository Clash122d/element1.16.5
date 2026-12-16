// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal.aop;

import java.util.NavigableMap;
import java.util.function.Function;
import java.util.List;
import java.util.Deque;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.function.Consumer;
import java.util.function.BiFunction;
import java.util.Iterator;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import java.util.TreeMap;
import java.util.Map;
import java.util.HashMap;
import com.sekwah.advancedportals.shadowed.inject.internal.BytecodeGen;
import java.lang.reflect.Executable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class ClassBuilding
{
    private static final Method[] OVERRIDABLE_OBJECT_METHODS;
    
    private ClassBuilding() {
    }
    
    public static String signature(final Constructor<?> constructor) {
        return signature("<init>", constructor.getParameterTypes());
    }
    
    public static String signature(final Method method) {
        return signature(method.getName(), method.getParameterTypes());
    }
    
    private static String signature(final String name, final Class<?>[] parameterTypes) {
        final StringBuilder signature = new StringBuilder(name);
        for (final Class<?> type : parameterTypes) {
            signature.append(';').append(type.getName());
        }
        return signature.toString();
    }
    
    public static boolean canEnhance(final Executable member) {
        return canAccess(member, ClassDefining.hasPackageAccess());
    }
    
    public static BytecodeGen.EnhancerBuilder buildEnhancerBuilder(final Class<?> hostClass) {
        final Map<String, Object> methodPartitions = new HashMap<String, Object>();
        Method method = null;
        visitMethodHierarchy(hostClass, method -> {
            if ((method.getModifiers() & 0x8) == 0x0) {
                partitionMethod(method, methodPartitions);
            }
            return;
        });
        final Map<String, Method> enhanceableMethods = new TreeMap<String, Method>();
        final Map<Method, Method> bridgeDelegates = new HashMap<Method, Method>();
        final TypeLiteral<?> hostType = TypeLiteral.get(hostClass);
        for (final Object partition : methodPartitions.values()) {
            if (partition instanceof Method) {
                method = (Method)partition;
                if ((method.getModifiers() & 0x10) != 0x0) {
                    continue;
                }
                enhanceableMethods.put(signature(method), method);
            }
            else {
                ((MethodPartition)partition).collectEnhanceableMethods(hostType, method -> enhanceableMethods.put(signature(method), method), bridgeDelegates);
            }
        }
        return new EnhancerBuilderImpl(hostClass, enhanceableMethods.values(), bridgeDelegates);
    }
    
    private static void partitionMethod(final Method method, final Map<String, Object> partitions) {
        final String name = method.getName();
        final String partitionKey = new StringBuilder(12 + String.valueOf(name).length()).append(name).append('/').append(method.getParameterCount()).toString();
        partitions.merge(partitionKey, method, (BiFunction<? super Method, ? super Method, ? extends Method>)ClassBuilding::mergeMethods);
    }
    
    private static Object mergeMethods(final Object existing, final Object added) {
        final Method newMethod = (Method)added;
        if (existing instanceof Method) {
            return new MethodPartition((Method)existing, newMethod);
        }
        return ((MethodPartition)existing).addCandidate(newMethod);
    }
    
    private static void visitMethodHierarchy(final Class<?> hostClass, final Consumer<Method> visitor) {
        final Deque<Class<?>[]> interfaceStack = new ArrayDeque<Class<?>[]>();
        final String hostPackage = ClassDefining.hasPackageAccess() ? packageName(hostClass.getName()) : null;
        for (Class<?> clazz = hostClass; clazz != Object.class && clazz != null; clazz = clazz.getSuperclass()) {
            final boolean samePackage = hostPackage != null && hostPackage.equals(packageName(clazz.getName()));
            visitMembers(clazz.getDeclaredMethods(), samePackage, visitor);
            pushInterfaces(interfaceStack, clazz.getInterfaces());
        }
        for (final Method method : ClassBuilding.OVERRIDABLE_OBJECT_METHODS) {
            visitor.accept(method);
        }
        final List<Class<?>> interfaces = new ArrayList<Class<?>>();
        while (!interfaceStack.isEmpty()) {
            for (final Class<?> intf : interfaceStack.pop()) {
                if (mergeInterface(interfaces, intf)) {
                    pushInterfaces(interfaceStack, intf.getInterfaces());
                }
            }
        }
        for (final Class<?> intf2 : interfaces) {
            visitMembers(intf2.getDeclaredMethods(), false, visitor);
        }
    }
    
    private static void pushInterfaces(final Deque<Class<?>[]> interfaceStack, final Class<?>[] interfaces) {
        if (interfaces.length > 0) {
            interfaceStack.push(interfaces);
        }
    }
    
    private static boolean mergeInterface(final List<Class<?>> interfaces, final Class<?> candidate) {
        for (int i = 0, len = interfaces.size(); i < len; ++i) {
            final Class<?> existingInterface = interfaces.get(i);
            if (existingInterface == candidate) {
                return false;
            }
            if (existingInterface.isAssignableFrom(candidate)) {
                interfaces.add(i, candidate);
                return true;
            }
        }
        return interfaces.add(candidate);
    }
    
    private static String packageName(final String className) {
        return className.substring(0, className.lastIndexOf(46) + 1);
    }
    
    private static Method[] getOverridableObjectMethods() {
        final List<Method> objectMethods = new ArrayList<Method>();
        visitMembers(Object.class.getDeclaredMethods(), false, method -> {
            if ((method.getModifiers() & 0x18) == 0x0 && !"finalize".equals(method.getName())) {
                objectMethods.add(method);
            }
            return;
        });
        return objectMethods.toArray(new Method[0]);
    }
    
    public static boolean canFastInvoke(final Executable member) {
        final int modifiers = member.getModifiers() & 0x3;
        if (ClassDefining.hasPackageAccess()) {
            return modifiers != 2;
        }
        final boolean visible = modifiers == 1 && isPublic(member.getDeclaringClass());
        if (visible) {
            for (final Class<?> type : member.getParameterTypes()) {
                if (!isPublic(type)) {
                    return false;
                }
            }
        }
        return visible;
    }
    
    private static boolean isPublic(final Class<?> clazz) {
        return (clazz.getModifiers() & 0x1) != 0x0;
    }
    
    public static Function<String, BiFunction<Object, Object[], Object>> buildFastClass(final Class<?> hostClass) {
        final NavigableMap<String, Executable> glueMap = new TreeMap<String, Executable>();
        visitFastConstructors(hostClass, ctor -> glueMap.put(signature(ctor), ctor));
        visitFastMethods(hostClass, method -> glueMap.put(signature(method), method));
        return new FastClass(hostClass).glue(glueMap);
    }
    
    private static void visitFastConstructors(final Class<?> hostClass, final Consumer<Constructor<?>> visitor) {
        if (ClassDefining.hasPackageAccess()) {
            visitMembers(hostClass.getDeclaredConstructors(), true, visitor);
        }
        else {
            for (final Constructor<?> constructor : hostClass.getConstructors()) {
                visitor.accept(constructor);
            }
        }
    }
    
    private static void visitFastMethods(final Class<?> hostClass, final Consumer<Method> visitor) {
        if (ClassDefining.hasPackageAccess()) {
            visitMembers(hostClass.getDeclaredMethods(), true, visitor);
        }
        else {
            for (final Method method : hostClass.getMethods()) {
                if (hostClass == method.getDeclaringClass()) {
                    visitor.accept(method);
                }
            }
        }
    }
    
    static <T extends Executable> void visitMembers(final T[] members, final boolean samePackage, final Consumer<T> visitor) {
        for (final T member : members) {
            if (canAccess(member, samePackage)) {
                visitor.accept(member);
            }
        }
    }
    
    private static boolean canAccess(final Executable member, final boolean samePackage) {
        final int modifiers = member.getModifiers();
        return (modifiers & 0x5) != 0x0 || (samePackage && (modifiers & 0x2) == 0x0);
    }
    
    static {
        OVERRIDABLE_OBJECT_METHODS = getOverridableObjectMethods();
    }
}
