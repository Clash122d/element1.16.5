// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.introspector;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.util.Map;
import java.beans.FeatureDescriptor;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.util.ArrayUtils;
import java.lang.annotation.Annotation;
import java.util.List;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.error.YAMLException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.beans.PropertyDescriptor;

public class MethodProperty extends GenericProperty
{
    private final PropertyDescriptor property;
    private final boolean readable;
    private final boolean writable;
    private static final String TRANSIENT = "transient";
    
    private static Type discoverGenericType(final PropertyDescriptor property) {
        final Method readMethod = property.getReadMethod();
        if (readMethod != null) {
            return readMethod.getGenericReturnType();
        }
        final Method writeMethod = property.getWriteMethod();
        if (writeMethod != null) {
            final Type[] paramTypes = writeMethod.getGenericParameterTypes();
            if (paramTypes.length > 0) {
                return paramTypes[0];
            }
        }
        return null;
    }
    
    public MethodProperty(final PropertyDescriptor property) {
        super(property.getName(), property.getPropertyType(), discoverGenericType(property));
        this.property = property;
        this.readable = (property.getReadMethod() != null);
        this.writable = (property.getWriteMethod() != null);
    }
    
    @Override
    public void set(final Object object, final Object value) throws Exception {
        if (!this.writable) {
            throw new YAMLException("No writable property '" + this.getName() + "' on class: " + object.getClass().getName());
        }
        this.property.getWriteMethod().invoke(object, value);
    }
    
    @Override
    public Object get(final Object object) {
        try {
            this.property.getReadMethod().setAccessible(true);
            return this.property.getReadMethod().invoke(object, new Object[0]);
        }
        catch (final Exception e) {
            throw new YAMLException("Unable to find getter for property '" + this.property.getName() + "' on object " + object + ":" + e);
        }
    }
    
    @Override
    public List<Annotation> getAnnotations() {
        List<Annotation> annotations;
        if (this.isReadable() && this.isWritable()) {
            annotations = ArrayUtils.toUnmodifiableCompositeList(this.property.getReadMethod().getAnnotations(), this.property.getWriteMethod().getAnnotations());
        }
        else if (this.isReadable()) {
            annotations = ArrayUtils.toUnmodifiableList(this.property.getReadMethod().getAnnotations());
        }
        else {
            annotations = ArrayUtils.toUnmodifiableList(this.property.getWriteMethod().getAnnotations());
        }
        return annotations;
    }
    
    @Override
    public <A extends Annotation> A getAnnotation(final Class<A> annotationType) {
        A annotation = null;
        if (this.isReadable()) {
            annotation = this.property.getReadMethod().getAnnotation(annotationType);
        }
        if (annotation == null && this.isWritable()) {
            annotation = this.property.getWriteMethod().getAnnotation(annotationType);
        }
        return annotation;
    }
    
    @Override
    public boolean isWritable() {
        return this.writable;
    }
    
    @Override
    public boolean isReadable() {
        return this.readable;
    }
    
    private static boolean isTransient(final FeatureDescriptor fd) {
        return Boolean.TRUE.equals(fd.getValue("transient"));
    }
    
    static boolean addPublicFields(final Class<?> type, final Map<String, Property> properties) {
        boolean inaccessableFieldsExist = false;
        try {
            for (final PropertyDescriptor property : Introspector.getBeanInfo(type).getPropertyDescriptors()) {
                final Method readMethod = property.getReadMethod();
                if ((readMethod == null || !readMethod.getName().equals("getClass")) && !isTransient(property)) {
                    properties.put(property.getName(), new MethodProperty(property));
                }
            }
        }
        catch (final IntrospectionException e) {
            throw new YAMLException(e);
        }
        for (Class<?> c = type; c != null; c = c.getSuperclass()) {
            for (final Field field : c.getDeclaredFields()) {
                final int modifiers = field.getModifiers();
                if (!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers)) {
                    if (Modifier.isPublic(modifiers)) {
                        properties.put(field.getName(), new FieldProperty(field));
                    }
                    else {
                        inaccessableFieldsExist = true;
                    }
                }
            }
        }
        return inaccessableFieldsExist;
    }
}
