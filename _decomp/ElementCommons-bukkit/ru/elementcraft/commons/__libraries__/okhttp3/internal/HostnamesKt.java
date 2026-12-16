// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal;

import ru.elementcraft.commons.__libraries__.okio.Buffer;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import java.net.InetAddress;
import java.util.Locale;
import java.net.IDN;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 2, xi = 48, d1 = { "\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f" }, d2 = { "decodeIpv4Suffix", "", "input", "", "pos", "", "limit", "address", "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp" })
public final class HostnamesKt
{
    @Nullable
    public static final String toCanonicalHost(@NotNull final String $this$toCanonicalHost) {
        Intrinsics.checkNotNullParameter($this$toCanonicalHost, "<this>");
        final String host = $this$toCanonicalHost;
        if (StringsKt__StringsKt.contains$default(host, ":", false, 2, null)) {
            final InetAddress inetAddress2 = (StringsKt__StringsJVMKt.startsWith$default(host, "[", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(host, "]", false, 2, null)) ? decodeIpv6(host, 1, host.length() - 1) : decodeIpv6(host, 0, host.length());
            if (inetAddress2 == null) {
                return null;
            }
            final InetAddress inetAddress = inetAddress2;
            final byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                Intrinsics.checkNotNullExpressionValue(address, "address");
                return inet6AddressToAscii(address);
            }
            if (address.length == 4) {
                return inetAddress.getHostAddress();
            }
            throw new AssertionError((Object)("Invalid IPv6 address: '" + host + '\''));
        }
        else {
            try {
                final String ascii = IDN.toASCII(host);
                Intrinsics.checkNotNullExpressionValue(ascii, "toASCII(host)");
                final String s = ascii;
                final Locale us = Locale.US;
                Intrinsics.checkNotNullExpressionValue(us, "US");
                final String lowerCase = s.toLowerCase(us);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                final String result = lowerCase;
                if (result.length() == 0) {
                    return null;
                }
                return containsInvalidHostnameAsciiCodes(result) ? null : result;
            }
            catch (final IllegalArgumentException _) {
                return null;
            }
        }
    }
    
    private static final boolean containsInvalidHostnameAsciiCodes(final String $this$containsInvalidHostnameAsciiCodes) {
        for (int i = 0; i < $this$containsInvalidHostnameAsciiCodes.length(); ++i) {
            final char c = $this$containsInvalidHostnameAsciiCodes.charAt(i);
            if (Intrinsics.compare(c, 31) <= 0 || Intrinsics.compare(c, 127) >= 0) {
                return true;
            }
            if (StringsKt__StringsKt.indexOf$default(" #%/:?@[\\]", c, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }
    
    private static final InetAddress decodeIpv6(final String input, final int pos, final int limit) {
        final byte[] address = new byte[16];
        int b = 0;
        int compress = -1;
        int groupOffset = -1;
        int i = pos;
        while (i < limit) {
            if (b == address.length) {
                return null;
            }
            if (i + 2 <= limit && StringsKt__StringsJVMKt.startsWith$default(input, "::", i, false, 4, null)) {
                if (compress != -1) {
                    return null;
                }
                i += 2;
                b += 2;
                compress = b;
                if (i == limit) {
                    break;
                }
            }
            else if (b != 0) {
                if (StringsKt__StringsJVMKt.startsWith$default(input, ":", i, false, 4, null)) {
                    ++i;
                }
                else {
                    if (!StringsKt__StringsJVMKt.startsWith$default(input, ".", i, false, 4, null)) {
                        return null;
                    }
                    if (!decodeIpv4Suffix(input, groupOffset, limit, address, b - 2)) {
                        return null;
                    }
                    b += 2;
                    break;
                }
            }
            int value = 0;
            groupOffset = i;
            while (i < limit) {
                final int hexDigit = Util.parseHexDigit(input.charAt(i));
                if (hexDigit == -1) {
                    break;
                }
                value = (value << 4) + hexDigit;
                ++i;
            }
            final int groupLength = i - groupOffset;
            if (groupLength == 0 || groupLength > 4) {
                return null;
            }
            address[b++] = (byte)(value >>> 8 & 0xFF);
            address[b++] = (byte)(value & 0xFF);
        }
        if (b != address.length) {
            if (compress == -1) {
                return null;
            }
            System.arraycopy(address, compress, address, address.length - (b - compress), b - compress);
            Arrays.fill(address, compress, compress + (address.length - b), (byte)0);
        }
        return InetAddress.getByAddress(address);
    }
    
    private static final boolean decodeIpv4Suffix(final String input, final int pos, final int limit, final byte[] address, final int addressOffset) {
        int b = addressOffset;
        int i = pos;
        while (i < limit) {
            if (b == address.length) {
                return false;
            }
            if (b != addressOffset) {
                if (input.charAt(i) != '.') {
                    return false;
                }
                ++i;
            }
            int value = 0;
            final int groupOffset = i;
            while (i < limit) {
                final char c = input.charAt(i);
                if (Intrinsics.compare(c, 48) < 0) {
                    break;
                }
                if (Intrinsics.compare(c, 57) > 0) {
                    break;
                }
                if (value == 0 && groupOffset != i) {
                    return false;
                }
                value = value * 10 + c - 48;
                if (value > 255) {
                    return false;
                }
                ++i;
            }
            final int groupLength = i - groupOffset;
            if (groupLength == 0) {
                return false;
            }
            address[b++] = (byte)value;
        }
        return b == addressOffset + 4;
    }
    
    private static final String inet6AddressToAscii(final byte[] address) {
        int longestRunOffset = 0;
        longestRunOffset = -1;
        int longestRunLength = 0;
        final int n = 0;
        for (int i = 0; i < address.length; i += 2) {
            final int currentRunOffset = i;
            while (i < 16 && address[i] == 0 && address[i + 1] == 0) {
                i += 2;
            }
            final int currentRunLength = i - currentRunOffset;
            if (currentRunLength > longestRunLength && currentRunLength >= 4) {
                longestRunOffset = currentRunOffset;
                longestRunLength = currentRunLength;
            }
        }
        final Buffer result = new Buffer();
        int i = 0;
        while (i < address.length) {
            if (i == longestRunOffset) {
                result.writeByte(58);
                i += longestRunLength;
                if (i != 16) {
                    continue;
                }
                result.writeByte(58);
            }
            else {
                if (i > 0) {
                    result.writeByte(58);
                }
                final int group = Util.and(address[i], 255) << 8 | Util.and(address[i + 1], 255);
                result.writeHexadecimalUnsignedLong((long)group);
                i += 2;
            }
        }
        return result.readUtf8();
    }
}
