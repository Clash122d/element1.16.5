// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;

public final class ErrorUtils
{
    @NotNull
    public static final ErrorUtils INSTANCE;
    @NotNull
    private static final ModuleDescriptor errorModule;
    @NotNull
    private static final ErrorClassDescriptor errorClass;
    @NotNull
    private static final KotlinType errorTypeForLoopInSupertypes;
    @NotNull
    private static final KotlinType errorPropertyType;
    @NotNull
    private static final PropertyDescriptor errorProperty;
    @NotNull
    private static final Set<PropertyDescriptor> errorPropertyGroup;
    
    private ErrorUtils() {
    }
    
    @NotNull
    public final ModuleDescriptor getErrorModule() {
        return ErrorUtils.errorModule;
    }
    
    @NotNull
    public final ErrorClassDescriptor getErrorClass() {
        return ErrorUtils.errorClass;
    }
    
    @NotNull
    public final KotlinType getErrorTypeForLoopInSupertypes() {
        return ErrorUtils.errorTypeForLoopInSupertypes;
    }
    
    @NotNull
    public final KotlinType getErrorPropertyType() {
        return ErrorUtils.errorPropertyType;
    }
    
    @NotNull
    public final Set<PropertyDescriptor> getErrorPropertyGroup() {
        return ErrorUtils.errorPropertyGroup;
    }
    
    @JvmStatic
    @NotNull
    public static final ErrorScope createErrorScope(@NotNull final ErrorScopeKind kind, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        final ErrorUtils instance = ErrorUtils.INSTANCE;
        return createErrorScope(kind, false, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @JvmStatic
    @NotNull
    public static final ErrorScope createErrorScope(@NotNull final ErrorScopeKind kind, final boolean throwExceptions, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return throwExceptions ? new ThrowingScope(kind, (String[])Arrays.copyOf(formatParams, formatParams.length)) : new ErrorScope(kind, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @JvmStatic
    @NotNull
    public static final ErrorType createErrorType(@NotNull final ErrorTypeKind kind, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return ErrorUtils.INSTANCE.createErrorTypeWithArguments(kind, CollectionsKt__CollectionsKt.emptyList(), (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    public final ErrorType createErrorType(@NotNull final ErrorTypeKind kind, @NotNull final TypeConstructor typeConstructor, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return this.createErrorTypeWithArguments(kind, CollectionsKt__CollectionsKt.emptyList(), typeConstructor, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    public final ErrorType createErrorTypeWithArguments(@NotNull final ErrorTypeKind kind, @NotNull final List<? extends TypeProjection> arguments, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return this.createErrorTypeWithArguments(kind, arguments, this.createErrorTypeConstructor(kind, (String[])Arrays.copyOf(formatParams, formatParams.length)), (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    public final ErrorType createErrorTypeWithArguments(@NotNull final ErrorTypeKind kind, @NotNull final List<? extends TypeProjection> arguments, @NotNull final TypeConstructor typeConstructor, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new ErrorType(typeConstructor, createErrorScope(ErrorScopeKind.ERROR_TYPE_SCOPE, typeConstructor.toString()), kind, arguments, false, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @NotNull
    public final ErrorTypeConstructor createErrorTypeConstructor(@NotNull final ErrorTypeKind kind, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        return new ErrorTypeConstructor(kind, (String[])Arrays.copyOf(formatParams, formatParams.length));
    }
    
    @JvmStatic
    public static final boolean isError(@Nullable final DeclarationDescriptor candidate) {
        if (candidate != null) {
            if (!ErrorUtils.INSTANCE.isErrorClass(candidate) && !ErrorUtils.INSTANCE.isErrorClass(candidate.getContainingDeclaration())) {
                final ErrorUtils instance = ErrorUtils.INSTANCE;
                if (candidate != ErrorUtils.errorModule) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    private final boolean isErrorClass(final DeclarationDescriptor candidate) {
        return candidate instanceof ErrorClassDescriptor;
    }
    
    @JvmStatic
    public static final boolean isUninferredTypeVariable(@Nullable final KotlinType type) {
        if (type == null) {
            return false;
        }
        final TypeConstructor constructor = type.getConstructor();
        return constructor instanceof ErrorTypeConstructor && ((ErrorTypeConstructor)constructor).getKind() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE;
    }
    
    @NotNull
    public final String unresolvedTypeAsItIs(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final boolean unresolvedType = TypeUtilsKt.isUnresolvedType(type);
        if (_Assertions.ENABLED && !unresolvedType) {
            throw new AssertionError((Object)"Assertion failed");
        }
        final TypeConstructor constructor = type.getConstructor();
        Intrinsics.checkNotNull(constructor, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((ErrorTypeConstructor)constructor).getParam(0);
    }
    
    static {
        INSTANCE = new ErrorUtils();
        errorModule = ErrorModuleDescriptor.INSTANCE;
        final String debugText = ErrorEntity.ERROR_CLASS.getDebugText();
        final Object[] original = { "unknown class" };
        final String format = String.format(debugText, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        final Name special = Name.special(format);
        Intrinsics.checkNotNullExpressionValue(special, "special(...)");
        errorClass = new ErrorClassDescriptor(special);
        errorTypeForLoopInSupertypes = createErrorType(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        errorPropertyType = createErrorType(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        errorProperty = new ErrorPropertyDescriptor();
        errorPropertyGroup = SetsKt__SetsJVMKt.setOf(ErrorUtils.errorProperty);
    }
}
