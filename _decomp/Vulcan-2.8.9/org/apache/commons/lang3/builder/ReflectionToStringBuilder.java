// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.builder;

import java.lang.reflect.AccessibleObject;
import org.apache.commons.lang3.ArraySorter;
import java.util.function.Function;
import java.util.Comparator;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import org.apache.commons.lang3.Validate;
import java.util.ArrayList;
import org.apache.commons.lang3.ArrayUtils;
import java.util.Collection;

public class ReflectionToStringBuilder extends ToStringBuilder
{
    private boolean appendStatics;
    private boolean appendTransients;
    private boolean excludeNullValues;
    protected String[] excludeFieldNames;
    private Class<?> upToClass;
    
    public static String toString(final Object o) {
        return toString(o, null, false, false, null);
    }
    
    public static String toString(final Object o, final ToStringStyle toStringStyle) {
        return toString(o, toStringStyle, false, false, null);
    }
    
    public static String toString(final Object o, final ToStringStyle toStringStyle, final boolean b) {
        return toString(o, toStringStyle, b, false, null);
    }
    
    public static String toString(final Object o, final ToStringStyle toStringStyle, final boolean b, final boolean b2) {
        return toString(o, toStringStyle, b, b2, null);
    }
    
    public static <T> String toString(final T t, final ToStringStyle toStringStyle, final boolean b, final boolean b2, final Class<? super T> clazz) {
        return new ReflectionToStringBuilder((T)t, toStringStyle, null, (Class<? super T>)clazz, b, b2).toString();
    }
    
    public static <T> String toString(final T t, final ToStringStyle toStringStyle, final boolean b, final boolean b2, final boolean b3, final Class<? super T> clazz) {
        return new ReflectionToStringBuilder((T)t, toStringStyle, null, (Class<? super T>)clazz, b, b2, b3).toString();
    }
    
    public static String toStringExclude(final Object o, final Collection<String> collection) {
        return toStringExclude(o, toNoNullStringArray(collection));
    }
    
    static String[] toNoNullStringArray(final Collection<String> collection) {
        if (collection == null) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        return toNoNullStringArray(collection.toArray());
    }
    
    static String[] toNoNullStringArray(final Object[] array) {
        final ArrayList list = new ArrayList(array.length);
        for (final Object o : array) {
            if (o != null) {
                list.add(o.toString());
            }
        }
        return (String[])list.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
    }
    
    public static String toStringExclude(final Object o, final String... excludeFieldNames) {
        return new ReflectionToStringBuilder(o).setExcludeFieldNames(excludeFieldNames).toString();
    }
    
    private static Object checkNotNull(final Object o) {
        return Validate.notNull(o, "obj", new Object[0]);
    }
    
    public ReflectionToStringBuilder(final Object o) {
        super(checkNotNull(o));
    }
    
    public ReflectionToStringBuilder(final Object o, final ToStringStyle toStringStyle) {
        super(checkNotNull(o), toStringStyle);
    }
    
    public ReflectionToStringBuilder(final Object o, final ToStringStyle toStringStyle, final StringBuffer sb) {
        super(checkNotNull(o), toStringStyle, sb);
    }
    
    public <T> ReflectionToStringBuilder(final T t, final ToStringStyle toStringStyle, final StringBuffer sb, final Class<? super T> upToClass, final boolean appendTransients, final boolean appendStatics) {
        super(checkNotNull(t), toStringStyle, sb);
        this.setUpToClass(upToClass);
        this.setAppendTransients(appendTransients);
        this.setAppendStatics(appendStatics);
    }
    
    public <T> ReflectionToStringBuilder(final T t, final ToStringStyle toStringStyle, final StringBuffer sb, final Class<? super T> upToClass, final boolean appendTransients, final boolean appendStatics, final boolean excludeNullValues) {
        super(checkNotNull(t), toStringStyle, sb);
        this.setUpToClass(upToClass);
        this.setAppendTransients(appendTransients);
        this.setAppendStatics(appendStatics);
        this.setExcludeNullValues(excludeNullValues);
    }
    
    protected boolean accept(final Field field) {
        return field.getName().indexOf(36) == -1 && (!Modifier.isTransient(field.getModifiers()) || this.isAppendTransients()) && (!Modifier.isStatic(field.getModifiers()) || this.isAppendStatics()) && (this.excludeFieldNames == null || Arrays.binarySearch(this.excludeFieldNames, field.getName()) < 0) && !field.isAnnotationPresent(ToStringExclude.class);
    }
    
    protected void appendFieldsIn(final Class<?> clazz) {
        if (clazz.isArray()) {
            this.reflectionAppendArray(this.getObject());
            return;
        }
        final Field[] array = ArraySorter.sort(clazz.getDeclaredFields(), Comparator.comparing((Function<? super Field, ? extends Comparable>)Field::getName));
        AccessibleObject.setAccessible(array, true);
        for (final Field field : array) {
            final String name = field.getName();
            if (this.accept(field)) {
                try {
                    final Object value = this.getValue(field);
                    if (!this.excludeNullValues || value != null) {
                        this.append(name, value, !field.isAnnotationPresent(ToStringSummary.class));
                    }
                }
                catch (final IllegalAccessException ex) {
                    throw new InternalError("Unexpected IllegalAccessException: " + ex.getMessage());
                }
            }
        }
    }
    
    public String[] getExcludeFieldNames() {
        return this.excludeFieldNames.clone();
    }
    
    public Class<?> getUpToClass() {
        return this.upToClass;
    }
    
    protected Object getValue(final Field field) {
        return field.get(this.getObject());
    }
    
    public boolean isAppendStatics() {
        return this.appendStatics;
    }
    
    public boolean isAppendTransients() {
        return this.appendTransients;
    }
    
    public boolean isExcludeNullValues() {
        return this.excludeNullValues;
    }
    
    public ReflectionToStringBuilder reflectionAppendArray(final Object o) {
        this.getStyle().reflectionAppendArrayDetail(this.getStringBuffer(), null, o);
        return this;
    }
    
    public void setAppendStatics(final boolean appendStatics) {
        this.appendStatics = appendStatics;
    }
    
    public void setAppendTransients(final boolean appendTransients) {
        this.appendTransients = appendTransients;
    }
    
    public void setExcludeNullValues(final boolean excludeNullValues) {
        this.excludeNullValues = excludeNullValues;
    }
    
    public ReflectionToStringBuilder setExcludeFieldNames(final String... array) {
        if (array == null) {
            this.excludeFieldNames = null;
        }
        else {
            this.excludeFieldNames = ArraySorter.sort(toNoNullStringArray(array));
        }
        return this;
    }
    
    public void setUpToClass(final Class<?> upToClass) {
        if (upToClass != null) {
            final Object object = this.getObject();
            if (object != null && !upToClass.isInstance(object)) {
                throw new IllegalArgumentException("Specified class is not a superclass of the object");
            }
        }
        this.upToClass = upToClass;
    }
    
    @Override
    public String toString() {
        if (this.getObject() == null) {
            return this.getStyle().getNullText();
        }
        Class<?> clazz = this.getObject().getClass();
        this.appendFieldsIn(clazz);
        while (clazz.getSuperclass() != null && clazz != this.getUpToClass()) {
            clazz = clazz.getSuperclass();
            this.appendFieldsIn(clazz);
        }
        return super.toString();
    }
}
