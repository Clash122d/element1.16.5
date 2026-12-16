// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

import java.lang.reflect.TypeVariable;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class GenericsHelper
{
    public static ParameterizedType extractParameterizedType(final Type base) {
        if (base == null) {
            return null;
        }
        final Class<?> clazz = extractClass(base);
        if (clazz == null) {
            return null;
        }
        final List<Type> types = new ArrayList<Type>();
        types.add(clazz.getGenericSuperclass());
        types.addAll(Arrays.asList(clazz.getGenericInterfaces()));
        for (Type type : types) {
            type = resolveType(type, base);
            if (type instanceof ParameterizedType) {
                final ParameterizedType parameterizedType = (ParameterizedType)type;
                if (AttributeConverter.class.equals(parameterizedType.getRawType())) {
                    return parameterizedType;
                }
            }
            final ParameterizedType parameterizedType = extractParameterizedType(type);
            if (parameterizedType != null) {
                return parameterizedType;
            }
        }
        return null;
    }
    
    private static Type resolveTypeVariable(final TypeVariable<?> typeVariable, final ParameterizedType context) {
        final Class<?> clazz = extractClass(context.getRawType());
        if (clazz == null) {
            return null;
        }
        final TypeVariable<?>[] typeParameters = clazz.getTypeParameters();
        for (int idx = 0; idx < typeParameters.length; ++idx) {
            if (typeVariable.getName().equals(typeParameters[idx].getName())) {
                return resolveType(context.getActualTypeArguments()[idx], context);
            }
        }
        return typeVariable;
    }
    
    public static Class<?> extractClass(final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            return extractClass(((ParameterizedType)type).getRawType());
        }
        return null;
    }
    
    private static Type resolveType(final Type target, final Type context) {
        if (target instanceof ParameterizedType) {
            return resolveParameterizedType((ParameterizedType)target, context);
        }
        if (target instanceof TypeVariable) {
            return resolveTypeVariable((TypeVariable<?>)target, (ParameterizedType)context);
        }
        return target;
    }
    
    private static ParameterizedType resolveParameterizedType(final ParameterizedType parameterizedType, final Type context) {
        final Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        final Type[] resolvedTypeArguments = new Type[actualTypeArguments.length];
        for (int idx = 0; idx < actualTypeArguments.length; ++idx) {
            resolvedTypeArguments[idx] = resolveType(actualTypeArguments[idx], context);
        }
        return new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return resolvedTypeArguments;
            }
            
            @Override
            public Type getRawType() {
                return parameterizedType.getRawType();
            }
            
            @Override
            public Type getOwnerType() {
                return parameterizedType.getOwnerType();
            }
        };
    }
}
