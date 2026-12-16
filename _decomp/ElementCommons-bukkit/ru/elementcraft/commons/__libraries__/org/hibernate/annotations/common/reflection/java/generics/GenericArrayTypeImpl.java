// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.util.Objects;
import java.lang.reflect.Type;
import java.lang.reflect.GenericArrayType;

public class GenericArrayTypeImpl implements GenericArrayType
{
    private final Type componentType;
    
    public GenericArrayTypeImpl(final Type componentType) {
        this.componentType = componentType;
    }
    
    @Override
    public Type getGenericComponentType() {
        return this.componentType;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof GenericArrayType)) {
            return false;
        }
        final GenericArrayType other = (GenericArrayType)obj;
        return Objects.equals(this.getGenericComponentType(), other.getGenericComponentType());
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.getGenericComponentType());
    }
}
