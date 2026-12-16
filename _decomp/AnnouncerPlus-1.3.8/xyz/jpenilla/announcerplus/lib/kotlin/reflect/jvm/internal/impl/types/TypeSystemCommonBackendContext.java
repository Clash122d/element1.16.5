// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public interface TypeSystemCommonBackendContext extends TypeSystemContext
{
    boolean hasAnnotation(@NotNull final KotlinTypeMarker p0, @NotNull final FqName p1);
    
    boolean isInlineClass(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    KotlinTypeMarker getRepresentativeUpperBound(@NotNull final TypeParameterMarker p0);
    
    @Nullable
    KotlinTypeMarker getUnsubstitutedUnderlyingType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker makeNullable(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    PrimitiveType getPrimitiveType(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    PrimitiveType getPrimitiveArrayType(@NotNull final TypeConstructorMarker p0);
    
    boolean isUnderKotlinPackage(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    FqNameUnsafe getClassFqNameUnsafe(@NotNull final TypeConstructorMarker p0);
}
