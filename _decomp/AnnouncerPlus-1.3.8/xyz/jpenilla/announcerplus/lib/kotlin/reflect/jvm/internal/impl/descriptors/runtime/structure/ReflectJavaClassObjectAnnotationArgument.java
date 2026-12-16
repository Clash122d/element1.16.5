// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;

public final class ReflectJavaClassObjectAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaClassObjectAnnotationArgument
{
    @NotNull
    private final Class<?> klass;
    
    public ReflectJavaClassObjectAnnotationArgument(@Nullable final Name name, @NotNull final Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        super(name, null);
        this.klass = klass;
    }
    
    @NotNull
    @Override
    public JavaType getReferencedType() {
        return ReflectJavaType.Factory.create(this.klass);
    }
}
