// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;
import java.lang.reflect.Type;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.util.List;
import java.lang.reflect.Constructor;

class AssistedConstructor<T>
{
    private final Constructor<T> constructor;
    private final ParameterListKey assistedParameters;
    private final List<Parameter> allParameters;
    
    public static <T> AssistedConstructor<T> create(final Constructor<T> constructor, final List<TypeLiteral<?>> parameterTypes) {
        return new AssistedConstructor<T>(constructor, parameterTypes);
    }
    
    private AssistedConstructor(final Constructor<T> constructor, final List<TypeLiteral<?>> parameterTypes) {
        this.constructor = constructor;
        final Annotation[][] annotations = constructor.getParameterAnnotations();
        final List<Type> typeList = (List<Type>)Lists.newArrayList();
        this.allParameters = new ArrayList<Parameter>();
        for (int i = 0; i < parameterTypes.size(); ++i) {
            final Parameter parameter = new Parameter(parameterTypes.get(i).getType(), annotations[i]);
            this.allParameters.add(parameter);
            if (parameter.isProvidedByFactory()) {
                typeList.add(parameter.getType());
            }
        }
        this.assistedParameters = new ParameterListKey(typeList);
    }
    
    public ParameterListKey getAssistedParameters() {
        return this.assistedParameters;
    }
    
    public List<Parameter> getAllParameters() {
        return this.allParameters;
    }
    
    public Set<Class<?>> getDeclaredExceptions() {
        return new HashSet<Class<?>>(Arrays.asList(this.constructor.getExceptionTypes()));
    }
    
    public T newInstance(final Object[] args) throws Throwable {
        this.constructor.setAccessible(true);
        try {
            return this.constructor.newInstance(args);
        }
        catch (final InvocationTargetException e) {
            throw e.getCause();
        }
    }
    
    @Override
    public String toString() {
        return this.constructor.toString();
    }
}
