// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000:\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u001d\u0010\u0010\u001a\u00020\u0011*\u00060\u0013j\u0002`\u00122\u0006\u0010\u0014\u001a\u00020\u0006H\u0000¢\u0006\u0002\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u0006H\u0000¢\u0006\u0002\u0010\u0018\"&\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u000b\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019" }, d2 = { "toHexChar", "", "i", "", "ESCAPE_STRINGS", "", "", "getESCAPE_STRINGS$annotations", "()V", "getESCAPE_STRINGS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "ESCAPE_MARKERS", "", "getESCAPE_MARKERS", "()[B", "printQuoted", "", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "value", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "toBooleanStrictOrNull", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "kotlinx-serialization-json" })
public final class StringOpsKt
{
    @NotNull
    private static final String[] ESCAPE_STRINGS;
    @NotNull
    private static final byte[] ESCAPE_MARKERS;
    
    private static final char toHexChar(final int i) {
        final int d = i & 0xF;
        return (d < 10) ? ((char)(d + 48)) : ((char)(d - 10 + 97));
    }
    
    @NotNull
    public static final String[] getESCAPE_STRINGS() {
        return StringOpsKt.ESCAPE_STRINGS;
    }
    
    @NotNull
    public static final byte[] getESCAPE_MARKERS() {
        return StringOpsKt.ESCAPE_MARKERS;
    }
    
    public static final void printQuoted(@NotNull final StringBuilder $this$printQuoted, @NotNull final String value) {
        Intrinsics.checkNotNullParameter($this$printQuoted, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        $this$printQuoted.append('\"');
        int lastPos = 0;
        for (int i = 0; i < value.length(); ++i) {
            final int c = value.charAt(i);
            if (c < StringOpsKt.ESCAPE_STRINGS.length && StringOpsKt.ESCAPE_STRINGS[c] != null) {
                $this$printQuoted.append(value, lastPos, i);
                $this$printQuoted.append(StringOpsKt.ESCAPE_STRINGS[c]);
                lastPos = i + 1;
            }
        }
        if (lastPos != 0) {
            $this$printQuoted.append(value, lastPos, value.length());
        }
        else {
            $this$printQuoted.append(value);
        }
        $this$printQuoted.append('\"');
    }
    
    @Nullable
    public static final Boolean toBooleanStrictOrNull(@NotNull final String $this$toBooleanStrictOrNull) {
        Intrinsics.checkNotNullParameter($this$toBooleanStrictOrNull, "<this>");
        return StringsKt__StringsJVMKt.equals($this$toBooleanStrictOrNull, "true", true) ? Boolean.valueOf(true) : (StringsKt__StringsJVMKt.equals($this$toBooleanStrictOrNull, "false", true) ? Boolean.valueOf(false) : null);
    }
    
    static {
        final String[] $this$ESCAPE_STRINGS_u24lambda_u240;
        final String[] escape_STRINGS = $this$ESCAPE_STRINGS_u24lambda_u240 = new String[93];
        final int n = 0;
        for (int c = 0; c < 32; ++c) {
            final char c2 = toHexChar(c >> 12);
            final char c3 = toHexChar(c >> 8);
            final char c4 = toHexChar(c >> 4);
            final char c5 = toHexChar(c);
            $this$ESCAPE_STRINGS_u24lambda_u240[c] = "\\u" + c2 + c3 + c4 + c5;
        }
        $this$ESCAPE_STRINGS_u24lambda_u240[34] = "\\\"";
        $this$ESCAPE_STRINGS_u24lambda_u240[92] = "\\\\";
        $this$ESCAPE_STRINGS_u24lambda_u240[9] = "\\t";
        $this$ESCAPE_STRINGS_u24lambda_u240[8] = "\\b";
        $this$ESCAPE_STRINGS_u24lambda_u240[10] = "\\n";
        $this$ESCAPE_STRINGS_u24lambda_u240[13] = "\\r";
        $this$ESCAPE_STRINGS_u24lambda_u240[12] = "\\f";
        ESCAPE_STRINGS = escape_STRINGS;
        final byte[] $this$ESCAPE_MARKERS_u24lambda_u241;
        final byte[] escape_MARKERS = $this$ESCAPE_MARKERS_u24lambda_u241 = new byte[93];
        final int n2 = 0;
        for (int c = 0; c < 32; ++c) {
            $this$ESCAPE_MARKERS_u24lambda_u241[c] = 1;
        }
        $this$ESCAPE_MARKERS_u24lambda_u241[34] = 34;
        $this$ESCAPE_MARKERS_u24lambda_u241[92] = 92;
        $this$ESCAPE_MARKERS_u24lambda_u241[9] = 116;
        $this$ESCAPE_MARKERS_u24lambda_u241[8] = 98;
        $this$ESCAPE_MARKERS_u24lambda_u241[10] = 110;
        $this$ESCAPE_MARKERS_u24lambda_u241[13] = 114;
        $this$ESCAPE_MARKERS_u24lambda_u241[12] = 102;
        ESCAPE_MARKERS = escape_MARKERS;
    }
}
