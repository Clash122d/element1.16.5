// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.kotlin.extension;

import org.jetbrains.annotations.Nullable;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.optionals.OptionalsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0016\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u001a!\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003¢\u0006\u0002\u0010\u0004\u001a\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003¨\u0006\u0007" }, d2 = { "component1", "T", "", "Lxyz/jpenilla/announcerplus/lib/org/incendo/cloud/parser/ArgumentParseResult;", "(Lorg/incendo/cloud/parser/ArgumentParseResult;)Ljava/lang/Object;", "component2", "", "cloud-kotlin-extensions" })
public final class ArgumentParseResultExtensionsKt
{
    @Nullable
    public static final <T> T component1(@NotNull final ArgumentParseResult<T> $this$component1) {
        Intrinsics.checkNotNullParameter($this$component1, "<this>");
        final Optional<T> parsedValue = $this$component1.parsedValue();
        Intrinsics.checkNotNullExpressionValue(parsedValue, "parsedValue(...)");
        return OptionalsKt.getOrNull(parsedValue);
    }
    
    @Nullable
    public static final <T> Throwable component2(@NotNull final ArgumentParseResult<T> $this$component2) {
        Intrinsics.checkNotNullParameter($this$component2, "<this>");
        final Optional failure = $this$component2.failure();
        Intrinsics.checkNotNullExpressionValue(failure, "failure(...)");
        return OptionalsKt.getOrNull(failure);
    }
}
