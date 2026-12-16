// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public class TypeSwitch<T>
{
    public final T doSwitch(final Type type) {
        if (type instanceof Class) {
            return this.caseClass((Class)type);
        }
        if (type instanceof GenericArrayType) {
            return this.caseGenericArrayType((GenericArrayType)type);
        }
        if (type instanceof ParameterizedType) {
            return this.caseParameterizedType((ParameterizedType)type);
        }
        if (type instanceof TypeVariable) {
            return this.caseTypeVariable((TypeVariable)type);
        }
        if (type instanceof WildcardType) {
            return this.caseWildcardType((WildcardType)type);
        }
        return this.defaultCase(type);
    }
    
    public T caseWildcardType(final WildcardType wildcardType) {
        return this.defaultCase(wildcardType);
    }
    
    public T caseTypeVariable(final TypeVariable typeVariable) {
        return this.defaultCase(typeVariable);
    }
    
    public T caseClass(final Class classType) {
        return this.defaultCase(classType);
    }
    
    public T caseGenericArrayType(final GenericArrayType genericArrayType) {
        return this.defaultCase(genericArrayType);
    }
    
    public T caseParameterizedType(final ParameterizedType parameterizedType) {
        return this.defaultCase(parameterizedType);
    }
    
    public T defaultCase(final Type t) {
        return null;
    }
}
