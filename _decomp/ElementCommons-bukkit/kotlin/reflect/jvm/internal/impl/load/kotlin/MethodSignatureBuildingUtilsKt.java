// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

public final class MethodSignatureBuildingUtilsKt
{
    @NotNull
    public static final String signature(@NotNull final SignatureBuildingComponents $this$signature, @NotNull final ClassDescriptor classDescriptor, @NotNull final String jvmDescriptor) {
        Intrinsics.checkNotNullParameter($this$signature, "<this>");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        return $this$signature.signature(MethodSignatureMappingKt.getInternalName(classDescriptor), jvmDescriptor);
    }
}
