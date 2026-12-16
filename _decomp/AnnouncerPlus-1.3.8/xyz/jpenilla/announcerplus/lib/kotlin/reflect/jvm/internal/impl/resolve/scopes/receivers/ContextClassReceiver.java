// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public final class ContextClassReceiver extends AbstractReceiverValue implements ImplicitContextReceiver
{
    @NotNull
    private final ClassDescriptor classDescriptor;
    @Nullable
    private final Name customLabelName;
    
    public ContextClassReceiver(@NotNull final ClassDescriptor classDescriptor, @NotNull final KotlinType receiverType, @Nullable final Name customLabelName, @Nullable final ReceiverValue original) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        super(receiverType, original);
        this.classDescriptor = classDescriptor;
        this.customLabelName = customLabelName;
    }
    
    @Nullable
    @Override
    public Name getCustomLabelName() {
        return this.customLabelName;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getType() + ": Ctx { " + this.classDescriptor + " }";
    }
}
