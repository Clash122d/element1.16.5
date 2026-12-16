// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public final class ErrorTypeConstructor implements TypeConstructor
{
    @NotNull
    private final ErrorTypeKind kind;
    @NotNull
    private final String[] formatParams;
    @NotNull
    private final String debugText;
    
    public ErrorTypeConstructor(@NotNull final ErrorTypeKind kind, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.kind = kind;
        this.formatParams = formatParams;
        final String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        final Object[] array = { null };
        final int n = 0;
        final String debugMessage = this.kind.getDebugMessage();
        final String[] formatParams2 = this.formatParams;
        final String[] copy = Arrays.copyOf(formatParams2, formatParams2.length);
        final String format = String.format(debugMessage, (Object[])Arrays.copyOf(copy, copy.length));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        array[n] = format;
        final Object[] original = array;
        final String format2 = String.format(debugText, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        this.debugText = format2;
    }
    
    @NotNull
    public final ErrorTypeKind getKind() {
        return this.kind;
    }
    
    @NotNull
    public final String getParam(final int i) {
        return this.formatParams[i];
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getParameters() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Collection<KotlinType> getSupertypes() {
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Override
    public boolean isDenotable() {
        return false;
    }
    
    @NotNull
    @Override
    public ClassifierDescriptor getDeclarationDescriptor() {
        return ErrorUtils.INSTANCE.getErrorClass();
    }
    
    @NotNull
    @Override
    public KotlinBuiltIns getBuiltIns() {
        return DefaultBuiltIns.Companion.getInstance();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.debugText;
    }
    
    @NotNull
    @Override
    public TypeConstructor refine(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return this;
    }
}
