// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.util.Arrays;
import java.util.Collection;
import java.util.TreeSet;
import java.util.Iterator;
import java.util.Objects;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Collections;
import java.util.Map;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.annotation.Annotation;

class AnnotationInvocationHandler implements Annotation, InvocationHandler, Serializable
{
    private static final long serialVersionUID = 8615044376674805680L;
    private static final Map<Class<?>, Class<?>> primitiveWrapperMap;
    private final Class<? extends Annotation> annotationType;
    private final Map<String, Object> values;
    private final int hashCode;
    
    AnnotationInvocationHandler(final Class<? extends Annotation> annotationType, final Map<String, Object> values) throws AnnotationFormatException {
        final Class[] interfaces = annotationType.getInterfaces();
        if (annotationType.isAnnotation() && interfaces.length == 1 && interfaces[0] == Annotation.class) {
            this.annotationType = annotationType;
            this.values = Collections.unmodifiableMap((Map<? extends String, ?>)normalize(annotationType, values));
            this.hashCode = this.calculateHashCode();
            return;
        }
        throw new AnnotationFormatException(annotationType.getName() + " is not an annotation type");
    }
    
    static Map<String, Object> normalize(final Class<? extends Annotation> annotationType, final Map<String, Object> values) throws AnnotationFormatException {
        final Set<String> missing = new HashSet<String>();
        final Set<String> invalid = new HashSet<String>();
        final Map<String, Object> valid = new HashMap<String, Object>();
        for (final Method element : annotationType.getDeclaredMethods()) {
            final String elementName = element.getName();
            if (values.containsKey(elementName)) {
                Class<?> returnType = element.getReturnType();
                if (returnType.isPrimitive()) {
                    returnType = AnnotationInvocationHandler.primitiveWrapperMap.get(returnType);
                }
                if (returnType.isInstance(values.get(elementName))) {
                    valid.put(elementName, values.get(elementName));
                }
                else {
                    invalid.add(elementName);
                }
            }
            else if (element.getDefaultValue() != null) {
                valid.put(elementName, element.getDefaultValue());
            }
            else {
                missing.add(elementName);
            }
        }
        if (!missing.isEmpty()) {
            throw new AnnotationFormatException("Missing value(s) for " + String.join(",", missing));
        }
        if (!invalid.isEmpty()) {
            throw new AnnotationFormatException("Incompatible type(s) provided for " + String.join(",", invalid));
        }
        return valid;
    }
    
    @Override
    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
        if (this.values.containsKey(method.getName())) {
            return this.values.get(method.getName());
        }
        return method.invoke(this, args);
    }
    
    @Override
    public Class<? extends Annotation> annotationType() {
        return this.annotationType;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        if (!this.annotationType.isInstance(other)) {
            return false;
        }
        final Annotation that = (Annotation)this.annotationType.cast(other);
        for (final Map.Entry<String, Object> element : this.values.entrySet()) {
            final Object value = element.getValue();
            Object otherValue;
            try {
                otherValue = that.annotationType().getMethod(element.getKey(), (Class<?>[])new Class[0]).invoke(that, new Object[0]);
            }
            catch (final ReflectiveOperationException e) {
                throw new RuntimeException(e);
            }
            if (!Objects.deepEquals(value, otherValue)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append('@').append(this.annotationType.getName()).append('(');
        final Set<String> sorted = new TreeSet<String>(this.values.keySet());
        for (final String elementName : sorted) {
            String value;
            if (this.values.get(elementName).getClass().isArray()) {
                value = Arrays.deepToString(new Object[] { this.values.get(elementName) }).replaceAll("^\\[\\[", "[").replaceAll("]]$", "]");
            }
            else {
                value = this.values.get(elementName).toString();
            }
            result.append(elementName).append('=').append(value).append(", ");
        }
        if (this.values.size() > 0) {
            result.delete(result.length() - 2, result.length());
        }
        result.append(")");
        return result.toString();
    }
    
    private int calculateHashCode() {
        int hashCode = 0;
        for (final Map.Entry<String, Object> element : this.values.entrySet()) {
            hashCode += (127 * element.getKey().hashCode() ^ this.calculateHashCode(element.getValue()));
        }
        return hashCode;
    }
    
    private int calculateHashCode(final Object element) {
        if (!element.getClass().isArray()) {
            return element.hashCode();
        }
        if (element instanceof Object[]) {
            return Arrays.hashCode((Object[])element);
        }
        if (element instanceof byte[]) {
            return Arrays.hashCode((byte[])element);
        }
        if (element instanceof short[]) {
            return Arrays.hashCode((short[])element);
        }
        if (element instanceof int[]) {
            return Arrays.hashCode((int[])element);
        }
        if (element instanceof long[]) {
            return Arrays.hashCode((long[])element);
        }
        if (element instanceof char[]) {
            return Arrays.hashCode((char[])element);
        }
        if (element instanceof float[]) {
            return Arrays.hashCode((float[])element);
        }
        if (element instanceof double[]) {
            return Arrays.hashCode((double[])element);
        }
        if (element instanceof boolean[]) {
            return Arrays.hashCode((boolean[])element);
        }
        return Objects.hashCode(element);
    }
    
    static {
        (primitiveWrapperMap = new HashMap<Class<?>, Class<?>>()).put(Boolean.TYPE, Boolean.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Byte.TYPE, Byte.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Character.TYPE, Character.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Short.TYPE, Short.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Integer.TYPE, Integer.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Long.TYPE, Long.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Double.TYPE, Double.class);
        AnnotationInvocationHandler.primitiveWrapperMap.put(Float.TYPE, Float.class);
    }
}
