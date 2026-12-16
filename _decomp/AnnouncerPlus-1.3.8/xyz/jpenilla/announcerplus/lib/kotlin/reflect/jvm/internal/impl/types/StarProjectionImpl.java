// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class StarProjectionImpl extends TypeProjectionBase
{
    @NotNull
    private final TypeParameterDescriptor typeParameter;
    @NotNull
    private final Lazy _type$delegate;
    
    public StarProjectionImpl(@NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        this.typeParameter = typeParameter;
        this._type$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)new StarProjectionImpl$$Lambda$0(this));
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
    
    private final KotlinType get_type() {
        return this._type$delegate.getValue();
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        return this.get_type();
    }
    
    @NotNull
    @Override
    public TypeProjection refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
    
    private static final KotlinType _type_delegate$lambda$0(final StarProjectionImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return StarProjectionImplKt.starProjectionType(this$0.typeParameter);
    }
}
