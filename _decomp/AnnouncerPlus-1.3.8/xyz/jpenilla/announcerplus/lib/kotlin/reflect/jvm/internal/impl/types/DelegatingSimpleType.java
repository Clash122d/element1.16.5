// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public abstract class DelegatingSimpleType extends SimpleType
{
    @NotNull
    protected abstract SimpleType getDelegate();
    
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
    public TypeAttributes getAttributes() {
        return this.getDelegate().getAttributes();
    }
    
    @NotNull
    public abstract DelegatingSimpleType replaceDelegate(@NotNull final SimpleType p0);
    
    @NotNull
    @Override
    public SimpleType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        final KotlinType refineType = kotlinTypeRefiner.refineType(this.getDelegate());
        Intrinsics.checkNotNull(refineType, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return this.replaceDelegate((SimpleType)refineType);
    }
}
