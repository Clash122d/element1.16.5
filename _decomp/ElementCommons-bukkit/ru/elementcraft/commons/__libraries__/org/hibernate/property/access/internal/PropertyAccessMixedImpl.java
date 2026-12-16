// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterFieldImpl;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessBuildingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessMixedImpl implements PropertyAccess
{
    private final PropertyAccessStrategy strategy;
    private final Getter getter;
    private final Setter setter;
    
    public PropertyAccessMixedImpl(final PropertyAccessStrategy strategy, final Class<?> containerJavaType, final String propertyName) {
        this.strategy = strategy;
        final AccessType propertyAccessType = AccessStrategyHelper.getAccessType(containerJavaType, propertyName);
        switch (propertyAccessType) {
            case FIELD: {
                final Field field = AccessStrategyHelper.fieldOrNull(containerJavaType, propertyName);
                if (field == null) {
                    throw new PropertyAccessBuildingException("Could not locate field for property named [" + containerJavaType.getName() + "#" + propertyName);
                }
                this.getter = fieldGetter(containerJavaType, propertyName, field);
                this.setter = fieldSetter(containerJavaType, propertyName, field);
                break;
            }
            case PROPERTY: {
                final Method getterMethod = ReflectHelper.getterMethodOrNull(containerJavaType, propertyName);
                if (getterMethod == null) {
                    throw new PropertyAccessBuildingException("Could not locate getter for property named [" + containerJavaType.getName() + "#" + propertyName);
                }
                final Method setterMethod = ReflectHelper.findSetterMethod(containerJavaType, propertyName, getterMethod.getReturnType());
                this.getter = propertyGetter(containerJavaType, propertyName, getterMethod);
                this.setter = propertySetter(containerJavaType, propertyName, setterMethod);
                break;
            }
            default: {
                throw new PropertyAccessBuildingException("Invalid access type " + propertyAccessType + " for property named [" + containerJavaType.getName() + "#" + propertyName);
            }
        }
    }
    
    private static Getter fieldGetter(final Class<?> containerJavaType, final String propertyName, final Field field) {
        return new GetterFieldImpl(containerJavaType, propertyName, field);
    }
    
    private static Setter fieldSetter(final Class<?> containerJavaType, final String propertyName, final Field field) {
        return new SetterFieldImpl(containerJavaType, propertyName, field);
    }
    
    private static Getter propertyGetter(final Class<?> containerJavaType, final String propertyName, final Method method) {
        return new GetterMethodImpl(containerJavaType, propertyName, method);
    }
    
    private static Setter propertySetter(final Class<?> containerJavaType, final String propertyName, final Method method) {
        return (method == null) ? null : new SetterMethodImpl(containerJavaType, propertyName, method);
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
