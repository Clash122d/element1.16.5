// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.Objects;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.lang.reflect.GenericArrayType;

class GenericArrayTypeImpl implements GenericArrayType
{
    private Type componentType;
    
    GenericArrayTypeImpl(final Type componentType) {
        this.componentType = componentType;
    }
    
    static Class<?> createArrayType(final Class<?> componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }
    
    static Type createArrayType(final Type componentType) {
        if (componentType instanceof Class) {
            return createArrayType((Class<?>)componentType);
        }
        return new GenericArrayTypeImpl(componentType);
    }
    
    @Override
    public Type getGenericComponentType() {
        return this.componentType;
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof GenericArrayType && Objects.equals(this.componentType, ((GenericArrayType)other).getGenericComponentType());
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.componentType);
    }
    
    @Override
    public String toString() {
        return this.componentType + "[]";
    }
}
