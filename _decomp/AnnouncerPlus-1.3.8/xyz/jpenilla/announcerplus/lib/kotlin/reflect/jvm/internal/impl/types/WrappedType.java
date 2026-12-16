// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;

public abstract class WrappedType extends KotlinType
{
    public WrappedType() {
        super(null);
    }
    
    public boolean isComputed() {
        return true;
    }
    
    @NotNull
    protected abstract KotlinType getDelegate();
    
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
    @Override
    public final UnwrappedType unwrap() {
        KotlinType result;
        for (result = this.getDelegate(); result instanceof WrappedType; result = ((WrappedType)result).getDelegate()) {}
        final KotlinType object = result;
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (UnwrappedType)object;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.isComputed() ? this.getDelegate().toString() : "<Not computed yet>";
    }
}
