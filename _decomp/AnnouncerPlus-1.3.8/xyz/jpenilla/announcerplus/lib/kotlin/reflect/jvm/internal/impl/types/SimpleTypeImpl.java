// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ThrowingScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import org.jetbrains.annotations.NotNull;

final class SimpleTypeImpl extends SimpleType
{
    @NotNull
    private final TypeConstructor constructor;
    @NotNull
    private final List<TypeProjection> arguments;
    private final boolean isMarkedNullable;
    @NotNull
    private final MemberScope memberScope;
    @NotNull
    private final Function1<KotlinTypeRefiner, SimpleType> refinedTypeFactory;
    
    public SimpleTypeImpl(@NotNull final TypeConstructor constructor, @NotNull final List<? extends TypeProjection> arguments, final boolean isMarkedNullable, @NotNull final MemberScope memberScope, @NotNull final Function1<? super KotlinTypeRefiner, ? extends SimpleType> refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        this.constructor = constructor;
        this.arguments = (List<TypeProjection>)arguments;
        this.isMarkedNullable = isMarkedNullable;
        this.memberScope = memberScope;
        this.refinedTypeFactory = (Function1<KotlinTypeRefiner, SimpleType>)refinedTypeFactory;
        if (this.getMemberScope() instanceof ErrorScope && !(this.getMemberScope() instanceof ThrowingScope)) {
            throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + this.getMemberScope() + '\n' + this.getConstructor());
        }
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return this.arguments;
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
    public TypeAttributes getAttributes() {
        return TypeAttributes.Companion.getEmpty();
    }
    
    @NotNull
    @Override
    public SimpleType replaceAttributes(@NotNull final TypeAttributes newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : ((SimpleType)new SimpleTypeWithAttributes(this, newAttributes));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        return (newNullability == this.isMarkedNullable()) ? this : (newNullability ? new NullableSimpleType(this) : ((SimpleType)new NotNullSimpleType(this)));
    }
    
    @NotNull
    @Override
    public SimpleType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        SimpleType simpleType;
        if ((simpleType = this.refinedTypeFactory.invoke(kotlinTypeRefiner)) == null) {
            simpleType = this;
        }
        return simpleType;
    }
}
