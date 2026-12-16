// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.shadow;

import java.lang.reflect.Constructor;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;

final class BeanUtils
{
    public static Method getMatchingMethod(final Class<?> clazz, final String methodName, final Class<?>[] parameterTypes) {
        try {
            final Method method = clazz.getDeclaredMethod(methodName, parameterTypes);
            Reflection.ensureAccessible(method);
            return method;
        }
        catch (final NoSuchMethodException ex) {
            Method bestMatch = null;
            float bestMatchCost = Float.MAX_VALUE;
            for (final Method method2 : clazz.getDeclaredMethods()) {
                Label_0142: {
                    if (method2.getName().equals(methodName)) {
                        final Class<?>[] methodsParams = method2.getParameterTypes();
                        if (methodsParams.length == parameterTypes.length) {
                            for (int i = 0; i < methodsParams.length; ++i) {
                                if (!isAssignmentCompatible(methodsParams[i], parameterTypes[i])) {
                                    break Label_0142;
                                }
                            }
                            final float cost = getTotalTransformationCost(parameterTypes, method2.getParameterTypes());
                            if (cost < bestMatchCost) {
                                bestMatch = method2;
                                bestMatchCost = cost;
                            }
                        }
                    }
                }
            }
            if (bestMatch == null && clazz.getSuperclass() != null) {
                bestMatch = getMatchingMethod(clazz.getSuperclass(), methodName, parameterTypes);
            }
            if (bestMatch == null && clazz.getInterfaces() != null) {
                final Class<?>[] interfaces2;
                final Class<?>[] interfaces = interfaces2 = clazz.getInterfaces();
                for (final Class<?> j : interfaces2) {
                    bestMatch = getMatchingMethod(j, methodName, parameterTypes);
                    if (bestMatch != null) {
                        break;
                    }
                }
            }
            return bestMatch;
        }
    }
    
    public static Constructor<?> getMatchingConstructor(final Class<?> clazz, final Class<?>[] parameterTypes) {
        try {
            final Constructor<?> constructor = clazz.getDeclaredConstructor(parameterTypes);
            Reflection.ensureAccessible(constructor);
            return constructor;
        }
        catch (final NoSuchMethodException ex) {
            Constructor<?> bestMatch = null;
            float bestMatchCost = Float.MAX_VALUE;
            for (final Constructor<?> constructor2 : clazz.getDeclaredConstructors()) {
                final Class<?>[] methodsParams = constructor2.getParameterTypes();
                Label_0123: {
                    if (methodsParams.length == parameterTypes.length) {
                        for (int n = 0; n < methodsParams.length; ++n) {
                            if (!isAssignmentCompatible(methodsParams[n], parameterTypes[n])) {
                                break Label_0123;
                            }
                        }
                        final float cost = getTotalTransformationCost(parameterTypes, constructor2.getParameterTypes());
                        if (cost < bestMatchCost) {
                            bestMatch = constructor2;
                            bestMatchCost = cost;
                        }
                    }
                }
            }
            return bestMatch;
        }
    }
    
    private static float getTotalTransformationCost(final Class<?>[] srcArgs, final Class<?>[] destArgs) {
        float totalCost = 0.0f;
        for (int i = 0; i < srcArgs.length; ++i) {
            final Class<?> srcClass = srcArgs[i];
            final Class<?> destClass = destArgs[i];
            totalCost += getObjectTransformationCost(srcClass, destClass);
        }
        return totalCost;
    }
    
    private static float getObjectTransformationCost(Class<?> srcClass, final Class<?> destClass) {
        float cost = 0.0f;
        while (srcClass != null && !destClass.equals(srcClass)) {
            if (destClass.isPrimitive()) {
                final Class<?> destClassWrapperClazz = getPrimitiveWrapper(destClass);
                if (destClassWrapperClazz != null && destClassWrapperClazz.equals(srcClass)) {
                    cost += 0.25f;
                    break;
                }
            }
            if (destClass.isInterface() && isAssignmentCompatible(destClass, srcClass)) {
                cost += 0.25f;
                break;
            }
            ++cost;
            srcClass = srcClass.getSuperclass();
        }
        if (srcClass == null) {
            cost += 1.5f;
        }
        return cost;
    }
    
    private static boolean isAssignmentCompatible(final Class<?> parameterType, final Class<?> parameterization) {
        if (parameterType.isAssignableFrom(parameterization)) {
            return true;
        }
        if (parameterType.isPrimitive()) {
            final Class<?> parameterWrapperClazz = getPrimitiveWrapper(parameterType);
            if (parameterWrapperClazz != null) {
                return parameterWrapperClazz.equals(parameterization);
            }
        }
        return false;
    }
    
    private static Class<?> getPrimitiveWrapper(final Class<?> primitiveType) {
        if (primitiveType == Integer.TYPE) {
            return Integer.class;
        }
        if (primitiveType == Long.TYPE) {
            return Long.class;
        }
        if (primitiveType == Boolean.TYPE) {
            return Boolean.class;
        }
        if (primitiveType == Byte.TYPE) {
            return Byte.class;
        }
        if (primitiveType == Character.TYPE) {
            return Character.class;
        }
        if (primitiveType == Float.TYPE) {
            return Float.class;
        }
        if (primitiveType == Double.TYPE) {
            return Double.class;
        }
        if (primitiveType == Short.TYPE) {
            return Short.class;
        }
        if (primitiveType == Void.TYPE) {
            return Void.class;
        }
        return null;
    }
    
    private BeanUtils() {
    }
}
