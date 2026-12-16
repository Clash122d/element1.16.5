// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import org.jetbrains.annotations.Nullable;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.optionals.OptionalsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.Either;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a4\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0004H\u0086\u0002¢\u0006\u0002\u0010\u0005\u001a4\u0010\u0006\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0004H\u0086\u0002¢\u0006\u0002\u0010\u0005¨\u0006\u0007" }, d2 = { "component1", "U", "", "V", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/type/Either;", "(Lorg/incendo/cloud/type/Either;)Ljava/lang/Object;", "component2", "cloud-kotlin-extensions" })
public final class EitherExtensionsKt
{
    @Nullable
    public static final <U, V> U component1(@NotNull final Either<U, V> $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        final Optional<U> primary = $this$component1.primary();
        Intrinsics.checkNotNullExpressionValue(primary, "primary(...)");
        return OptionalsKt.getOrNull(primary);
    }
    
    @Nullable
    public static final <U, V> V component2(@NotNull final Either<U, V> $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        final Optional<V> fallback = $this$component2.fallback();
        Intrinsics.checkNotNullExpressionValue(fallback, "fallback(...)");
        return OptionalsKt.getOrNull(fallback);
    }
}
