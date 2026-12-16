// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

public final class CompanionObjectMappingUtilsKt
{
    public static final boolean isMappedIntrinsicCompanionObject(@NotNull final CompanionObjectMapping $this$isMappedIntrinsicCompanionObject, @NotNull final ClassDescriptor classDescriptor) {
        Intrinsics.checkNotNullParameter($this$isMappedIntrinsicCompanionObject, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (DescriptorUtils.isCompanionObject(classDescriptor)) {
            final Iterable $this$contains = $this$isMappedIntrinsicCompanionObject.getClassIds();
            final ClassId classId = DescriptorUtilsKt.getClassId(classDescriptor);
            if (CollectionsKt___CollectionsKt.contains($this$contains, (classId != null) ? classId.getOuterClassId() : null)) {
                return true;
            }
        }
        return false;
    }
}
