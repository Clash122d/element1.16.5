// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Collection;

public final class VisibilityUtilKt
{
    @NotNull
    public static final CallableMemberDescriptor findMemberWithMaxVisibility(@NotNull final Collection<? extends CallableMemberDescriptor> descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        final boolean b = !descriptors.isEmpty();
        if (_Assertions.ENABLED && !b) {
            throw new AssertionError((Object)"Assertion failed");
        }
        CallableMemberDescriptor descriptor = null;
        for (final CallableMemberDescriptor candidate : descriptors) {
            if (descriptor == null) {
                descriptor = candidate;
            }
            else {
                final Integer result = DescriptorVisibilities.compare(descriptor.getVisibility(), candidate.getVisibility());
                if (result == null || result >= 0) {
                    continue;
                }
                descriptor = candidate;
            }
        }
        final CallableMemberDescriptor object = descriptor;
        Intrinsics.checkNotNull(object);
        return object;
    }
}
