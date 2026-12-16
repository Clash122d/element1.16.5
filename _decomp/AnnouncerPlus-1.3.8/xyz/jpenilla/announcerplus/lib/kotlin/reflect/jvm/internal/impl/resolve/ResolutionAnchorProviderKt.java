// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;

public final class ResolutionAnchorProviderKt
{
    @NotNull
    private static final ModuleCapability<ResolutionAnchorProvider> RESOLUTION_ANCHOR_PROVIDER_CAPABILITY;
    
    @Nullable
    public static final ModuleDescriptor getResolutionAnchorIfAny(@NotNull final ModuleDescriptor $this$getResolutionAnchorIfAny) {
        Intrinsics.checkNotNullParameter($this$getResolutionAnchorIfAny, "<this>");
        final ResolutionAnchorProvider resolutionAnchorProvider = $this$getResolutionAnchorIfAny.getCapability(ResolutionAnchorProviderKt.RESOLUTION_ANCHOR_PROVIDER_CAPABILITY);
        return (resolutionAnchorProvider != null) ? resolutionAnchorProvider.getResolutionAnchor($this$getResolutionAnchorIfAny) : null;
    }
    
    static {
        RESOLUTION_ANCHOR_PROVIDER_CAPABILITY = new ModuleCapability<ResolutionAnchorProvider>("ResolutionAnchorProvider");
    }
}
