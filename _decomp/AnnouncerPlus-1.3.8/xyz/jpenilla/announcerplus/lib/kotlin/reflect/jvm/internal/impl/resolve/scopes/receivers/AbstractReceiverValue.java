// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class AbstractReceiverValue implements ReceiverValue
{
    protected final KotlinType receiverType;
    private final ReceiverValue original;
    
    public AbstractReceiverValue(@NotNull final KotlinType receiverType, @Nullable final ReceiverValue original) {
        if (receiverType == null) {
            $$$reportNull$$$0(0);
        }
        this.receiverType = receiverType;
        this.original = ((original != null) ? original : this);
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType receiverType = this.receiverType;
        if (receiverType == null) {
            $$$reportNull$$$0(1);
        }
        return receiverType;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 1,  2 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "receiverType";
                break;
            }
            case 1:
            case 2: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
                break;
            }
            case 1: {
                args[1] = "getType";
                break;
            }
            case 2: {
                args[1] = "getOriginal";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 1:
            case 2: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 1,  2 -> new IllegalStateException(format2);
        };
    }
}
