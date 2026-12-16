// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractStubType extends SimpleType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final NewTypeVariableConstructor originalTypeVariable;
    private final boolean isMarkedNullable;
    @NotNull
    private final MemberScope memberScope;
    
    public AbstractStubType(@NotNull final NewTypeVariableConstructor originalTypeVariable, final boolean isMarkedNullable) {
        Intrinsics.checkNotNullParameter(originalTypeVariable, "originalTypeVariable");
        this.originalTypeVariable = originalTypeVariable;
        this.isMarkedNullable = isMarkedNullable;
        this.memberScope = ErrorUtils.createErrorScope(ErrorScopeKind.STUB_TYPE_SCOPE, this.originalTypeVariable.toString());
    }
    
    @NotNull
    public final NewTypeVariableConstructor getOriginalTypeVariable() {
        return this.originalTypeVariable;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public TypeAttributes getAttributes() {
        return TypeAttributes.Companion.getEmpty();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return this;
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return (newNullability == this.isMarkedNullable()) ? this : ((SimpleType)this.materialize(newNullability));
    }
    
    @NotNull
    @Override
    public AbstractStubType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
    
    @NotNull
    public abstract AbstractStubType materialize(final boolean p0);
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
