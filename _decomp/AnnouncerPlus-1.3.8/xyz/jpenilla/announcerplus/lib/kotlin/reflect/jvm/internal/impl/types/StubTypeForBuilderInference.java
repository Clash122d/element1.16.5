// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.StubTypeMarker;

public final class StubTypeForBuilderInference extends AbstractStubType implements StubTypeMarker
{
    @NotNull
    private final TypeConstructor constructor;
    @NotNull
    private final MemberScope memberScope;
    
    public StubTypeForBuilderInference(@NotNull final NewTypeVariableConstructor originalTypeVariable, final boolean isMarkedNullable, @NotNull final TypeConstructor constructor) {
        Intrinsics.checkNotNullParameter(originalTypeVariable, "originalTypeVariable");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        super(originalTypeVariable, isMarkedNullable);
        this.constructor = constructor;
        this.memberScope = originalTypeVariable.getBuiltIns().getAnyType().getMemberScope();
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @NotNull
    @Override
    public AbstractStubType materialize(final boolean newNullability) {
        return new StubTypeForBuilderInference(this.getOriginalTypeVariable(), newNullability, this.getConstructor());
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Stub (BI): " + this.getOriginalTypeVariable() + (this.isMarkedNullable() ? "?" : "");
    }
}
