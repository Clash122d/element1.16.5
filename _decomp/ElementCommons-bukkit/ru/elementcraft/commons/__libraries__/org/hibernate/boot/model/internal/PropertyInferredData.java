// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Access;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.ReflectionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;

public class PropertyInferredData implements PropertyData
{
    private final AccessType defaultAccess;
    private final XProperty property;
    private final ReflectionManager reflectionManager;
    private final XClass declaringClass;
    
    public PropertyInferredData(final XClass declaringClass, final XProperty property, final String propertyAccessor, final ReflectionManager reflectionManager) {
        this.declaringClass = declaringClass;
        this.property = property;
        this.defaultAccess = AccessType.getAccessStrategy(propertyAccessor);
        this.reflectionManager = reflectionManager;
    }
    
    @Override
    public String toString() {
        return String.format("PropertyInferredData{property=%s, declaringClass=%s}", this.property, this.declaringClass);
    }
    
    @Override
    public AccessType getDefaultAccess() throws MappingException {
        AccessType accessType = this.defaultAccess;
        AccessType jpaAccessType = AccessType.DEFAULT;
        final Access access = this.property.getAnnotation(Access.class);
        if (access != null) {
            jpaAccessType = AccessType.getAccessStrategy(access.value());
        }
        if (jpaAccessType != AccessType.DEFAULT) {
            accessType = jpaAccessType;
        }
        return accessType;
    }
    
    @Override
    public String getPropertyName() throws MappingException {
        return this.property.getName();
    }
    
    @Override
    public XClass getPropertyClass() throws MappingException {
        if (this.property.isAnnotationPresent(Target.class)) {
            return this.reflectionManager.toXClass(this.property.getAnnotation(Target.class).value());
        }
        return this.property.getType();
    }
    
    @Override
    public XClass getClassOrElement() throws MappingException {
        if (this.property.isAnnotationPresent(Target.class)) {
            return this.reflectionManager.toXClass(this.property.getAnnotation(Target.class).value());
        }
        return this.property.getClassOrElementClass();
    }
    
    @Override
    public XClass getClassOrPluralElement() throws MappingException {
        if (this.property.isAnnotationPresent(Target.class)) {
            return this.reflectionManager.toXClass(this.property.getAnnotation(Target.class).value());
        }
        if (this.property.isCollection()) {
            return this.property.getElementClass();
        }
        return this.property.getClassOrElementClass();
    }
    
    @Override
    public String getClassOrElementName() throws MappingException {
        return this.getClassOrElement().getName();
    }
    
    @Override
    public String getTypeName() throws MappingException {
        return this.getPropertyClass().getName();
    }
    
    @Override
    public XProperty getProperty() {
        return this.property;
    }
    
    @Override
    public XClass getDeclaringClass() {
        return this.declaringClass;
    }
}
