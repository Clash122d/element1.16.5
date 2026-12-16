// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class Compatibility
{
    private static final Map<Class<?>, Class<?>> primitiveToWrapper;
    private static final Map<Class<?>, Class<?>> wrapperToPrimitive;
    
    private Compatibility() {
    }
    
    private static void map(final Class<?> primitive, final Class<?> wrapper) {
        Compatibility.primitiveToWrapper.put(primitive, wrapper);
        Compatibility.wrapperToPrimitive.put(wrapper, primitive);
    }
    
    public static boolean isWrapper(final Class<?> potentialWrapper) {
        return Compatibility.wrapperToPrimitive.containsKey(potentialWrapper);
    }
    
    public static Class<?> primitiveEquivalent(final Class<?> potentialWrapper) {
        assert isWrapper(potentialWrapper);
        return Compatibility.wrapperToPrimitive.get(potentialWrapper);
    }
    
    public static Class<?> wrapperEquivalent(final Class<?> primitive) {
        assert primitive.isPrimitive();
        return Compatibility.primitiveToWrapper.get(primitive);
    }
    
    public static boolean areAssignmentCompatible(final Class<?> to, final Class<?> from) {
        assert to != null;
        assert from != null;
        if (from == Void.class && !to.isPrimitive()) {
            return true;
        }
        if (to.isAssignableFrom(from)) {
            return true;
        }
        if (to.isPrimitive()) {
            if (from.isPrimitive()) {
                return areAssignmentCompatiblePrimitive(to, from);
            }
            if (isWrapper(from)) {
                return areAssignmentCompatiblePrimitive(to, primitiveEquivalent(from));
            }
        }
        return false;
    }
    
    private static boolean areAssignmentCompatiblePrimitive(final Class<?> to, final Class<?> from) {
        assert to != null;
        assert from != null;
        assert to.isPrimitive();
        assert from.isPrimitive();
        if (to == Boolean.TYPE) {
            return from == Boolean.TYPE;
        }
        if (to == Character.TYPE) {
            return from == Character.TYPE;
        }
        if (to == Byte.TYPE) {
            return from == Byte.TYPE;
        }
        if (isIntegralTypePrimitive(to)) {
            return from == Byte.TYPE || isCompatibleIntegralTypePrimitive(to, from) || isFloatingTypePrimitive(from);
        }
        return isFloatingTypePrimitive(to) && (from == Byte.TYPE || isIntegralTypePrimitive(from) || isCompatibleFloatingTypePrimitive(to, from));
    }
    
    public static boolean isIntegralType(final Class<?> potentialIntegral) {
        if (potentialIntegral.isPrimitive()) {
            return isIntegralTypePrimitive(potentialIntegral);
        }
        return isWrapper(potentialIntegral) && isIntegralTypePrimitive(primitiveEquivalent(potentialIntegral));
    }
    
    private static boolean isIntegralTypePrimitive(final Class<?> potentialIntegral) {
        assert potentialIntegral.isPrimitive();
        return potentialIntegral == Short.TYPE || potentialIntegral == Integer.TYPE || potentialIntegral == Long.TYPE;
    }
    
    private static boolean isCompatibleIntegralTypePrimitive(final Class<?> to, final Class<?> from) {
        assert isIntegralTypePrimitive(to);
        assert from.isPrimitive();
        if (to == Short.TYPE) {
            return from == Short.TYPE;
        }
        if (to == Integer.TYPE) {
            return from == Short.TYPE || from == Integer.TYPE;
        }
        return isIntegralTypePrimitive(from);
    }
    
    public static boolean isFloatingType(final Class<?> potentialFloating) {
        if (potentialFloating.isPrimitive()) {
            return isFloatingTypePrimitive(potentialFloating);
        }
        return isWrapper(potentialFloating) && isFloatingTypePrimitive(primitiveEquivalent(potentialFloating));
    }
    
    private static boolean isFloatingTypePrimitive(final Class<?> potentialFloating) {
        assert potentialFloating.isPrimitive();
        return potentialFloating == Float.TYPE || potentialFloating == Double.TYPE;
    }
    
    private static boolean isCompatibleFloatingTypePrimitive(final Class<?> to, final Class<?> from) {
        assert isFloatingTypePrimitive(to);
        assert from.isPrimitive();
        return (to == Float.TYPE) ? (from == Float.TYPE) : isFloatingTypePrimitive(from);
    }
    
    static {
        primitiveToWrapper = new ConcurrentHashMap<Class<?>, Class<?>>();
        wrapperToPrimitive = new ConcurrentHashMap<Class<?>, Class<?>>();
        map(Boolean.TYPE, Boolean.class);
        map(Character.TYPE, Character.class);
        map(Byte.TYPE, Byte.class);
        map(Short.TYPE, Short.class);
        map(Integer.TYPE, Integer.class);
        map(Long.TYPE, Long.class);
        map(Float.TYPE, Float.class);
        map(Double.TYPE, Double.class);
    }
}
