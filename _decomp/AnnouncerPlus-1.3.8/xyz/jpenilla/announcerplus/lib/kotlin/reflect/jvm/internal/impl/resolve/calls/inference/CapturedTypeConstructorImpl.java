// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public final class CapturedTypeConstructorImpl implements CapturedTypeConstructor
{
    @NotNull
    private final TypeProjection projection;
    @Nullable
    private NewCapturedTypeConstructor newTypeConstructor;
    
    public CapturedTypeConstructorImpl(@NotNull final TypeProjection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.projection = projection;
        final boolean b = this.getProjection().getProjectionKind() != Variance.INVARIANT;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Only nontrivial projections can be captured, not: " + this.getProjection()));
        }
    }
    
    @NotNull
    @Override
    public TypeProjection getProjection() {
        return this.projection;
    }
    
    @Nullable
    public final NewCapturedTypeConstructor getNewTypeConstructor() {
        return this.newTypeConstructor;
    }
    
    public final void setNewTypeConstructor(@Nullable final NewCapturedTypeConstructor <set-?>) {
        this.newTypeConstructor = <set-?>;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        final KotlinType object = (this.getProjection().getProjectionKind() == Variance.OUT_VARIANCE) ? this.getProjection().getType() : this.getBuiltIns().getNullableAnyType();
        Intrinsics.checkNotNull(object);
        final KotlinType superType = object;
        return CollectionsKt__CollectionsJVMKt.listOf(superType);
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @Nullable
    public Void getDeclarationDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CapturedTypeConstructor(" + this.getProjection() + ')';
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        final KotlinBuiltIns builtIns = this.getProjection().getType().getConstructor().getBuiltIns();
        Intrinsics.checkNotNullExpressionValue(builtIns, "getBuiltIns(...)");
        return builtIns;
    }
    
    @NotNull
    @Override
    public CapturedTypeConstructorImpl refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final TypeProjection refine = this.getProjection().refine(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(refine, "refine(...)");
        return new CapturedTypeConstructorImpl(refine);
    }
}
