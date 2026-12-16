// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.EnhancedSetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.EnhancedGetterFieldImpl;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.EnhancedSetterImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessBuildingException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessEnhancedImpl implements PropertyAccess
{
    private final PropertyAccessStrategy strategy;
    private final Getter getter;
    private final Setter setter;
    
    public PropertyAccessEnhancedImpl(final PropertyAccessStrategy strategy, final Class<?> containerJavaType, final String propertyName, final AccessType classAccessType) {
        this.strategy = strategy;
        final AccessType propertyAccessType = (classAccessType == null) ? AccessStrategyHelper.getAccessType(containerJavaType, propertyName) : classAccessType;
        switch (propertyAccessType) {
            case FIELD: {
                final Field field = AccessStrategyHelper.fieldOrNull(containerJavaType, propertyName);
                if (field == null) {
                    throw new PropertyAccessBuildingException("Could not locate field for property named [" + containerJavaType.getName() + "#" + propertyName);
                }
                this.getter = new GetterFieldImpl(containerJavaType, propertyName, field);
                this.setter = new EnhancedSetterImpl(containerJavaType, propertyName, field);
                break;
            }
            case PROPERTY: {
                final Method getterMethod = ReflectHelper.getterMethodOrNull(containerJavaType, propertyName);
                if (getterMethod == null) {
                    throw new PropertyAccessBuildingException("Could not locate getter for property named [" + containerJavaType.getName() + "#" + propertyName);
                }
                this.getter = propertyGetter(classAccessType, containerJavaType, propertyName, getterMethod);
                this.setter = propertySetter(classAccessType, containerJavaType, propertyName, getterMethod.getReturnType());
                break;
            }
            default: {
                throw new PropertyAccessBuildingException("Invalid access type " + propertyAccessType + " for property named [" + containerJavaType.getName() + "#" + propertyName);
            }
        }
    }
    
    private static Getter propertyGetter(final AccessType classAccessType, final Class<?> containerJavaType, final String propertyName, final Method getterMethod) {
        if (classAccessType != null) {
            final AccessType explicitAccessType = AccessStrategyHelper.getAccessType(containerJavaType, propertyName);
            if (explicitAccessType == AccessType.FIELD) {
                final Field field = ReflectHelper.findField(containerJavaType, propertyName);
                return new EnhancedGetterFieldImpl(containerJavaType, propertyName, field, getterMethod);
            }
        }
        return new GetterMethodImpl(containerJavaType, propertyName, getterMethod);
    }
    
    private static Setter propertySetter(final AccessType classAccessType, final Class<?> containerJavaType, final String propertyName, final Class<?> fieldType) {
        if (classAccessType != null) {
            final AccessType explicitAccessType = AccessStrategyHelper.getAccessType(containerJavaType, propertyName);
            if (explicitAccessType == AccessType.FIELD) {
                final Field field = ReflectHelper.findField(containerJavaType, propertyName);
                return new EnhancedSetterImpl(containerJavaType, propertyName, field);
            }
        }
        final Method setterMethod = ReflectHelper.findSetterMethod(containerJavaType, propertyName, fieldType);
        return new EnhancedSetterMethodImpl(containerJavaType, propertyName, setterMethod);
    }
    
    @Override
    public PropertyAccessStrategy getPropertyAccessStrategy() {
        return this.strategy;
    }
    
    @Override
    public Getter getGetter() {
        return this.getter;
    }
    
    @Override
    public Setter getSetter() {
        return this.setter;
    }
}
