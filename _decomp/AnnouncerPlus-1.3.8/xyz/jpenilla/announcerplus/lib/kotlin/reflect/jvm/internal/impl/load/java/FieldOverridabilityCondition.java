// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JavaDescriptorUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

public final class FieldOverridabilityCondition implements ExternalOverridabilityCondition
{
    @NotNull
    @Override
    public Result isOverridable(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (!(subDescriptor instanceof PropertyDescriptor) || !(superDescriptor instanceof PropertyDescriptor)) {
            return Result.UNKNOWN;
        }
        if (!Intrinsics.areEqual(subDescriptor.getName(), superDescriptor.getName())) {
            return Result.UNKNOWN;
        }
        if (JavaDescriptorUtilKt.isJavaField((PropertyDescriptor)subDescriptor) && JavaDescriptorUtilKt.isJavaField((PropertyDescriptor)superDescriptor)) {
            return Result.OVERRIDABLE;
        }
        if (JavaDescriptorUtilKt.isJavaField((PropertyDescriptor)subDescriptor) || JavaDescriptorUtilKt.isJavaField((PropertyDescriptor)superDescriptor)) {
            return Result.INCOMPATIBLE;
        }
        return Result.UNKNOWN;
    }
    
    @NotNull
    @Override
    public Contract getContract() {
        return Contract.BOTH;
    }
}
