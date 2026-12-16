// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.reflect.Array;
import java.util.Collection;
import java.lang.reflect.GenericArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeSwitch;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Type;

final class JavaXArrayType extends JavaXType
{
    public JavaXArrayType(final Type type, final TypeEnvironment context, final JavaReflectionManager factory) {
        super(type, context, factory);
    }
    
    @Override
    public boolean isArray() {
        return true;
    }
    
    @Override
    public boolean isCollection() {
        return false;
    }
    
    @Override
    public XClass getElementClass() {
        return this.toXClass(this.getElementType());
    }
    
    private Type getElementType() {
        return new TypeSwitch<Type>() {
            @Override
            public Type caseClass(final Class classType) {
                return classType.getComponentType();
            }
            
            @Override
            public Type caseGenericArrayType(final GenericArrayType genericArrayType) {
                return genericArrayType.getGenericComponentType();
            }
            
            @Override
            public Type defaultCase(final Type t) {
                throw new IllegalArgumentException(t + " is not an array type");
            }
        }.doSwitch(this.approximate());
    }
    
    @Override
    public XClass getClassOrElementClass() {
        return this.getElementClass();
    }
    
    @Override
    public Class<? extends Collection> getCollectionClass() {
        return null;
    }
    
    @Override
    public XClass getMapKey() {
        return null;
    }
    
    @Override
    public XClass getType() {
        Type boundType = this.getElementType();
        if (boundType instanceof Class) {
            boundType = this.arrayTypeOf((Class)boundType);
        }
        return this.toXClass(boundType);
    }
    
    private Class<?> arrayTypeOf(final Class componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }
}
