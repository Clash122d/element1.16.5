// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.ObjectStreamException;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyAccessException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class GetterMethodImpl implements Getter
{
    private static final CoreMessageLogger LOG;
    private final Class<?> containerClass;
    private final String propertyName;
    private final Method getterMethod;
    
    public GetterMethodImpl(final Class<?> containerClass, final String propertyName, final Method getterMethod) {
        this.containerClass = containerClass;
        this.propertyName = propertyName;
        this.getterMethod = getterMethod;
    }
    
    @Override
    public Object get(final Object owner) {
        try {
            return this.getterMethod.invoke(owner, ArrayHelper.EMPTY_OBJECT_ARRAY);
        }
        catch (final InvocationTargetException ite) {
            final Throwable cause = ite.getCause();
            if (cause instanceof Error) {
                throw (Error)cause;
            }
            throw new PropertyAccessException(cause, "Exception occurred inside", false, this.containerClass, this.propertyName);
        }
        catch (final IllegalAccessException iae) {
            throw new PropertyAccessException(iae, "IllegalAccessException occurred while calling", false, this.containerClass, this.propertyName);
        }
        catch (final IllegalArgumentException iae2) {
            GetterMethodImpl.LOG.illegalPropertyGetterArgument(this.containerClass.getName(), this.propertyName);
            throw new PropertyAccessException(iae2, "IllegalArgumentException occurred calling", false, this.containerClass, this.propertyName);
        }
    }
    
    @Override
    public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
        return this.get(owner);
    }
    
    @Override
    public Class<?> getReturnTypeClass() {
        return this.getterMethod.getReturnType();
    }
    
    @Override
    public Type getReturnType() {
        return this.getterMethod.getGenericReturnType();
    }
    
    @Override
    public Member getMember() {
        return this.getterMethod;
    }
    
    @Override
    public String getMethodName() {
        return this.getterMethod.getName();
    }
    
    @Override
    public Method getMethod() {
        return this.getterMethod;
    }
    
    private Object writeReplace() throws ObjectStreamException {
        return new SerialForm(this.containerClass, this.propertyName, this.getterMethod);
    }
    
    static {
        LOG = CoreLogging.messageLogger(GetterMethodImpl.class);
    }
    
    private static class SerialForm implements Serializable
    {
        private final Class<?> containerClass;
        private final String propertyName;
        private final Class<?> declaringClass;
        private final String methodName;
        
        private SerialForm(final Class<?> containerClass, final String propertyName, final Method method) {
            this.containerClass = containerClass;
            this.propertyName = propertyName;
            this.declaringClass = method.getDeclaringClass();
            this.methodName = method.getName();
        }
        
        private Object readResolve() {
            return new GetterMethodImpl(this.containerClass, this.propertyName, this.resolveMethod());
        }
        
        private Method resolveMethod() {
            try {
                final Method method = this.declaringClass.getDeclaredMethod(this.methodName, (Class<?>[])new Class[0]);
                ReflectHelper.ensureAccessibility(method);
                return method;
            }
            catch (final NoSuchMethodException e) {
                throw new PropertyAccessSerializationException("Unable to resolve getter method on deserialization : " + this.declaringClass.getName() + "#" + this.methodName);
            }
        }
    }
}
