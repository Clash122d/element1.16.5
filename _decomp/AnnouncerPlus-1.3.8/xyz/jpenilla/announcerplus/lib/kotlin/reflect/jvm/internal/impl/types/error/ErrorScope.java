// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public class ErrorScope implements MemberScope
{
    @NotNull
    private final ErrorScopeKind kind;
    @NotNull
    private final String debugMessage;
    
    public ErrorScope(@NotNull final ErrorScopeKind kind, @NotNull final String... formatParams) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(formatParams, "formatParams");
        this.kind = kind;
        final String debugMessage = this.kind.getDebugMessage();
        final String[] copy = Arrays.copyOf(formatParams, formatParams.length);
        final String format = String.format(debugMessage, (Object[])Arrays.copyOf(copy, copy.length));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        this.debugMessage = format;
    }
    
    @NotNull
    protected final String getDebugMessage() {
        return this.debugMessage;
    }
    
    @NotNull
    @Override
    public ClassifierDescriptor getContributedClassifier(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        final String debugText = ErrorEntity.ERROR_CLASS.getDebugText();
        final Object[] original = { name };
        final String format = String.format(debugText, Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        final Name special = Name.special(format);
        Intrinsics.checkNotNullExpressionValue(special, "special(...)");
        return new ErrorClassDescriptor(special);
    }
    
    @NotNull
    @Override
    public Set<PropertyDescriptor> getContributedVariables(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return ErrorUtils.INSTANCE.getErrorPropertyGroup();
    }
    
    @NotNull
    @Override
    public Set<SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return (Set<SimpleFunctionDescriptor>)SetsKt__SetsJVMKt.setOf(new ErrorFunctionDescriptor(ErrorUtils.INSTANCE.getErrorClass()));
    }
    
    @NotNull
    @Override
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter kindFilter, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection)CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public Set<Name> getFunctionNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    public Set<Name> getVariableNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @NotNull
    @Override
    public Set<Name> getClassifierNames() {
        return SetsKt__SetsKt.emptySet();
    }
    
    @Override
    public void recordLookup(@NotNull final Name name, @NotNull final LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ErrorScope{" + this.debugMessage + '}';
    }
}
