// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.lang.reflect.Type;

final class ApproximatingTypeEnvironment implements TypeEnvironment
{
    @Override
    public Type bind(final Type type) {
        final Type result = this.fineApproximation(type);
        assert TypeUtils.isResolved(result);
        return result;
    }
    
    private Type fineApproximation(final Type type) {
        return new TypeSwitch<Type>() {
            @Override
            public Type caseWildcardType(final WildcardType wildcardType) {
                return wildcardType;
            }
            
            @Override
            public Type caseClass(final Class classType) {
                return classType;
            }
            
            @Override
            public Type caseGenericArrayType(final GenericArrayType genericArrayType) {
                if (TypeUtils.isResolved(genericArrayType)) {
                    return genericArrayType;
                }
                final Type componentType = genericArrayType.getGenericComponentType();
                final Type boundComponentType = ApproximatingTypeEnvironment.this.bind(componentType);
                if (boundComponentType instanceof Class) {
                    return Array.newInstance((Class<?>)boundComponentType, 0).getClass();
                }
                return Object[].class;
            }
            
            @Override
            public Type caseParameterizedType(final ParameterizedType parameterizedType) {
                if (TypeUtils.isResolved(parameterizedType)) {
                    return parameterizedType;
                }
                if (!TypeUtils.isCollection(parameterizedType)) {
                    return Object.class;
                }
                final Type[] typeArguments = parameterizedType.getActualTypeArguments();
                final Type[] approximatedTypeArguments = new Type[typeArguments.length];
                for (int i = 0; i < typeArguments.length; ++i) {
                    approximatedTypeArguments[i] = ApproximatingTypeEnvironment.this.coarseApproximation(typeArguments[i]);
                }
                return new ParameterizedTypeImpl(ApproximatingTypeEnvironment.this.bind(parameterizedType.getRawType()), approximatedTypeArguments, parameterizedType.getOwnerType());
            }
            
            @Override
            public Type defaultCase(final Type t) {
                return ApproximatingTypeEnvironment.this.coarseApproximation(t);
            }
        }.doSwitch(type);
    }
    
    private Type coarseApproximation(final Type type) {
        final Type result = new TypeSwitch<Type>() {
            @Override
            public Type caseWildcardType(final WildcardType wildcardType) {
                return this.approximateTo(wildcardType.getUpperBounds());
            }
            
            @Override
            public Type caseGenericArrayType(final GenericArrayType genericArrayType) {
                if (TypeUtils.isResolved(genericArrayType)) {
                    return genericArrayType;
                }
                return Object[].class;
            }
            
            @Override
            public Type caseParameterizedType(final ParameterizedType parameterizedType) {
                if (TypeUtils.isResolved(parameterizedType)) {
                    return parameterizedType;
                }
                return parameterizedType.getRawType();
            }
            
            @Override
            public Type caseTypeVariable(final TypeVariable typeVariable) {
                return this.approximateTo(typeVariable.getBounds());
            }
            
            private Type approximateTo(final Type[] bounds) {
                return ApproximatingTypeEnvironment.this.coarseApproximation(bounds[0]);
            }
            
            @Override
            public Type defaultCase(final Type t) {
                return t;
            }
        }.doSwitch(type);
        assert TypeUtils.isResolved(result);
        return result;
    }
    
    @Override
    public String toString() {
        return "approximated_types";
    }
}
