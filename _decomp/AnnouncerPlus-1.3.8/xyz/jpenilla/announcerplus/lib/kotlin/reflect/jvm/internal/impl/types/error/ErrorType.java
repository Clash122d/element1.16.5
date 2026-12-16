// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.StringCompanionObject;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class ErrorType extends SimpleType
{
    @NotNull
    private final TypeConstructor constructor;
    @NotNull
    private final MemberScope memberScope;
    @NotNull
    private final ErrorTypeKind kind;
    @NotNull
    private final List<TypeProjection> arguments;
    private final boolean isMarkedNullable;
    @NotNull
    private final String[] formatParams;
    @NotNull
    private final String debugMessage;
    
    @JvmOverloads
    public ErrorType(@NotNull final TypeConstructor constructor, @NotNull final MemberScope memberScope, @NotNull final ErrorTypeKind kind, @NotNull final List<? extends TypeProjection> arguments, final boolean isMarkedNullable, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.constructor = constructor;
        this.memberScope = memberScope;
        this.kind = kind;
        this.arguments = (List<TypeProjection>)arguments;
        this.isMarkedNullable = isMarkedNullable;
        this.formatParams = formatParams;
        final StringCompanionObject instance = StringCompanionObject.INSTANCE;
        final String debugMessage = this.kind.getDebugMessage();
        final String[] formatParams2 = this.formatParams;
        final String[] copy = Arrays.copyOf(formatParams2, formatParams2.length);
        final String format = String.format(debugMessage, (Object[])Arrays.copyOf(copy, copy.length));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this.debugMessage = format;
    }
    
    @NotNull
    @Override
    public TypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        return this.memberScope;
    }
    
    @NotNull
    public final ErrorTypeKind getKind() {
        return this.kind;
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
    public final String getDebugMessage() {
        return this.debugMessage;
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
    public final ErrorType replaceArguments(@NotNull final List<? extends TypeProjection> newArguments) {
        Intrinsics.checkNotNullParameter(newArguments, "newArguments");
        final TypeConstructor constructor = this.getConstructor();
        final MemberScope memberScope = this.getMemberScope();
        final ErrorTypeKind kind = this.kind;
        final boolean markedNullable = this.isMarkedNullable();
        final String[] formatParams = this.formatParams;
        return new ErrorType(constructor, memberScope, kind, newArguments, markedNullable, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    @Override
    public SimpleType makeNullableAsSpecified(final boolean newNullability) {
        final TypeConstructor constructor = this.getConstructor();
        final MemberScope memberScope = this.getMemberScope();
        final ErrorTypeKind kind = this.kind;
        final List<TypeProjection> arguments = this.getArguments();
        final String[] formatParams = this.formatParams;
        return new ErrorType(constructor, memberScope, kind, arguments, newNullability, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    @Override
    public ErrorType refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
}
