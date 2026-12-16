// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class AbstractBinaryClassAnnotationLoaderKt
{
    @Nullable
    public static final MemberSignature getPropertySignature(@NotNull final ProtoBuf.Property proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, final boolean field, final boolean synthetic, final boolean requireHasFieldFlagForField) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = proto;
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
        if (field) {
            final JvmMemberSignature.Field jvmFieldSignature = JvmProtoBufUtil.INSTANCE.getJvmFieldSignature(proto, nameResolver, typeTable, requireHasFieldFlagForField);
            if (jvmFieldSignature == null) {
                return null;
            }
            final JvmMemberSignature.Field fieldSignature = jvmFieldSignature;
            return MemberSignature.Companion.fromJvmMemberSignature(fieldSignature);
        }
        else {
            if (synthetic && signature.hasSyntheticMethod()) {
                final MemberSignature.Companion companion = MemberSignature.Companion;
                final JvmProtoBuf.JvmMethodSignature syntheticMethod = signature.getSyntheticMethod();
                Intrinsics.checkNotNullExpressionValue(syntheticMethod, "getSyntheticMethod(...)");
                return companion.fromMethod(nameResolver, syntheticMethod);
            }
            return null;
        }
    }
}
