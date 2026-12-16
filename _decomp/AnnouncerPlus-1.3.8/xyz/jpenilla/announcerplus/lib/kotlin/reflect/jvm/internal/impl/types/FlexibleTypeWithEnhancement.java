// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class FlexibleTypeWithEnhancement extends FlexibleType implements TypeWithEnhancement
{
    @NotNull
    private final FlexibleType origin;
    @NotNull
    private final KotlinType enhancement;
    
    public FlexibleTypeWithEnhancement(@NotNull final FlexibleType origin, @NotNull final KotlinType enhancement) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(enhancement, "enhancement");
        super(origin.getLowerBound(), origin.getUpperBound());
        this.origin = origin;
        this.enhancement = enhancement;
    }
    
    @NotNull
    @Override
    public FlexibleType getOrigin() {
        return this.origin;
    }
    
    @NotNull
    @Override
    public KotlinType getEnhancement() {
        return this.enhancement;
    }
    
    @NotNull
    @Override
    public UnwrappedType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAttributes(newAttributes), this.getEnhancement());
    }
    
    @NotNull
    @Override
    public UnwrappedType makeNullableAsSpecified(final boolean newNullability) {
        return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(newNullability), this.getEnhancement().unwrap().makeNullableAsSpecified(newNullability));
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        if (options.getEnhancedTypes()) {
            return renderer.renderType(this.getEnhancement());
        }
        return this.getOrigin().render(renderer, options);
    }
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getOrigin().getDelegate();
    }
    
    @NotNull
    @Override
    public FlexibleTypeWithEnhancement refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final KotlinType refineType = kotlinTypeRefiner.refineType(this.getOrigin());
        Intrinsics.checkNotNull(refineType, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new FlexibleTypeWithEnhancement((FlexibleType)refineType, kotlinTypeRefiner.refineType(this.getEnhancement()));
    }
    
    @NotNull
    @Override
    public String toString() {
        return "[@EnhancedForWarnings(" + this.getEnhancement() + ")] " + this.getOrigin();
    }
}
