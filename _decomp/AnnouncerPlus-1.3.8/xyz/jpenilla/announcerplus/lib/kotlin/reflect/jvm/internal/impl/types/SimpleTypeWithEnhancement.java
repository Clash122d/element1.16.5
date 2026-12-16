// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class SimpleTypeWithEnhancement extends DelegatingSimpleType implements TypeWithEnhancement
{
    @NotNull
    private final SimpleType delegate;
    @NotNull
    private final KotlinType enhancement;
    
    public SimpleTypeWithEnhancement(@NotNull final SimpleType delegate, @NotNull final KotlinType enhancement) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        this.delegate = delegate;
        this.enhancement = enhancement;
    }
    
    @NotNull
    @Override
    protected SimpleType getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    @Override
    public KotlinType getEnhancement() {
        return this.enhancement;
    }
    
    @NotNull
    @Override
    public SimpleType getOrigin() {
        return this.getDelegate();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        final UnwrappedType wrapEnhancement = TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAttributes(newAttributes), this.getEnhancement());
        Intrinsics.checkNotNull(wrapEnhancement, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (SimpleType)wrapEnhancement;
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        final UnwrappedType wrapEnhancement = TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(newNullability), this.getEnhancement().unwrap().makeNullableAsSpecified(newNullability));
        Intrinsics.checkNotNull(wrapEnhancement, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (SimpleType)wrapEnhancement;
    }
    
    @NotNull
    @Override
    public SimpleTypeWithEnhancement replaceDelegate(@NotNull final SimpleType delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new SimpleTypeWithEnhancement(delegate, this.getEnhancement());
    }
    
    @NotNull
    @Override
    public SimpleTypeWithEnhancement refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final KotlinType refineType = kotlinTypeRefiner.refineType(this.getDelegate());
        Intrinsics.checkNotNull(refineType, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new SimpleTypeWithEnhancement((SimpleType)refineType, kotlinTypeRefiner.refineType(this.getEnhancement()));
    }
    
    @NotNull
    @Override
    public String toString() {
        return "[@EnhancedForWarnings(" + this.getEnhancement() + ")] " + this.getOrigin();
    }
}
