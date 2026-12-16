// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public abstract class OverridingStrategy
{
    public abstract void addFakeOverride(@NotNull final CallableMemberDescriptor p0);
    
    public abstract void overrideConflict(@NotNull final CallableMemberDescriptor p0, @NotNull final CallableMemberDescriptor p1);
    
    public abstract void inheritanceConflict(@NotNull final CallableMemberDescriptor p0, @NotNull final CallableMemberDescriptor p1);
    
    public void setOverriddenDescriptors(@NotNull final CallableMemberDescriptor member, @NotNull final Collection<? extends CallableMemberDescriptor> overridden) {
        Intrinsics.checkNotNullParameter(member, "member");
        Intrinsics.checkNotNullParameter(overridden, "overridden");
        member.setOverriddenDescriptors(overridden);
    }
}
