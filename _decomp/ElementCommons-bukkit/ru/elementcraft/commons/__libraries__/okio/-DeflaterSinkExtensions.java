// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import java.util.zip.Deflater;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0086\b¨\u0006\u0005" }, d2 = { "deflate", "Lru/elementcraft/commons/__libraries__/okio/DeflaterSink;", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "deflater", "Ljava/util/zip/Deflater;", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-DeflaterSinkExtensions")
public final class -DeflaterSinkExtensions
{
    @NotNull
    public static final DeflaterSink deflate(@NotNull final Sink $this$deflate, @NotNull final Deflater deflater) {
        Intrinsics.checkNotNullParameter($this$deflate, "<this>");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        final int $i$f$deflate = 0;
        return new DeflaterSink($this$deflate, deflater);
    }
}
