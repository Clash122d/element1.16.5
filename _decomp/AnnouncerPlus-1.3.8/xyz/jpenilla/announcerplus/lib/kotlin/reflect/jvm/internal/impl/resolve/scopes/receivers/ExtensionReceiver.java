// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

public class ExtensionReceiver extends AbstractReceiverValue implements ImplicitReceiver
{
    private final CallableDescriptor descriptor;
    
    public ExtensionReceiver(@NotNull final CallableDescriptor callableDescriptor, @NotNull final KotlinType receiverType, @Nullable final ReceiverValue original) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (receiverType == null) {
            $$$reportNull$$$0(1);
        }
        super(receiverType, original);
        this.descriptor = callableDescriptor;
    }
    
    @Override
    public String toString() {
        return this.getType() + ": Ext {" + this.descriptor + "}";
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 2 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "callableDescriptor";
                break;
            }
            case 1: {
                args[0] = "receiverType";
                break;
            }
            case 2: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
                break;
            }
            case 3: {
                args[0] = "newType";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
                break;
            }
            case 2: {
                args[1] = "getDeclarationDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                args[2] = "replaceType";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 2 -> new IllegalStateException(format2);
        };
    }
}
