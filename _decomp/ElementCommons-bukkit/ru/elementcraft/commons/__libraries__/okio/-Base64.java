// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\nH\u0000\u001a\u0016\u0010\u000b\u001a\u00020\n*\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001c\u0010\u0006\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005¨\u0006\r" }, d2 = { "BASE64", "", "getBASE64$annotations", "()V", "getBASE64", "()[B", "BASE64_URL_SAFE", "getBASE64_URL_SAFE$annotations", "getBASE64_URL_SAFE", "decodeBase64ToArray", "", "encodeBase64", "map", "ru.elementcraft.commons.__libraries__.okio" })
@JvmName(name = "-Base64")
public final class -Base64
{
    @NotNull
    private static final byte[] BASE64;
    @NotNull
    private static final byte[] BASE64_URL_SAFE;
    
    @NotNull
    public static final byte[] getBASE64() {
        return -Base64.BASE64;
    }
    
    @NotNull
    public static final byte[] getBASE64_URL_SAFE() {
        return -Base64.BASE64_URL_SAFE;
    }
    
    @Nullable
    public static final byte[] decodeBase64ToArray(@NotNull final String $this$decodeBase64ToArray) {
        Intrinsics.checkNotNullParameter($this$decodeBase64ToArray, "<this>");
        int limit;
        for (limit = $this$decodeBase64ToArray.length(); limit > 0; --limit) {
            final char c = $this$decodeBase64ToArray.charAt(limit - 1);
            if (c != '=' && c != '\n' && c != '\r' && c != ' ' && c != '\t') {
                break;
            }
        }
        final byte[] out = new byte[(int)(limit * 6L / 8L)];
        int outCount = 0;
        int inCount = 0;
        int word = 0;
        for (int pos = 0; pos < limit; ++pos) {
            final char c2 = $this$decodeBase64ToArray.charAt(pos);
            int bits = 0;
            if ('A' <= c2 && c2 < '[') {
                bits = c2 - 'A';
            }
            else if ('a' <= c2 && c2 < '{') {
                bits = c2 - 'G';
            }
            else if ('0' <= c2 && c2 < ':') {
                bits = c2 + '\u0004';
            }
            else if (c2 == '+' || c2 == '-') {
                bits = 62;
            }
            else if (c2 == '/' || c2 == '_') {
                bits = 63;
            }
            else {
                if (c2 == '\n' || c2 == '\r' || c2 == ' ' || c2 == '\t') {
                    continue;
                }
                return null;
            }
            word = (word << 6 | bits);
            if (++inCount % 4 == 0) {
                out[outCount++] = (byte)(word >> 16);
                out[outCount++] = (byte)(word >> 8);
                out[outCount++] = (byte)word;
            }
        }
        final int lastWordChars = inCount % 4;
        switch (lastWordChars) {
            case 1: {
                return null;
            }
            case 2: {
                word <<= 12;
                out[outCount++] = (byte)(word >> 16);
                break;
            }
            case 3: {
                word <<= 6;
                out[outCount++] = (byte)(word >> 16);
                out[outCount++] = (byte)(word >> 8);
                break;
            }
        }
        if (outCount == out.length) {
            return out;
        }
        final byte[] copy = Arrays.copyOf(out, outCount);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(this, newSize)");
        return copy;
    }
    
    @NotNull
    public static final String encodeBase64(@NotNull final byte[] $this$encodeBase64, @NotNull final byte[] map) {
        Intrinsics.checkNotNullParameter($this$encodeBase64, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        final int length = ($this$encodeBase64.length + 2) / 3 * 4;
        byte[] out;
        int index;
        int end;
        int i;
        int b0;
        int b2;
        int b3;
        for (out = new byte[length], index = 0, end = $this$encodeBase64.length - $this$encodeBase64.length % 3, i = 0; i < end; b0 = $this$encodeBase64[i++], b2 = $this$encodeBase64[i++], b3 = $this$encodeBase64[i++], out[index++] = map[(b0 & 0xFF) >> 2], out[index++] = map[(b0 & 0x3) << 4 | (b2 & 0xFF) >> 4], out[index++] = map[(b2 & 0xF) << 2 | (b3 & 0xFF) >> 6], out[index++] = map[b3 & 0x3F]) {}
        switch ($this$encodeBase64.length - end) {
            case 1: {
                final int b4 = $this$encodeBase64[i];
                out[index++] = map[(b4 & 0xFF) >> 2];
                out[index++] = map[(b4 & 0x3) << 4];
                out[index] = (out[index++] = 61);
                break;
            }
            case 2: {
                final int b4 = $this$encodeBase64[i++];
                final int b5 = $this$encodeBase64[i];
                out[index++] = map[(b4 & 0xFF) >> 2];
                out[index++] = map[(b4 & 0x3) << 4 | (b5 & 0xFF) >> 4];
                out[index++] = map[(b5 & 0xF) << 2];
                out[index] = 61;
                break;
            }
        }
        return _JvmPlatformKt.toUtf8String(out);
    }
    
    static {
        BASE64 = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
        BASE64_URL_SAFE = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
    }
}
