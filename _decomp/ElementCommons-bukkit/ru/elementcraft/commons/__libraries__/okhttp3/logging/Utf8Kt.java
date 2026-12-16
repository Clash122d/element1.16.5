// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.logging;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.okio.Buffer;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003" }, d2 = { "isProbablyUtf8", "", "Lru/elementcraft/commons/__libraries__/okio/Buffer;", "okhttp-logging-interceptor" })
public final class Utf8Kt
{
    public static final boolean isProbablyUtf8(@NotNull final Buffer $this$isProbablyUtf8) {
        Intrinsics.checkNotNullParameter($this$isProbablyUtf8, "<this>");
        try {
            final Buffer prefix = new Buffer();
            final long byteCount = RangesKt___RangesKt.coerceAtMost($this$isProbablyUtf8.size(), 64L);
            $this$isProbablyUtf8.copyTo(prefix, 0L, byteCount);
            for (int i = 0; i < 16 && !prefix.exhausted(); ++i) {
                final int codePoint = prefix.readUtf8CodePoint();
                if (Character.isISOControl(codePoint) && !Character.isWhitespace(codePoint)) {
                    return false;
                }
            }
            return true;
        }
        catch (final EOFException _) {
            return false;
        }
    }
}
