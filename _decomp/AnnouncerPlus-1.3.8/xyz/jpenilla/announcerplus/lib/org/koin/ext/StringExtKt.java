// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.ext;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002" }, d2 = { "clearQuotes", "", "koin-core" })
public final class StringExtKt
{
    @NotNull
    public static final String clearQuotes(@NotNull final String $this$clearQuotes) {
        Intrinsics.checkNotNullParameter($this$clearQuotes, "<this>");
        final char quoteChar = '\"';
        String substring;
        if ($this$clearQuotes.length() <= 1) {
            substring = $this$clearQuotes;
        }
        else if (StringsKt___StringsKt.first($this$clearQuotes) == quoteChar && StringsKt___StringsKt.last($this$clearQuotes) == quoteChar) {
            Intrinsics.checkNotNullExpressionValue(substring = $this$clearQuotes.substring(1, StringsKt__StringsKt.getLastIndex($this$clearQuotes)), "substring(...)");
        }
        else {
            substring = $this$clearQuotes;
        }
        return substring;
    }
}
