// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

public interface ExternalOverridabilityCondition
{
    @NotNull
    Result isOverridable(@NotNull final CallableDescriptor p0, @NotNull final CallableDescriptor p1, @Nullable final ClassDescriptor p2);
    
    @NotNull
    Contract getContract();
    
    public enum Result
    {
        OVERRIDABLE, 
        INCOMPATIBLE, 
        UNKNOWN;
    }
    
    public enum Contract
    {
        CONFLICTS_ONLY, 
        SUCCESS_ONLY, 
        BOTH;
    }
}
