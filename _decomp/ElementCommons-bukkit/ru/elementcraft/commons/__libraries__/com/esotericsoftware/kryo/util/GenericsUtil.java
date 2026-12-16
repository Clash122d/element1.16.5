// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;
import java.lang.reflect.WildcardType;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.Type;

public class GenericsUtil
{
    public static Type resolveType(final Class fromClass, final Class toClass, Type type) {
        if (type instanceof Class) {
            return type;
        }
        if (type instanceof TypeVariable) {
            return resolveTypeVariable(fromClass, toClass, type, true);
        }
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType)type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            int dimensions = 1;
            while (true) {
                type = ((GenericArrayType)type).getGenericComponentType();
                if (!(type instanceof GenericArrayType)) {
                    break;
                }
                ++dimensions;
            }
            final Type componentType = resolveType(fromClass, toClass, type);
            if (!(componentType instanceof Class)) {
                return type;
            }
            if (dimensions == 1) {
                return Array.newInstance((Class<?>)componentType, 0).getClass();
            }
            return Array.newInstance((Class<?>)componentType, new int[dimensions]).getClass();
        }
        else {
            if (!(type instanceof WildcardType)) {
                throw new KryoException("Unable to resolve type: " + type);
            }
            final Type upperBound = ((WildcardType)type).getUpperBounds()[0];
            if (upperBound != Object.class) {
                return resolveType(fromClass, toClass, upperBound);
            }
            final Type[] lowerBounds = ((WildcardType)type).getLowerBounds();
            if (lowerBounds.length != 0) {
                return resolveType(fromClass, toClass, lowerBounds[0]);
            }
            return Object.class;
        }
    }
    
    private static Type resolveTypeVariable(final Class fromClass, final Class current, Type type, final boolean first) {
        final Type genericSuper = current.getGenericSuperclass();
        if (!(genericSuper instanceof ParameterizedType)) {
            return type;
        }
        final Class superClass = current.getSuperclass();
        if (superClass != fromClass) {
            final Type resolved = resolveTypeVariable(fromClass, superClass, type, false);
            if (resolved instanceof Class) {
                return resolved;
            }
            type = resolved;
        }
        final String name = type.toString();
        final TypeVariable[] params = superClass.getTypeParameters();
        for (int i = 0, n = params.length; i < n; ++i) {
            final TypeVariable param = params[i];
            if (param.getName().equals(name)) {
                final Type arg = ((ParameterizedType)genericSuper).getActualTypeArguments()[i];
                if (arg instanceof Class) {
                    return arg;
                }
                if (arg instanceof ParameterizedType) {
                    return resolveType(fromClass, current, arg);
                }
                if (arg instanceof GenericArrayType) {
                    return resolveType(fromClass, current, arg);
                }
                if (arg instanceof TypeVariable) {
                    if (first) {
                        return type;
                    }
                    return arg;
                }
            }
        }
        return type;
    }
    
    public static Type[] resolveTypeParameters(final Class fromClass, final Class toClass, Type type) {
        if (type instanceof ParameterizedType) {
            final Type[] actualArgs = ((ParameterizedType)type).getActualTypeArguments();
            final int n = actualArgs.length;
            final Type[] generics = new Type[n];
            for (int i = 0; i < n; ++i) {
                generics[i] = resolveType(fromClass, toClass, actualArgs[i]);
            }
            return generics;
        }
        if (type instanceof GenericArrayType) {
            do {
                type = ((GenericArrayType)type).getGenericComponentType();
            } while (type instanceof GenericArrayType);
            return resolveTypeParameters(fromClass, toClass, type);
        }
        return null;
    }
}
