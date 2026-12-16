// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public final class ProtoBufUtilKt
{
    @Nullable
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull final GeneratedMessageLite.ExtendableMessage<M> $this$getExtensionOrNull, @NotNull final GeneratedMessageLite.GeneratedExtension<M, T> extension) {
        Intrinsics.checkNotNullParameter($this$getExtensionOrNull, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        return $this$getExtensionOrNull.hasExtension(extension) ? $this$getExtensionOrNull.getExtension(extension) : null;
    }
    
    @Nullable
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull final GeneratedMessageLite.ExtendableMessage<M> $this$getExtensionOrNull, @NotNull final GeneratedMessageLite.GeneratedExtension<M, List<T>> extension, final int index) {
        Intrinsics.checkNotNullParameter($this$getExtensionOrNull, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        return (index < $this$getExtensionOrNull.getExtensionCount(extension)) ? $this$getExtensionOrNull.getExtension(extension, index) : null;
    }
}
