// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lkotlinx/serialization/internal/InternalHexConverter;", "", "<init>", "()V", "hexCode", "", "parseHexBinary", "", "s", "hexToInt", "", "ch", "", "printHexBinary", "data", "lowerCase", "", "toHexString", "n", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nPlatform.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/InternalHexConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,190:1\n1#2:191\n*E\n" })
public final class InternalHexConverter
{
    @NotNull
    public static final InternalHexConverter INSTANCE;
    @NotNull
    private static final String hexCode = "0123456789ABCDEF";
    
    private InternalHexConverter() {
    }
    
    @NotNull
    public final byte[] parseHexBinary(@NotNull final String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        final int len = s.length();
        if (len % 2 != 0) {
            final int n = 0;
            throw new IllegalArgumentException("HexBinary string must be even length".toString());
        }
        final byte[] bytes = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            final int h = this.hexToInt(s.charAt(i));
            final int l = this.hexToInt(s.charAt(i + 1));
            if (h == -1 || l == -1) {
                final int n2 = 0;
                throw new IllegalArgumentException(("Invalid hex chars: " + s.charAt(i) + s.charAt(i + 1)).toString());
            }
            bytes[i / 2] = (byte)((h << 4) + l);
        }
        return bytes;
    }
    
    private final int hexToInt(final char ch) {
        return ('0' <= ch && ch < ':') ? (ch - '0') : (('A' <= ch && ch < 'G') ? (ch - 'A' + 10) : (('a' <= ch && ch < 'g') ? (ch - 'a' + 10) : -1));
    }
    
    @NotNull
    public final String printHexBinary(@NotNull final byte[] data, final boolean lowerCase) {
        Intrinsics.checkNotNullParameter(data, "data");
        final StringBuilder r = new StringBuilder(data.length * 2);
        for (int i = 0; i < data.length; ++i) {
            final byte b = data[i];
            r.append("0123456789ABCDEF".charAt(b >> 4 & 0xF));
            r.append("0123456789ABCDEF".charAt(b & 0xF));
        }
        String s;
        if (lowerCase) {
            final String string = r.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNullExpressionValue(s = string.toLowerCase(Locale.ROOT), "toLowerCase(...)");
        }
        else {
            Intrinsics.checkNotNullExpressionValue(s = r.toString(), "toString(...)");
        }
        return s;
    }
    
    @NotNull
    public final String toHexString(final int n) {
        final byte[] arr = new byte[4];
        for (int i = 0; i < 4; ++i) {
            arr[i] = (byte)(n >> 24 - i * 8);
        }
        final String it = StringsKt__StringsKt.trimStart(this.printHexBinary(arr, true), '0');
        final int n2 = 0;
        String s = (it.length() > 0) ? it : null;
        if (s == null) {
            s = "0";
        }
        return s;
    }
    
    static {
        INSTANCE = new InternalHexConverter();
    }
}
