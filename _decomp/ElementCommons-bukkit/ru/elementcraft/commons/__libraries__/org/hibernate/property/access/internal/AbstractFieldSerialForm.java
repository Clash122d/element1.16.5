// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessSerializationException;
import java.lang.reflect.AccessibleObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Field;
import java.io.Serializable;

public abstract class AbstractFieldSerialForm implements Serializable
{
    private final Class<?> declaringClass;
    private final String fieldName;
    
    protected AbstractFieldSerialForm(final Field field) {
        this(field.getDeclaringClass(), field.getName());
    }
    
    protected AbstractFieldSerialForm(final Class<?> declaringClass, final String fieldName) {
        this.declaringClass = declaringClass;
        this.fieldName = fieldName;
    }
    
    protected Field resolveField() {
        try {
            final Field field = this.declaringClass.getDeclaredField(this.fieldName);
            ReflectHelper.ensureAccessibility(field);
            return field;
        }
        catch (final NoSuchFieldException e) {
            throw new PropertyAccessSerializationException("Unable to resolve field on deserialization : " + this.declaringClass.getName() + "#" + this.fieldName);
        }
    }
}
