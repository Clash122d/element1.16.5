// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

class TypeFactory
{
    static ParameterizedType createParameterizedType(final Type rawType, final Type[] substTypeArgs, final Type ownerType) {
        return new ParameterizedTypeImpl(rawType, substTypeArgs, ownerType);
    }
    
    static Type createArrayType(final Type componentType) {
        if (componentType instanceof Class) {
            return Array.newInstance((Class<?>)componentType, 0).getClass();
        }
        return createGenericArrayType(componentType);
    }
    
    private static GenericArrayType createGenericArrayType(final Type componentType) {
        return new GenericArrayTypeImpl(componentType);
    }
}
