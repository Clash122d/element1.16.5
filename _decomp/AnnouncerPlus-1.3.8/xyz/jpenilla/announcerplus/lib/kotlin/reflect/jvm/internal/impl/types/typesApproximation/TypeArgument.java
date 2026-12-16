// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

final class TypeArgument
{
    @NotNull
    private final TypeParameterDescriptor typeParameter;
    @NotNull
    private final KotlinType inProjection;
    @NotNull
    private final KotlinType outProjection;
    
    public TypeArgument(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final KotlinType inProjection, @NotNull final KotlinType outProjection) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(inProjection, "inProjection");
        Intrinsics.checkNotNullParameter(outProjection, "outProjection");
        this.typeParameter = typeParameter;
        this.inProjection = inProjection;
        this.outProjection = outProjection;
    }
    
    @NotNull
    public final TypeParameterDescriptor getTypeParameter() {
        return this.typeParameter;
    }
    
    @NotNull
    public final KotlinType getInProjection() {
        return this.inProjection;
    }
    
    @NotNull
    public final KotlinType getOutProjection() {
        return this.outProjection;
    }
    
    public final boolean isConsistent() {
        return KotlinTypeChecker.DEFAULT.isSubtypeOf(this.inProjection, this.outProjection);
    }
}
