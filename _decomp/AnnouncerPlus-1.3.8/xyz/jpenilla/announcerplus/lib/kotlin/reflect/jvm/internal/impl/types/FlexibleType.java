// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;

public abstract class FlexibleType extends UnwrappedType implements FlexibleTypeMarker
{
    @NotNull
    private final SimpleType lowerBound;
    @NotNull
    private final SimpleType upperBound;
    
    public FlexibleType(@NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        super(null);
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }
    
    @NotNull
    public final SimpleType getLowerBound() {
        return this.lowerBound;
    }
    
    @NotNull
    public final SimpleType getUpperBound() {
        return this.upperBound;
    }
    
    @NotNull
    public abstract SimpleType getDelegate();
    
    @NotNull
    public abstract String render(@NotNull final DescriptorRenderer p0, @NotNull final DescriptorRendererOptions p1);
    
    @NotNull
    @Override
    public TypeAttributes getAttributes() {
        return this.getDelegate().getAttributes();
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.getDelegate().getConstructor();
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return this.getDelegate().getArguments();
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.getDelegate().isMarkedNullable();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.getDelegate().getMemberScope();
    }
    
    @NotNull
    @Override
    public String toString() {
        return DescriptorRenderer.DEBUG_TEXT.renderType(this);
    }
}
