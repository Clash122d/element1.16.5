// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;

public final class ReflectJavaPrimitiveType extends ReflectJavaType implements JavaPrimitiveType
{
    @NotNull
    private final Class<?> reflectType;
    @NotNull
    private final Collection<JavaAnnotation> annotations;
    private final boolean isDeprecatedInJavaDoc;
    
    public ReflectJavaPrimitiveType(@NotNull final Class<?> reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.reflectType = reflectType;
        this.annotations = (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    protected Class<?> getReflectType() {
        return this.reflectType;
    }
    
    @Nullable
    @Override
    public PrimitiveType getType() {
        return Intrinsics.areEqual(this.getReflectType(), Void.TYPE) ? null : JvmPrimitiveType.get(this.getReflectType().getName()).getPrimitiveType();
    }
    
    @NotNull
    @Override
    public Collection<JavaAnnotation> getAnnotations() {
        return this.annotations;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return this.isDeprecatedInJavaDoc;
    }
}
