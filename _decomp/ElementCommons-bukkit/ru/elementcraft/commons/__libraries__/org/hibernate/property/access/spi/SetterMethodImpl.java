// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AbstractSetterMethodSerialForm;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertySetterAccessException;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyAccessException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class SetterMethodImpl implements Setter
{
    private static final CoreMessageLogger LOG;
    private final Class<?> containerClass;
    private final String propertyName;
    private final Method setterMethod;
    private final boolean isPrimitive;
    
    public SetterMethodImpl(final Class<?> containerClass, final String propertyName, final Method setterMethod) {
        this.containerClass = containerClass;
        this.propertyName = propertyName;
        this.setterMethod = setterMethod;
        this.isPrimitive = setterMethod.getParameterTypes()[0].isPrimitive();
    }
    
    @Override
    public void set(final Object target, final Object value) {
        try {
            this.setterMethod.invoke(target, value);
        }
        catch (final NullPointerException npe) {
            if (value == null && this.isPrimitive) {
                throw new PropertyAccessException(npe, "Null value was assigned to a property of primitive type", true, this.containerClass, this.propertyName);
            }
            throw new PropertyAccessException(npe, "NullPointerException occurred while calling", true, this.containerClass, this.propertyName);
        }
        catch (final InvocationTargetException ite) {
            final Throwable cause = ite.getCause();
            if (cause instanceof Error) {
                throw (Error)cause;
            }
            throw new PropertyAccessException(cause, "Exception occurred inside", true, this.containerClass, this.propertyName);
        }
        catch (final IllegalAccessException iae) {
            throw new PropertyAccessException(iae, "IllegalAccessException occurred while calling", true, this.containerClass, this.propertyName);
        }
        catch (final IllegalArgumentException iae2) {
            if (value == null && this.isPrimitive) {
                throw new PropertyAccessException(iae2, "Null value was assigned to a property of primitive type", true, this.containerClass, this.propertyName);
            }
            final Class<?> expectedType = this.setterMethod.getParameterTypes()[0];
            SetterMethodImpl.LOG.illegalPropertySetterArgument(this.containerClass.getName(), this.propertyName);
            SetterMethodImpl.LOG.expectedType(expectedType.getName(), (value == null) ? null : value.getClass().getName());
            throw new PropertySetterAccessException(iae2, this.containerClass, this.propertyName, expectedType, target, value);
        }
    }
    
    public Class<?> getContainerClass() {
        return this.containerClass;
    }
    
    @Override
    public String getMethodName() {
        return this.setterMethod.getName();
    }
    
    @Override
    public Method getMethod() {
        return this.setterMethod;
    }
    
    private Object writeReplace() {
        return new SerialForm(this.containerClass, this.propertyName, this.setterMethod);
    }
    
    static {
        LOG = CoreLogging.messageLogger(SetterMethodImpl.class);
    }
    
    private static class SerialForm extends AbstractSetterMethodSerialForm implements Serializable
    {
        private SerialForm(final Class<?> containerClass, final String propertyName, final Method method) {
            super(containerClass, propertyName, method);
        }
        
        private Object readResolve() {
            return new SetterMethodImpl(this.getContainerClass(), this.getPropertyName(), this.resolveMethod());
        }
    }
}
