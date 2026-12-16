// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.reflect.instances;

import java.nio.FloatBuffer;
import java.nio.ByteBuffer;
import java.util.WeakHashMap;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.reflect.accessors.MethodAccessor;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import java.util.Map;
import java.util.function.Supplier;

public final class InstanceCreator implements Supplier<Object>
{
    private static Map<Class<?>, Object> BANNED_PARAMETERS;
    private ConstructorAccessor constructor;
    private MethodAccessor factoryMethod;
    private Class<?>[] paramTypes;
    private boolean failed;
    private final Class<?> type;
    
    private InstanceCreator(final Class<?> type) {
        this.constructor = null;
        this.factoryMethod = null;
        this.paramTypes = null;
        this.failed = false;
        this.type = type;
    }
    
    public static InstanceCreator forClass(final Class<?> type) {
        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null.");
        }
        return new InstanceCreator(type);
    }
    
    private Object createInstance(final Class<?> clazz) {
        try {
            return DefaultInstances.DEFAULT.create(clazz);
        }
        catch (final Exception ignored) {
            return null;
        }
    }
    
    private Object[] createParams(final Class<?>[] paramTypes) {
        final Object[] params = new Object[paramTypes.length];
        for (int i = 0; i < paramTypes.length; ++i) {
            params[i] = this.createInstance(paramTypes[i]);
        }
        return params;
    }
    
    private boolean containsBannedParameter(final Class<?>[] paramTypes) {
        for (final Class<?> paramType : paramTypes) {
            if (InstanceCreator.BANNED_PARAMETERS.containsKey(paramType)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Object get() {
        final Object[] params = (Object[])((this.paramTypes != null) ? this.createParams(this.paramTypes) : null);
        if (this.constructor != null) {
            return this.constructor.invoke(params);
        }
        if (this.factoryMethod != null) {
            return this.factoryMethod.invoke(null, params);
        }
        if (this.failed) {
            return null;
        }
        Object result = null;
        int minCount = Integer.MAX_VALUE;
        for (final Constructor<?> testCtor : this.type.getDeclaredConstructors()) {
            final Class<?>[] paramTypes = testCtor.getParameterTypes();
            if (paramTypes.length <= minCount) {
                if (!this.containsBannedParameter(paramTypes)) {
                    final Object[] testParams = this.createParams(paramTypes);
                    try {
                        final ConstructorAccessor testAccessor = Accessors.getConstructorAccessor(testCtor);
                        result = testAccessor.invoke(testParams);
                        minCount = paramTypes.length;
                        this.constructor = testAccessor;
                        this.paramTypes = paramTypes;
                    }
                    catch (final Exception ex) {}
                }
            }
        }
        if (result != null) {
            return result;
        }
        minCount = Integer.MAX_VALUE;
        for (final Method testMethod : this.type.getDeclaredMethods()) {
            final int modifiers = testMethod.getModifiers();
            if (Modifier.isStatic(modifiers)) {
                if (Modifier.isPublic(modifiers)) {
                    if (testMethod.getReturnType() == this.type) {
                        final Class<?>[] paramTypes2 = testMethod.getParameterTypes();
                        if (paramTypes2.length <= minCount) {
                            if (!this.containsBannedParameter(paramTypes2)) {
                                final Object[] testParams2 = this.createParams(paramTypes2);
                                try {
                                    final MethodAccessor testAccessor2 = Accessors.getMethodAccessor(testMethod);
                                    result = testAccessor2.invoke(null, testParams2);
                                    minCount = paramTypes2.length;
                                    this.factoryMethod = testAccessor2;
                                    this.paramTypes = paramTypes2;
                                }
                                catch (final Exception ex2) {}
                            }
                        }
                    }
                }
            }
        }
        if (result == null) {
            this.failed = true;
        }
        return result;
    }
    
    static {
        InstanceCreator.BANNED_PARAMETERS = new WeakHashMap<Class<?>, Object>();
        try {
            InstanceCreator.BANNED_PARAMETERS.put(ByteBuffer.class, true);
            InstanceCreator.BANNED_PARAMETERS.put(FloatBuffer.class, true);
        }
        catch (final Throwable t) {}
    }
}
