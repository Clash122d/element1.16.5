// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

public final class ContextReceiver extends AbstractReceiverValue implements ImplicitContextReceiver
{
    @NotNull
    private final CallableDescriptor declarationDescriptor;
    @Nullable
    private final Name customLabelName;
    
    public ContextReceiver(@NotNull final CallableDescriptor declarationDescriptor, @NotNull final KotlinType receiverType, @Nullable final Name customLabelName, @Nullable final ReceiverValue original) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        super(receiverType, original);
        this.declarationDescriptor = declarationDescriptor;
        this.customLabelName = customLabelName;
    }
    
    @NotNull
    public CallableDescriptor getDeclarationDescriptor() {
        return this.declarationDescriptor;
    }
    
    @Nullable
    @Override
    public Name getCustomLabelName() {
        return this.customLabelName;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Cxt { " + this.getDeclarationDescriptor() + " }";
    }
}
