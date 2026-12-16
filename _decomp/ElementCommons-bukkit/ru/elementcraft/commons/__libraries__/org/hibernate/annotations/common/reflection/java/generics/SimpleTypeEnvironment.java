// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.util.Objects;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.HashMap;

final class SimpleTypeEnvironment implements TypeEnvironment
{
    private final HashMap<Type, Type> typeMap;
    private final TypeSwitch<Type> substitute;
    
    public SimpleTypeEnvironment(final Type[] formalTypeArgs, final Type[] actualTypeArgs) {
        this.typeMap = new HashMap<Type, Type>();
        this.substitute = new TypeSwitch<Type>() {
            @Override
            public Type caseClass(final Class classType) {
                return classType;
            }
            
            @Override
            public Type caseGenericArrayType(final GenericArrayType genericArrayType) {
                final Type originalComponentType = genericArrayType.getGenericComponentType();
                final Type boundComponentType = SimpleTypeEnvironment.this.bind(originalComponentType);
                if (originalComponentType == boundComponentType) {
                    return genericArrayType;
                }
                return TypeFactory.createArrayType(boundComponentType);
            }
            
            @Override
            public Type caseParameterizedType(final ParameterizedType parameterizedType) {
                final Type[] originalArguments = parameterizedType.getActualTypeArguments();
                final Type[] boundArguments = SimpleTypeEnvironment.this.substitute(originalArguments);
                if (this.areSame(originalArguments, boundArguments)) {
                    return parameterizedType;
                }
                return new ParameterizedTypeImpl(parameterizedType.getRawType(), boundArguments, parameterizedType.getOwnerType());
            }
            
            private boolean areSame(final Object[] array1, final Object[] array2) {
                if (array1.length != array2.length) {
                    return false;
                }
                for (int i = 0; i < array1.length; ++i) {
                    if (array1[i] != array2[i]) {
                        return false;
                    }
                }
                return true;
            }
            
            @Override
            public Type caseTypeVariable(final TypeVariable typeVariable) {
                final Type type = SimpleTypeEnvironment.this.typeMap.get(typeVariable);
                if (type == null) {
                    return typeVariable;
                }
                return type;
            }
            
            @Override
            public Type caseWildcardType(final WildcardType wildcardType) {
                return wildcardType;
            }
        };
        for (int i = 0; i < formalTypeArgs.length; ++i) {
            this.typeMap.put(formalTypeArgs[i], actualTypeArgs[i]);
        }
    }
    
    @Override
    public Type bind(final Type type) {
        return this.substitute.doSwitch(type);
    }
    
    private Type[] substitute(final Type[] types) {
        final Type[] substTypes = new Type[types.length];
        for (int i = 0; i < substTypes.length; ++i) {
            substTypes[i] = this.bind(types[i]);
        }
        return substTypes;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || SimpleTypeEnvironment.class != o.getClass()) {
            return false;
        }
        final SimpleTypeEnvironment that = (SimpleTypeEnvironment)o;
        return Objects.equals(this.typeMap, that.typeMap);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.typeMap);
    }
}
