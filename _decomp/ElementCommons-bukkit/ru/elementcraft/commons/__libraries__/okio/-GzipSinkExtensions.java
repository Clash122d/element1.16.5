// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\b¨\u0006\u0003" }, d2 = { "gzip", "Lru/elementcraft/commons/__libraries__/okio/GzipSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-GzipSinkExtensions")
public final class -GzipSinkExtensions
{
    @NotNull
    public static final GzipSink gzip(@NotNull final Sink $this$gzip) {
        Intrinsics.checkNotNullParameter($this$gzip, "<this>");
        final int $i$f$gzip = 0;
        return new GzipSink($this$gzip);
    }
}
