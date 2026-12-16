// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public final class ProtoEnumFlagsUtilsKt
{
    @NotNull
    public static final CallableMemberDescriptor.Kind memberKind(@NotNull final ProtoEnumFlags $this$memberKind, @Nullable final ProtoBuf.MemberKind memberKind) {
        Intrinsics.checkNotNullParameter($this$memberKind, "<this>");
        return switch ((memberKind == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[memberKind.ordinal()]) {
            case 1 -> CallableMemberDescriptor.Kind.DECLARATION;
            case 2 -> CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
            case 3 -> CallableMemberDescriptor.Kind.DELEGATION;
            case 4 -> CallableMemberDescriptor.Kind.SYNTHESIZED;
            default -> CallableMemberDescriptor.Kind.DECLARATION;
        };
    }
    
    @NotNull
    public static final DescriptorVisibility descriptorVisibility(@NotNull final ProtoEnumFlags $this$descriptorVisibility, @Nullable final ProtoBuf.Visibility visibility) {
        Intrinsics.checkNotNullParameter($this$descriptorVisibility, "<this>");
        DescriptorVisibility descriptorVisibility = null;
        switch ((visibility == null) ? -1 : WhenMappings.$EnumSwitchMapping$2[visibility.ordinal()]) {
            case 1: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.INTERNAL, "INTERNAL");
                break;
            }
            case 2: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.PRIVATE, "PRIVATE");
                break;
            }
            case 3: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.PRIVATE_TO_THIS, "PRIVATE_TO_THIS");
                break;
            }
            case 4: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.PROTECTED, "PROTECTED");
                break;
            }
            case 5: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.PUBLIC, "PUBLIC");
                break;
            }
            case 6: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.LOCAL, "LOCAL");
                break;
            }
            default: {
                Intrinsics.checkNotNullExpressionValue(descriptorVisibility = DescriptorVisibilities.PRIVATE, "PRIVATE");
                break;
            }
        }
        return descriptorVisibility;
    }
}
