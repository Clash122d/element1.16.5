// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;

public final class KotlinClassFinderKt
{
    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull final KotlinClassFinder $this$findKotlinClass, @NotNull final ClassId classId, @NotNull final JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter($this$findKotlinClass, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        final KotlinClassFinder.Result kotlinClassOrContent = $this$findKotlinClass.findKotlinClassOrContent(classId, jvmMetadataVersion);
        return (kotlinClassOrContent != null) ? kotlinClassOrContent.toKotlinJvmBinaryClass() : null;
    }
    
    @Nullable
    public static final KotlinJvmBinaryClass findKotlinClass(@NotNull final KotlinClassFinder $this$findKotlinClass, @NotNull final JavaClass javaClass, @NotNull final JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.checkNotNullParameter($this$findKotlinClass, "<this>");
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
        final KotlinClassFinder.Result kotlinClassOrContent = $this$findKotlinClass.findKotlinClassOrContent(javaClass, jvmMetadataVersion);
        return (kotlinClassOrContent != null) ? kotlinClassOrContent.toKotlinJvmBinaryClass() : null;
    }
}
