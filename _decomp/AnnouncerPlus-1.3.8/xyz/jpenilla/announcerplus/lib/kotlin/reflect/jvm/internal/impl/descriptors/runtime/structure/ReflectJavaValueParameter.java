// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.lang.annotation.Annotation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;

@SourceDebugExtension({ "SMAP\nReflectJavaValueParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaValueParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaValueParameter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n" })
public final class ReflectJavaValueParameter extends ReflectJavaElement implements JavaValueParameter
{
    @NotNull
    private final ReflectJavaType type;
    @NotNull
    private final Annotation[] reflectAnnotations;
    @Nullable
    private final String reflectName;
    private final boolean isVararg;
    
    public ReflectJavaValueParameter(@NotNull final ReflectJavaType type, @NotNull final Annotation[] reflectAnnotations, @Nullable final String reflectName, final boolean isVararg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reflectAnnotations, "reflectAnnotations");
        this.type = type;
        this.reflectAnnotations = reflectAnnotations;
        this.reflectName = reflectName;
        this.isVararg = isVararg;
    }
    
    @NotNull
    @Override
    public ReflectJavaType getType() {
        return this.type;
    }
    
    @Override
    public boolean isVararg() {
        return this.isVararg;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        return ReflectJavaAnnotationOwnerKt.getAnnotations(this.reflectAnnotations);
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return ReflectJavaAnnotationOwnerKt.findAnnotation(this.reflectAnnotations, fqName);
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
    
    @Nullable
    @Override
    public Name getName() {
        final String reflectName = this.reflectName;
        Name guessByFirstCharacter;
        if (reflectName != null) {
            final String p0 = reflectName;
            final int n = 0;
            guessByFirstCharacter = Name.guessByFirstCharacter(p0);
        }
        else {
            guessByFirstCharacter = null;
        }
        return guessByFirstCharacter;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + (this.isVararg() ? "vararg " : "") + this.getName() + ": " + this.getType();
    }
}
