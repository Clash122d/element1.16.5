// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AbstractFieldSerialForm;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyAccessException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class SetterFieldImpl implements Setter
{
    private final Class<?> containerClass;
    private final String propertyName;
    private final Field field;
    private final Method setterMethod;
    
    public SetterFieldImpl(final Class<?> containerClass, final String propertyName, final Field field) {
        this.containerClass = containerClass;
        this.propertyName = propertyName;
        this.field = field;
        this.setterMethod = ReflectHelper.setterMethodOrNull(containerClass, propertyName, field.getType());
    }
    
    public Class<?> getContainerClass() {
        return this.containerClass;
    }
    
    public String getPropertyName() {
        return this.propertyName;
    }
    
    public Field getField() {
        return this.field;
    }
    
    @Override
    public void set(final Object target, final Object value) {
        try {
            this.field.set(target, value);
        }
        catch (final Exception e) {
            if (value == null && this.field.getType().isPrimitive()) {
                throw new PropertyAccessException(e, String.format(Locale.ROOT, "Null value was assigned to a property [%s.%s] of primitive type", this.containerClass, this.propertyName), true, this.containerClass, this.propertyName);
            }
            final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(value);
            String valueType;
            if (lazyInitializer != null) {
                valueType = lazyInitializer.getEntityName();
            }
            else if (value != null) {
                valueType = value.getClass().getTypeName();
            }
            else {
                valueType = "<unknown>";
            }
            throw new PropertyAccessException(e, String.format(Locale.ROOT, "Could not set value of type [%s]", valueType), true, this.containerClass, this.propertyName);
        }
    }
    
    @Override
    public String getMethodName() {
        return (this.setterMethod != null) ? this.setterMethod.getName() : null;
    }
    
    @Override
    public Method getMethod() {
        return this.setterMethod;
    }
    
    private Object writeReplace() {
        return new SerialForm(this.containerClass, this.propertyName, this.field);
    }
    
    private static class SerialForm extends AbstractFieldSerialForm implements Serializable
    {
        private final Class<?> containerClass;
        private final String propertyName;
        
        private SerialForm(final Class<?> containerClass, final String propertyName, final Field field) {
            super(field);
            this.containerClass = containerClass;
            this.propertyName = propertyName;
        }
        
        private Object readResolve() {
            return new SetterFieldImpl(this.containerClass, this.propertyName, this.resolveField());
        }
    }
}
