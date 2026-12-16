// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class InvalidModuleExceptionKt
{
    @NotNull
    private static final ModuleCapability<InvalidModuleNotifier> INVALID_MODULE_NOTIFIER_CAPABILITY;
    
    public static final void moduleInvalidated(@NotNull final ModuleDescriptor $this$moduleInvalidated) {
        Intrinsics.checkNotNullParameter($this$moduleInvalidated, "<this>");
        final InvalidModuleNotifier invalidModuleNotifier;
        final InvalidModuleNotifier capability = invalidModuleNotifier = $this$moduleInvalidated.getCapability(InvalidModuleExceptionKt.INVALID_MODULE_NOTIFIER_CAPABILITY);
        if (invalidModuleNotifier != null) {
            invalidModuleNotifier.notifyModuleInvalidated($this$moduleInvalidated);
            return;
        }
        final ModuleDescriptor $this$moduleInvalidated_u24lambda_u240 = $this$moduleInvalidated;
        final int n = 0;
        throw new InvalidModuleException("Accessing invalid module descriptor " + $this$moduleInvalidated_u24lambda_u240);
    }
    
    static {
        INVALID_MODULE_NOTIFIER_CAPABILITY = new ModuleCapability<InvalidModuleNotifier>("InvalidModuleNotifier");
    }
}
