// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.reflect.FieldUtils;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArraySorter;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.ArrayUtils;

public class ReflectionDiffBuilder<T> implements ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder.Builder<DiffResult<T>>
{
    private final DiffBuilder<T> diffBuilder;
    private String[] excludeFieldNames;
    
    public static <T> Builder<T> builder() {
        return new Builder<T>();
    }
    
    private static String[] toExcludeFieldNames(final String[] excludeFieldNames) {
        if (excludeFieldNames == null) {
            return ArrayUtils.EMPTY_STRING_ARRAY;
        }
        return ArraySorter.sort(ReflectionToStringBuilder.toNoNullStringArray(excludeFieldNames));
    }
    
    private ReflectionDiffBuilder(final DiffBuilder<T> diffBuilder, final String[] excludeFieldNames) {
        this.diffBuilder = diffBuilder;
        this.excludeFieldNames = excludeFieldNames;
    }
    
    @Deprecated
    public ReflectionDiffBuilder(final T left, final T right, final ToStringStyle style) {
        this(DiffBuilder.builder().setLeft(left).setRight(right).setStyle(style).build(), null);
    }
    
    private boolean accept(final Field field) {
        return field.getName().indexOf(36) == -1 && !Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && (this.excludeFieldNames == null || Arrays.binarySearch(this.excludeFieldNames, field.getName()) < 0) && !field.isAnnotationPresent(DiffExclude.class);
    }
    
    private void appendFields(final Class<?> clazz) {
        for (final Field field : FieldUtils.getAllFields(clazz)) {
            if (this.accept(field)) {
                try {
                    this.diffBuilder.append(field.getName(), this.readField(field, this.getLeft()), this.readField(field, this.getRight()));
                }
                catch (final IllegalAccessException e) {
                    throw new IllegalArgumentException("Unexpected IllegalAccessException: " + e.getMessage(), e);
                }
            }
        }
    }
    
    @Override
    public DiffResult<T> build() {
        if (this.getLeft().equals(this.getRight())) {
            return this.diffBuilder.build();
        }
        this.appendFields(this.getLeft().getClass());
        return this.diffBuilder.build();
    }
    
    public String[] getExcludeFieldNames() {
        return this.excludeFieldNames.clone();
    }
    
    private T getLeft() {
        return this.diffBuilder.getLeft();
    }
    
    private T getRight() {
        return this.diffBuilder.getRight();
    }
    
    private Object readField(final Field field, final Object target) throws IllegalAccessException {
        return FieldUtils.readField(field, target, true);
    }
    
    @Deprecated
    public ReflectionDiffBuilder<T> setExcludeFieldNames(final String... excludeFieldNames) {
        this.excludeFieldNames = toExcludeFieldNames(excludeFieldNames);
        return this;
    }
    
    public static final class Builder<T>
    {
        private String[] excludeFieldNames;
        private DiffBuilder<T> diffBuilder;
        
        public Builder() {
            this.excludeFieldNames = ArrayUtils.EMPTY_STRING_ARRAY;
        }
        
        public ReflectionDiffBuilder<T> build() {
            return new ReflectionDiffBuilder<T>(this.diffBuilder, this.excludeFieldNames, null);
        }
        
        public Builder<T> setDiffBuilder(final DiffBuilder<T> diffBuilder) {
            this.diffBuilder = diffBuilder;
            return this;
        }
        
        public Builder<T> setExcludeFieldNames(final String... excludeFieldNames) {
            this.excludeFieldNames = toExcludeFieldNames(excludeFieldNames);
            return this;
        }
    }
}
