// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.lang.reflect.TypeVariable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public final class TypeEnvironmentFactory
{
    private TypeEnvironmentFactory() {
    }
    
    public static TypeEnvironment getEnvironment(final Class context) {
        if (context == null) {
            return IdentityTypeEnvironment.INSTANCE;
        }
        return createEnvironment(context);
    }
    
    public static TypeEnvironment getEnvironment(final Type context) {
        if (context == null) {
            return IdentityTypeEnvironment.INSTANCE;
        }
        return createEnvironment(context);
    }
    
    public static TypeEnvironment getEnvironment(final Type t, final TypeEnvironment context) {
        return CompoundTypeEnvironment.create(getEnvironment(t), context);
    }
    
    public static TypeEnvironment toApproximatingEnvironment(final TypeEnvironment context) {
        return CompoundTypeEnvironment.create(new ApproximatingTypeEnvironment(), context);
    }
    
    private static TypeEnvironment createEnvironment(final Type context) {
        return new TypeSwitch<TypeEnvironment>() {
            @Override
            public TypeEnvironment caseClass(final Class classType) {
                return CompoundTypeEnvironment.create(TypeEnvironmentFactory.createSuperTypeEnvironment(classType), TypeEnvironmentFactory.getEnvironment(classType.getSuperclass()));
            }
            
            @Override
            public TypeEnvironment caseParameterizedType(final ParameterizedType parameterizedType) {
                return TypeEnvironmentFactory.createEnvironment(parameterizedType);
            }
            
            @Override
            public TypeEnvironment defaultCase(final Type t) {
                throw new IllegalArgumentException("Invalid type for generating environment: " + t);
            }
        }.doSwitch(context);
    }
    
    private static TypeEnvironment createSuperTypeEnvironment(final Class clazz) {
        final Class superclass = clazz.getSuperclass();
        if (superclass == null) {
            return IdentityTypeEnvironment.INSTANCE;
        }
        final Type genericSuperclass = clazz.getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            return IdentityTypeEnvironment.INSTANCE;
        }
        if (genericSuperclass instanceof ParameterizedType) {
            final Type[] formalArgs = superclass.getTypeParameters();
            final Type[] actualArgs = ((ParameterizedType)genericSuperclass).getActualTypeArguments();
            return new SimpleTypeEnvironment(formalArgs, actualArgs);
        }
        throw new AssertionError((Object)"Should be unreachable");
    }
    
    private static TypeEnvironment createEnvironment(final ParameterizedType t) {
        final Type[] tactuals = t.getActualTypeArguments();
        final Type rawType = t.getRawType();
        if (rawType instanceof Class) {
            final TypeVariable[] tparms = ((Class)rawType).getTypeParameters();
            return new SimpleTypeEnvironment(tparms, tactuals);
        }
        return IdentityTypeEnvironment.INSTANCE;
    }
}
