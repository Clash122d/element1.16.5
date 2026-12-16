// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import java.util.Collection;

public class PropertySetterAccessException extends PropertyAccessException
{
    public PropertySetterAccessException(final Throwable cause, final Class<?> persistentClass, final String propertyName, final Class<?> expectedType, final Object target, final Object value) {
        super(cause, String.format("IllegalArgumentException occurred while calling setter for property [%s.%s (expected type = %s)]; target = [%s], property value = [%s]", persistentClass.getName(), propertyName, expectedType.getName(), target, loggablePropertyValueString(value)), true, persistentClass, propertyName);
    }
    
    public static String loggablePropertyValueString(final Object value) {
        if (value instanceof Collection || value instanceof HibernateProxy) {
            return value.getClass().getSimpleName();
        }
        return value.toString();
    }
    
    @Override
    public String toString() {
        return super.originalMessage();
    }
}
