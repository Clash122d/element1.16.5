// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.WildcardType;
import java.lang.reflect.GenericArrayType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;

public abstract class ReflectJavaType implements JavaType
{
    @NotNull
    public static final Factory Factory;
    
    @NotNull
    protected abstract Type getReflectType();
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaType && Intrinsics.areEqual(this.getReflectType(), ((ReflectJavaType)other).getReflectType());
    }
    
    @Override
    public int hashCode() {
        return this.getReflectType().hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.getReflectType();
    }
    
    static {
        Factory = new Factory(null);
    }
    
    @Nullable
    @Override
    public JavaAnnotation findAnnotation(final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        for (final Object next : this.getAnnotations()) {
            final JavaAnnotation it = (JavaAnnotation)next;
            final int n = 0;
            final ClassId classId = it.getClassId();
            if (Intrinsics.areEqual((classId != null) ? classId.asSingleFqName() : null, fqName)) {
                return (JavaAnnotation)next;
            }
        }
        return null;
    }
    
    public static final class Factory
    {
        private Factory() {
        }
        
        @NotNull
        public final ReflectJavaType create(@NotNull final Type type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (type instanceof Class && ((Class)type).isPrimitive()) ? new ReflectJavaPrimitiveType((Class<?>)type) : ((type instanceof GenericArrayType || (type instanceof Class && ((Class)type).isArray())) ? new ReflectJavaArrayType(type) : ((type instanceof WildcardType) ? new ReflectJavaWildcardType((WildcardType)type) : new ReflectJavaClassifierType(type)));
        }
    }
}
