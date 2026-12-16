// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.WildcardType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;

@SourceDebugExtension({ "SMAP\nReflectJavaWildcardType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaWildcardType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaWildcardType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n" })
public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType
{
    @NotNull
    private final WildcardType reflectType;
    @NotNull
    private final Collection<JavaAnnotation> annotations;
    private final boolean isDeprecatedInJavaDoc;
    
    public ReflectJavaWildcardType(@NotNull final WildcardType reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.reflectType = reflectType;
        this.annotations = (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    protected WildcardType getReflectType() {
        return this.reflectType;
    }
    
    @Nullable
    @Override
    public ReflectJavaType getBound() {
        final Type[] upperBounds = this.getReflectType().getUpperBounds();
        final Type[] lowerBounds = this.getReflectType().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + this.getReflectType());
        }
        ReflectJavaType reflectJavaType;
        if (lowerBounds.length == 1) {
            final Factory factory = ReflectJavaType.Factory;
            Intrinsics.checkNotNull(lowerBounds);
            final Type single = ArraysKt___ArraysKt.single(lowerBounds);
            Intrinsics.checkNotNullExpressionValue(single, "single(...)");
            reflectJavaType = factory.create(single);
        }
        else if (upperBounds.length == 1) {
            Intrinsics.checkNotNull(upperBounds);
            final Type ub = ArraysKt___ArraysKt.single(upperBounds);
            final int n = 0;
            if (!Intrinsics.areEqual(ub, Object.class)) {
                final Factory factory2 = ReflectJavaType.Factory;
                Intrinsics.checkNotNull(ub);
                reflectJavaType = factory2.create(ub);
            }
            else {
                reflectJavaType = null;
            }
        }
        else {
            reflectJavaType = null;
        }
        return reflectJavaType;
    }
    
    @Override
    public boolean isExtends() {
        final Type[] upperBounds = this.getReflectType().getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return !Intrinsics.areEqual(ArraysKt___ArraysKt.firstOrNull((Object[])upperBounds), Object.class);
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
