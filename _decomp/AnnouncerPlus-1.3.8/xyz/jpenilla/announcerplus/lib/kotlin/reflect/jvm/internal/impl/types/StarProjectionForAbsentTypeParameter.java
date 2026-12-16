// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;

public final class StarProjectionForAbsentTypeParameter extends TypeProjectionBase
{
    @NotNull
    private final KotlinType nullableAnyType;
    
    public StarProjectionForAbsentTypeParameter(@NotNull final KotlinBuiltIns kotlinBuiltIns) {
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "xyz.jpenilla.announcerplus.lib.kotlinBuiltIns");
        final SimpleType nullableAnyType = kotlinBuiltIns.getNullableAnyType();
        Intrinsics.checkNotNullExpressionValue(nullableAnyType, "getNullableAnyType(...)");
        this.nullableAnyType = nullableAnyType;
    }
    
    @Override
    public boolean isStarProjection() {
        return true;
    }
    
    @NotNull
    @Override
    public Variance getProjectionKind() {
        return Variance.OUT_VARIANCE;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        return this.nullableAnyType;
    }
    
    @NotNull
    @Override
    public TypeProjection refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
}
