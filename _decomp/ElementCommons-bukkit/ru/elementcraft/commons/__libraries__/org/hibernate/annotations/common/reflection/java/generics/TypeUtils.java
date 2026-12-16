// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.util.Map;
import java.util.Collection;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public class TypeUtils
{
    public static boolean isResolved(final Type t) {
        return new TypeSwitch<Boolean>() {
            @Override
            public Boolean caseClass(final Class classType) {
                return true;
            }
            
            @Override
            public Boolean caseGenericArrayType(final GenericArrayType genericArrayType) {
                return TypeUtils.isResolved(genericArrayType.getGenericComponentType());
            }
            
            @Override
            public Boolean caseParameterizedType(final ParameterizedType parameterizedType) {
                final Type[] actualTypeArguments;
                final Type[] typeArgs = actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (final Type arg : actualTypeArguments) {
                    if (!TypeUtils.isResolved(arg)) {
                        return false;
                    }
                }
                return TypeUtils.isResolved(parameterizedType.getRawType());
            }
            
            @Override
            public Boolean caseTypeVariable(final TypeVariable typeVariable) {
                return false;
            }
            
            @Override
            public Boolean caseWildcardType(final WildcardType wildcardType) {
                return TypeUtils.areResolved(wildcardType.getUpperBounds()) && TypeUtils.areResolved(wildcardType.getLowerBounds());
            }
        }.doSwitch(t);
    }
    
    private static Boolean areResolved(final Type[] types) {
        for (final Type t : types) {
            if (!isResolved(t)) {
                return false;
            }
        }
        return true;
    }
    
    public static Class<? extends Collection> getCollectionClass(final Type type) {
        return new TypeSwitch<Class<? extends Collection>>() {
            @Override
            public Class<? extends Collection> caseClass(final Class clazz) {
                return TypeUtils.isCollectionClass(clazz) ? clazz : null;
            }
            
            @Override
            public Class<? extends Collection> caseParameterizedType(final ParameterizedType parameterizedType) {
                return TypeUtils.getCollectionClass(parameterizedType.getRawType());
            }
            
            @Override
            public Class<? extends Collection> caseWildcardType(final WildcardType wildcardType) {
                final Type[] upperBounds = wildcardType.getUpperBounds();
                if (upperBounds.length == 0) {
                    return null;
                }
                return TypeUtils.getCollectionClass(upperBounds[0]);
            }
            
            @Override
            public Class<? extends Collection> defaultCase(final Type t) {
                return null;
            }
        }.doSwitch(type);
    }
    
    private static boolean isCollectionClass(final Class<?> clazz) {
        return Collection.class.isAssignableFrom(clazz) || Map.class.isAssignableFrom(clazz);
    }
    
    public static boolean isSimple(final Type type) {
        return new TypeSwitch<Boolean>() {
            @Override
            public Boolean caseClass(final Class clazz) {
                return !clazz.isArray() && !TypeUtils.isCollectionClass(clazz);
            }
            
            @Override
            public Boolean caseParameterizedType(final ParameterizedType parameterizedType) {
                return TypeUtils.isSimple(parameterizedType.getRawType());
            }
            
            @Override
            public Boolean caseWildcardType(final WildcardType wildcardType) {
                return TypeUtils.areSimple(wildcardType.getUpperBounds()) && TypeUtils.areSimple(wildcardType.getLowerBounds());
            }
            
            @Override
            public Boolean defaultCase(final Type t) {
                return false;
            }
        }.doSwitch(type);
    }
    
    private static Boolean areSimple(final Type[] types) {
        for (final Type t : types) {
            if (!isSimple(t)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isVoid(final Type type) {
        return Void.TYPE.equals(type);
    }
    
    public static boolean isArray(final Type t) {
        return new TypeSwitch<Boolean>() {
            @Override
            public Boolean caseClass(final Class clazz) {
                return clazz.isArray();
            }
            
            @Override
            public Boolean caseGenericArrayType(final GenericArrayType genericArrayType) {
                return TypeUtils.isSimple(genericArrayType.getGenericComponentType());
            }
            
            @Override
            public Boolean defaultCase(final Type type) {
                return false;
            }
        }.doSwitch(t);
    }
    
    public static boolean isCollection(final Type t) {
        return getCollectionClass(t) != null;
    }
}
