// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;

public final class DeserializationHelpersKt
{
    @NotNull
    public static final JvmMetadataVersion jvmMetadataVersionOrDefault(@NotNull final DeserializationConfiguration $this$jvmMetadataVersionOrDefault) {
        Intrinsics.checkNotNullParameter($this$jvmMetadataVersionOrDefault, "<this>");
        final BinaryVersion binaryVersion = $this$jvmMetadataVersionOrDefault.getBinaryVersion();
        JvmMetadataVersion instance = (binaryVersion instanceof JvmMetadataVersion) ? ((JvmMetadataVersion)binaryVersion) : null;
        if (instance == null) {
            instance = JvmMetadataVersion.INSTANCE;
        }
        return instance;
    }
}
