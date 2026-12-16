// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.utils;

import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import java.util.Arrays;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.lang.reflect.ParameterizedType;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.lang.reflect.Field;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.lang.reflect.Type;

public class TypeInformation
{
    @Nullable
    private final Type type;
    
    public TypeInformation(@Nullable final Type type) {
        this.type = type;
    }
    
    @NotNull
    public static TypeInformation fromField(@NotNull final Field field) {
        return new TypeInformation(field.getGenericType());
    }
    
    @Nullable
    public Type getType() {
        return this.type;
    }
    
    @Nullable
    public Class<?> getSafeToWriteClass() {
        return this.getSafeToWriteClassInternal(this.type);
    }
    
    @NotNull
    public Class<?> getSafeToReadClass() {
        final Class<?> safeToReadClass = this.getSafeToReadClassInternal(this.type);
        return (safeToReadClass == null) ? Object.class : safeToReadClass;
    }
    
    @Nullable
    public TypeInformation getGenericType(final int index) {
        if (this.type instanceof ParameterizedType) {
            final ParameterizedType pt = (ParameterizedType)this.type;
            return (pt.getActualTypeArguments().length > index) ? new TypeInformation(pt.getActualTypeArguments()[index]) : null;
        }
        return null;
    }
    
    @Nullable
    public Class<?> getGenericTypeAsClass(final int index) {
        final TypeInformation genericType = this.getGenericType(index);
        return (genericType == null) ? null : genericType.getSafeToWriteClass();
    }
    
    @Nullable
    private Class<?> getSafeToWriteClassInternal(@Nullable final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof ParameterizedType) {
            final ParameterizedType pt = (ParameterizedType)type;
            return (Class)pt.getRawType();
        }
        return null;
    }
    
    @Nullable
    private Class<?> getSafeToReadClassInternal(@Nullable final Type type) {
        final Class<?> safeToWriteClass = this.getSafeToWriteClassInternal(type);
        if (safeToWriteClass != null) {
            return safeToWriteClass;
        }
        Type[] bounds = null;
        if (type instanceof WildcardType) {
            bounds = ((WildcardType)type).getUpperBounds();
        }
        else if (type instanceof TypeVariable) {
            bounds = ((TypeVariable)type).getBounds();
        }
        if (bounds != null) {
            return Arrays.stream(bounds).map((Function<? super Type, ? extends Class<?>>)this::getSafeToReadClassInternal).filter(Objects::nonNull).findFirst().orElse(null);
        }
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TypeInformation[type=" + this.type + "]";
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TypeInformation) {
            final TypeInformation other = (TypeInformation)obj;
            return Objects.equals(this.type, other.type);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.type == null) ? 0 : this.type.hashCode();
    }
}
