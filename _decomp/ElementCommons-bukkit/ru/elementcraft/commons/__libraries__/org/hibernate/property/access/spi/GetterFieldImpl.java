// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AbstractFieldSerialForm;
import java.io.ObjectStreamException;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class GetterFieldImpl implements Getter
{
    private final Class<?> containerClass;
    private final String propertyName;
    private final Field field;
    private final Method getterMethod;
    
    public GetterFieldImpl(final Class<?> containerClass, final String propertyName, final Field field) {
        this(containerClass, propertyName, field, ReflectHelper.findGetterMethodForFieldAccess(field, propertyName));
    }
    
    GetterFieldImpl(final Class<?> containerClass, final String propertyName, final Field field, final Method getterMethod) {
        this.containerClass = containerClass;
        this.propertyName = propertyName;
        this.field = field;
        this.getterMethod = getterMethod;
    }
    
    @Override
    public Object get(final Object owner) {
        try {
            return this.field.get(owner);
        }
        catch (final Exception e) {
            throw new PropertyAccessException(String.format(Locale.ROOT, "Error accessing field [%s] by reflection for persistent property [%s#%s] : %s", this.field.toGenericString(), this.containerClass.getName(), this.propertyName, owner), e);
        }
    }
    
    @Override
    public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
        return this.get(owner);
    }
    
    @Override
    public Class<?> getReturnTypeClass() {
        return this.field.getType();
    }
    
    @Override
    public Type getReturnType() {
        return this.field.getGenericType();
    }
    
    public Field getField() {
        return this.field;
    }
    
    @Override
    public Member getMember() {
        return this.getField();
    }
    
    @Override
    public String getMethodName() {
        return (this.getterMethod != null) ? this.getterMethod.getName() : null;
    }
    
    @Override
    public Method getMethod() {
        return this.getterMethod;
    }
    
    private Object writeReplace() throws ObjectStreamException {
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
            return new GetterFieldImpl(this.containerClass, this.propertyName, this.resolveField());
        }
    }
}
