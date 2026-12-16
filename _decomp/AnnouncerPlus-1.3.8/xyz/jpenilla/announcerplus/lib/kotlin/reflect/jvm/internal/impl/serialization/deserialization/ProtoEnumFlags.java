// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public final class ProtoEnumFlags
{
    @NotNull
    public static final ProtoEnumFlags INSTANCE;
    
    private ProtoEnumFlags() {
    }
    
    @NotNull
    public final Modality modality(@Nullable final ProtoBuf.Modality modality) {
        return switch ((modality == null) ? -1 : WhenMappings.$EnumSwitchMapping$0[modality.ordinal()]) {
            case 1 -> Modality.FINAL;
            case 2 -> Modality.OPEN;
            case 3 -> Modality.ABSTRACT;
            case 4 -> Modality.SEALED;
            default -> Modality.FINAL;
        };
    }
    
    @NotNull
    public final ClassKind classKind(@Nullable final ProtoBuf.Class.Kind kind) {
        return switch ((kind == null) ? -1 : WhenMappings.$EnumSwitchMapping$3[kind.ordinal()]) {
            case 1 -> ClassKind.CLASS;
            case 2 -> ClassKind.INTERFACE;
            case 3 -> ClassKind.ENUM_CLASS;
            case 4 -> ClassKind.ENUM_ENTRY;
            case 5 -> ClassKind.ANNOTATION_CLASS;
            case 6,  7 -> ClassKind.OBJECT;
            default -> ClassKind.CLASS;
        };
    }
    
    @NotNull
    public final Variance variance(@NotNull final ProtoBuf.TypeParameter.Variance variance) {
        Intrinsics.checkNotNullParameter(variance, "variance");
        return switch (WhenMappings.$EnumSwitchMapping$5[variance.ordinal()]) {
            case 1 -> Variance.IN_VARIANCE;
            case 2 -> Variance.OUT_VARIANCE;
            case 3 -> Variance.INVARIANT;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    @NotNull
    public final Variance variance(@NotNull final ProtoBuf.Type.Argument.Projection projection) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        return switch (WhenMappings.$EnumSwitchMapping$6[projection.ordinal()]) {
            case 1 -> Variance.IN_VARIANCE;
            case 2 -> Variance.OUT_VARIANCE;
            case 3 -> Variance.INVARIANT;
            case 4 -> throw new IllegalArgumentException("Only IN, OUT and INV are supported. Actual argument: " + projection);
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    static {
        INSTANCE = new ProtoEnumFlags();
    }
}
