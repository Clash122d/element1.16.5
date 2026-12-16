// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.Intrinsics;
import java.util.zip.Inflater;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0086\b¨\u0006\u0005" }, d2 = { "inflate", "Lru/elementcraft/commons/__libraries__/okio/InflaterSource;", "Lru/elementcraft/commons/__libraries__/okio/Source;", "inflater", "Ljava/util/zip/Inflater;", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-InflaterSourceExtensions")
public final class -InflaterSourceExtensions
{
    @NotNull
    public static final InflaterSource inflate(@NotNull final Source $this$inflate, @NotNull final Inflater inflater) {
        Intrinsics.checkNotNullParameter($this$inflate, "<this>");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final int $i$f$inflate = 0;
        return new InflaterSource($this$inflate, inflater);
    }
}
