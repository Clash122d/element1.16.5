// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public class ImplicitClassReceiver implements ImplicitReceiver, ThisClassReceiver
{
    @NotNull
    private final ClassDescriptor classDescriptor;
    @NotNull
    private final ImplicitClassReceiver original;
    @NotNull
    private final ClassDescriptor declarationDescriptor;
    
    public ImplicitClassReceiver(@NotNull final ClassDescriptor classDescriptor, @Nullable final ImplicitClassReceiver original) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        this.classDescriptor = classDescriptor;
        ImplicitClassReceiver original2 = original;
        if (original == null) {
            original2 = this;
        }
        this.original = original2;
        this.declarationDescriptor = this.classDescriptor;
    }
    
    @NotNull
    @Override
    public final ClassDescriptor getClassDescriptor() {
        return this.classDescriptor;
    }
    
    @NotNull
    @Override
    public SimpleType getType() {
        final SimpleType defaultType = this.classDescriptor.getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        return defaultType;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final ClassDescriptor classDescriptor = this.classDescriptor;
        final ImplicitClassReceiver implicitClassReceiver = (other instanceof ImplicitClassReceiver) ? ((ImplicitClassReceiver)other) : null;
        return Intrinsics.areEqual(classDescriptor, (implicitClassReceiver != null) ? implicitClassReceiver.classDescriptor : null);
    }
    
    @Override
    public int hashCode() {
        return this.classDescriptor.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Class{" + this.getType() + '}';
    }
}
