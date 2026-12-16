// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeUtils;
import java.util.Collection;
import java.util.SortedMap;
import java.util.Map;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeSwitch;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.lang.reflect.Type;

final class JavaXCollectionType extends JavaXType
{
    public JavaXCollectionType(final Type type, final TypeEnvironment context, final JavaReflectionManager factory) {
        super(type, context, factory);
    }
    
    @Override
    public boolean isArray() {
        return false;
    }
    
    @Override
    public boolean isCollection() {
        return true;
    }
    
    @Override
    public XClass getElementClass() {
        return new TypeSwitch<XClass>() {
            @Override
            public XClass caseParameterizedType(final ParameterizedType parameterizedType) {
                final Type[] args = parameterizedType.getActualTypeArguments();
                final Class<? extends Collection> collectionClass = JavaXCollectionType.this.getCollectionClass();
                Type componentType;
                if (Map.class.isAssignableFrom(collectionClass) || SortedMap.class.isAssignableFrom(collectionClass)) {
                    componentType = args[1];
                }
                else {
                    componentType = args[0];
                }
                return JavaXCollectionType.this.toXClass(componentType);
            }
        }.doSwitch(this.approximate());
    }
    
    @Override
    public XClass getMapKey() {
        return new TypeSwitch<XClass>() {
            @Override
            public XClass caseParameterizedType(final ParameterizedType parameterizedType) {
                if (Map.class.isAssignableFrom(JavaXCollectionType.this.getCollectionClass())) {
                    return JavaXCollectionType.this.toXClass(parameterizedType.getActualTypeArguments()[0]);
                }
                return null;
            }
        }.doSwitch(this.approximate());
    }
    
    @Override
    public XClass getClassOrElementClass() {
        return this.toXClass(this.approximate());
    }
    
    @Override
    public Class<? extends Collection> getCollectionClass() {
        return TypeUtils.getCollectionClass(this.approximate());
    }
    
    @Override
    public XClass getType() {
        return this.toXClass(this.approximate());
    }
}
