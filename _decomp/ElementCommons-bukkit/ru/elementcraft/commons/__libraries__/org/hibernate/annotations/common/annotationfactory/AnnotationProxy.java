// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.annotationfactory;

import java.util.Collection;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.Iterator;
import java.util.Collections;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.Map;
import java.lang.reflect.InvocationHandler;
import java.lang.annotation.Annotation;

public final class AnnotationProxy implements Annotation, InvocationHandler
{
    private final Class<? extends Annotation> annotationType;
    private final Map<Method, Object> values;
    
    public AnnotationProxy(final AnnotationDescriptor descriptor) {
        this.annotationType = descriptor.type();
        this.values = getAnnotationValues(this.annotationType, descriptor);
    }
    
    private static Map<Method, Object> getAnnotationValues(final Class<? extends Annotation> annotationType, final AnnotationDescriptor descriptor) {
        final Map<Method, Object> result = new HashMap<Method, Object>();
        int processedValuesFromDescriptor = 0;
        for (final Method m : annotationType.getDeclaredMethods()) {
            if (descriptor.containsElement(m.getName())) {
                result.put(m, descriptor.valueOf(m.getName()));
                ++processedValuesFromDescriptor;
            }
            else {
                if (m.getDefaultValue() == null) {
                    throw new IllegalArgumentException("No value provided for " + m.getName());
                }
                result.put(m, m.getDefaultValue());
            }
        }
        if (processedValuesFromDescriptor != descriptor.numberOfElements()) {
            throw new RuntimeException("Trying to instanciate " + annotationType + " with unknown elements");
        }
        return toSmallMap(result);
    }
    
    static <K, V> Map<K, V> toSmallMap(final Map<K, V> map) {
        switch (map.size()) {
            case 0: {
                return Collections.emptyMap();
            }
            case 1: {
                final Map.Entry<K, V> entry = map.entrySet().iterator().next();
                return Collections.singletonMap(entry.getKey(), entry.getValue());
            }
            default: {
                return map;
            }
        }
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        if (this.values.containsKey(method)) {
            return this.values.get(method);
        }
        return method.invoke(this, args);
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return this.annotationType;
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append('@').append(this.annotationType().getName()).append('(');
        for (final Method m : this.getRegisteredMethodsInAlphabeticalOrder()) {
            result.append(m.getName()).append('=').append(this.values.get(m)).append(", ");
        }
        if (this.values.size() > 0) {
            result.delete(result.length() - 2, result.length());
            result.append(")");
        }
        else {
            result.delete(result.length() - 1, result.length());
        }
        return result.toString();
    }
    
    private SortedSet<Method> getRegisteredMethodsInAlphabeticalOrder() {
        final SortedSet<Method> result = new TreeSet<Method>(new Comparator<Method>() {
            @Override
            public int compare(final Method o1, final Method o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
        result.addAll((Collection<?>)this.values.keySet());
        return result;
    }
}
