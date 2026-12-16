// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKeyHolder;
import org.jetbrains.annotations.Nullable;
import java.util.function.Supplier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKeyContainer;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000$\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0002\u0010\b\u001a)\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\n¢\u0006\u0002\u0010\u000b\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0086\b¨\u0006\u000e" }, d2 = { "getOrNull", "T", "", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/key/CloudKeyContainer;", "key", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/key/CloudKey;", "(Lorg/incendo/cloud/key/CloudKeyContainer;Lorg/incendo/cloud/key/CloudKey;)Ljava/lang/Object;", "", "(Lorg/incendo/cloud/key/CloudKeyContainer;Ljava/lang/String;)Ljava/lang/Object;", "keyHolder", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/key/CloudKeyHolder;", "(Lorg/incendo/cloud/key/CloudKeyContainer;Lorg/incendo/cloud/key/CloudKeyHolder;)Ljava/lang/Object;", "cloudKey", "name", "cloud-kotlin-extensions" })
public final class CloudKeyExtensionsKt
{
    @Nullable
    public static final <T> T getOrNull(@NotNull final CloudKeyContainer $this$getOrNull, @NotNull final CloudKey<T> key) {
        Intrinsics.checkNotNullParameter($this$getOrNull, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$getOrNull.optional(key).orElseGet(null);
    }
    
    @Nullable
    public static final <T> T getOrNull(@NotNull final CloudKeyContainer $this$getOrNull, @NotNull final String key) {
        Intrinsics.checkNotNullParameter($this$getOrNull, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return $this$getOrNull.optional(key).orElseGet(null);
    }
    
    @Nullable
    public static final <T> T getOrNull(@NotNull final CloudKeyContainer $this$getOrNull, @NotNull final CloudKeyHolder<T> keyHolder) {
        Intrinsics.checkNotNullParameter($this$getOrNull, "<this>");
        Intrinsics.checkNotNullParameter(keyHolder, "keyHolder");
        return $this$getOrNull.optional(keyHolder).orElseGet(null);
    }
}
