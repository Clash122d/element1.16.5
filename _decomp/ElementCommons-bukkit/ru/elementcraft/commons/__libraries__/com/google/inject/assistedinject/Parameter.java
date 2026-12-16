// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.Annotations;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.com.google.inject.ConfigurationException;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.Provider;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

class Parameter
{
    private final Type type;
    private final boolean isAssisted;
    private final Annotation bindingAnnotation;
    private final boolean isProvider;
    private volatile Provider<?> provider;
    
    public Parameter(final Type type, final Annotation[] annotations) {
        this.type = type;
        this.bindingAnnotation = this.getBindingAnnotation(annotations);
        this.isAssisted = this.hasAssistedAnnotation(annotations);
        this.isProvider = this.isProvider(type);
    }
    
    public boolean isProvidedByFactory() {
        return this.isAssisted;
    }
    
    public Type getType() {
        return this.type;
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        if (this.isAssisted) {
            result.append("@Assisted ");
        }
        if (this.bindingAnnotation != null) {
            result.append(this.bindingAnnotation).append(' ');
        }
        return result.append(this.type).toString();
    }
    
    private boolean hasAssistedAnnotation(final Annotation[] annotations) {
        for (final Annotation annotation : annotations) {
            if (annotation.annotationType().equals(Assisted.class)) {
                return true;
            }
        }
        return false;
    }
    
    public Object getValue(final Injector injector) {
        if (null == this.provider) {
            synchronized (this) {
                if (null == this.provider) {
                    this.provider = (this.isProvider ? injector.getProvider(this.getBindingForType(this.getProvidedType(this.type))) : injector.getProvider(this.getPrimaryBindingKey()));
                }
            }
        }
        return this.isProvider ? this.provider : this.provider.get();
    }
    
    public boolean isBound(final Injector injector) {
        return this.isBound(injector, this.getPrimaryBindingKey()) || this.isBound(injector, this.fixAnnotations(this.getPrimaryBindingKey()));
    }
    
    private boolean isBound(final Injector injector, final Key<?> key) {
        try {
            return injector.getBinding(key) != null;
        }
        catch (final ConfigurationException e) {
            return false;
        }
    }
    
    public Key<?> fixAnnotations(final Key<?> key) {
        return (key.getAnnotation() == null) ? key : Key.get(key.getTypeLiteral(), key.getAnnotation().annotationType());
    }
    
    Key<?> getPrimaryBindingKey() {
        return this.isProvider ? this.getBindingForType(this.getProvidedType(this.type)) : this.getBindingForType(this.type);
    }
    
    private Type getProvidedType(final Type type) {
        return ((ParameterizedType)type).getActualTypeArguments()[0];
    }
    
    private boolean isProvider(final Type type) {
        return type instanceof ParameterizedType && ((ParameterizedType)type).getRawType() == Provider.class;
    }
    
    private Key<?> getBindingForType(final Type type) {
        return (this.bindingAnnotation != null) ? Key.get(type, this.bindingAnnotation) : Key.get(type);
    }
    
    private Annotation getBindingAnnotation(final Annotation[] annotations) {
        Annotation bindingAnnotation = null;
        for (final Annotation annotation : annotations) {
            if (Annotations.isBindingAnnotation(annotation.annotationType())) {
                Preconditions.checkArgument(bindingAnnotation == null, "Parameter has multiple binding annotations: %s and %s", bindingAnnotation, annotation);
                bindingAnnotation = annotation;
            }
        }
        return bindingAnnotation;
    }
}
