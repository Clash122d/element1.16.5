// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;

public final class DynamicType extends FlexibleType implements DynamicTypeMarker
{
    @NotNull
    private final TypeAttributes attributes;
    
    public DynamicType(@NotNull final KotlinBuiltIns builtIns, @NotNull final TypeAttributes attributes) {
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        final SimpleType nothingType = builtIns.getNothingType();
        Intrinsics.checkNotNullExpressionValue(nothingType, "getNothingType(...)");
        final SimpleType nullableAnyType = builtIns.getNullableAnyType();
        Intrinsics.checkNotNullExpressionValue(nullableAnyType, "getNullableAnyType(...)");
        super(nothingType, nullableAnyType);
        this.attributes = attributes;
    }
    
    @NotNull
    @Override
    public TypeAttributes getAttributes() {
        return this.attributes;
    }
    
    @NotNull
    @Override
    public SimpleType getDelegate() {
        return this.getUpperBound();
    }
    
    @NotNull
    @Override
    public DynamicType makeNullableAsSpecified(final boolean newNullability) {
        return this;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return false;
    }
    
    @NotNull
    @Override
    public DynamicType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new DynamicType(TypeUtilsKt.getBuiltIns(this.getDelegate()), newAttributes);
    }
    
    @NotNull
    @Override
    public String render(@NotNull final DescriptorRenderer renderer, @NotNull final DescriptorRendererOptions options) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        Intrinsics.checkNotNullParameter(options, "options");
        return "dynamic";
    }
    
    @NotNull
    @Override
    public DynamicType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
}
