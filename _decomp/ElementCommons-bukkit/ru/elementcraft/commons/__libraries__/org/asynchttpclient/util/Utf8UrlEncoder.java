// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

import java.util.BitSet;

public final class Utf8UrlEncoder
{
    private static final BitSet RFC3986_UNRESERVED_CHARS;
    private static final BitSet RFC3986_GENDELIM_CHARS;
    private static final BitSet RFC3986_SUBDELIM_CHARS;
    private static final BitSet RFC3986_RESERVED_CHARS;
    private static final BitSet RFC3986_PCHARS;
    private static final BitSet BUILT_PATH_UNTOUCHED_CHARS;
    private static final BitSet BUILT_QUERY_UNTOUCHED_CHARS;
    private static final BitSet FORM_URL_ENCODED_SAFE_CHARS;
    private static final char[] HEX;
    
    private Utf8UrlEncoder() {
    }
    
    public static String encodePath(final String input) {
        final StringBuilder sb = lazyAppendEncoded(null, input, Utf8UrlEncoder.BUILT_PATH_UNTOUCHED_CHARS, false);
        return (sb == null) ? input : sb.toString();
    }
    
    public static StringBuilder encodeAndAppendQuery(final StringBuilder sb, final String query) {
        return appendEncoded(sb, query, Utf8UrlEncoder.BUILT_QUERY_UNTOUCHED_CHARS, false);
    }
    
    public static String encodeQueryElement(final String input) {
        final StringBuilder sb = new StringBuilder(input.length() + 6);
        encodeAndAppendQueryElement(sb, input);
        return sb.toString();
    }
    
    public static StringBuilder encodeAndAppendQueryElement(final StringBuilder sb, final CharSequence input) {
        return appendEncoded(sb, input, Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS, false);
    }
    
    public static StringBuilder encodeAndAppendFormElement(final StringBuilder sb, final CharSequence input) {
        return appendEncoded(sb, input, Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS, true);
    }
    
    public static String percentEncodeQueryElement(final String input) {
        if (input == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder(input.length() + 6);
        encodeAndAppendPercentEncoded(sb, input);
        return sb.toString();
    }
    
    public static StringBuilder encodeAndAppendPercentEncoded(final StringBuilder sb, final CharSequence input) {
        return appendEncoded(sb, input, Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS, false);
    }
    
    private static StringBuilder lazyInitStringBuilder(final CharSequence input, final int firstNonUsAsciiPosition) {
        final StringBuilder sb = new StringBuilder(input.length() + 6);
        for (int i = 0; i < firstNonUsAsciiPosition; ++i) {
            sb.append(input.charAt(i));
        }
        return sb;
    }
    
    private static StringBuilder lazyAppendEncoded(StringBuilder sb, final CharSequence input, final BitSet dontNeedEncoding, final boolean encodeSpaceAsPlus) {
        int c;
        for (int i = 0; i < input.length(); i += Character.charCount(c)) {
            c = Character.codePointAt(input, i);
            if (c <= 127) {
                if (dontNeedEncoding.get(c)) {
                    if (sb != null) {
                        sb.append((char)c);
                    }
                }
                else {
                    if (sb == null) {
                        sb = lazyInitStringBuilder(input, i);
                    }
                    appendSingleByteEncoded(sb, c, encodeSpaceAsPlus);
                }
            }
            else {
                if (sb == null) {
                    sb = lazyInitStringBuilder(input, i);
                }
                appendMultiByteEncoded(sb, c);
            }
        }
        return sb;
    }
    
    private static StringBuilder appendEncoded(final StringBuilder sb, final CharSequence input, final BitSet dontNeedEncoding, final boolean encodeSpaceAsPlus) {
        int c;
        for (int i = 0; i < input.length(); i += Character.charCount(c)) {
            c = Character.codePointAt(input, i);
            if (c <= 127) {
                if (dontNeedEncoding.get(c)) {
                    sb.append((char)c);
                }
                else {
                    appendSingleByteEncoded(sb, c, encodeSpaceAsPlus);
                }
            }
            else {
                appendMultiByteEncoded(sb, c);
            }
        }
        return sb;
    }
    
    private static void appendSingleByteEncoded(final StringBuilder sb, final int value, final boolean encodeSpaceAsPlus) {
        if (value == 32 && encodeSpaceAsPlus) {
            sb.append('+');
            return;
        }
        sb.append('%');
        sb.append(Utf8UrlEncoder.HEX[value >> 4]);
        sb.append(Utf8UrlEncoder.HEX[value & 0xF]);
    }
    
    private static void appendMultiByteEncoded(final StringBuilder sb, final int value) {
        if (value < 2048) {
            appendSingleByteEncoded(sb, 0xC0 | value >> 6, false);
            appendSingleByteEncoded(sb, 0x80 | (value & 0x3F), false);
        }
        else if (value < 65536) {
            appendSingleByteEncoded(sb, 0xE0 | value >> 12, false);
            appendSingleByteEncoded(sb, 0x80 | (value >> 6 & 0x3F), false);
            appendSingleByteEncoded(sb, 0x80 | (value & 0x3F), false);
        }
        else {
            appendSingleByteEncoded(sb, 0xF0 | value >> 18, false);
            appendSingleByteEncoded(sb, 0x80 | (value >> 12 & 0x3F), false);
            appendSingleByteEncoded(sb, 0x80 | (value >> 6 & 0x3F), false);
            appendSingleByteEncoded(sb, 0x80 | (value & 0x3F), false);
        }
    }
    
    static {
        RFC3986_UNRESERVED_CHARS = new BitSet();
        RFC3986_GENDELIM_CHARS = new BitSet();
        RFC3986_SUBDELIM_CHARS = new BitSet();
        RFC3986_RESERVED_CHARS = new BitSet();
        RFC3986_PCHARS = new BitSet();
        BUILT_PATH_UNTOUCHED_CHARS = new BitSet();
        BUILT_QUERY_UNTOUCHED_CHARS = new BitSet();
        FORM_URL_ENCODED_SAFE_CHARS = new BitSet();
        HEX = "0123456789ABCDEF".toCharArray();
        for (int i = 97; i <= 122; ++i) {
            Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(i);
        }
        for (int i = 65; i <= 90; ++i) {
            Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(i);
        }
        for (int i = 48; i <= 57; ++i) {
            Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(i);
        }
        Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(45);
        Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(46);
        Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(95);
        Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS.set(126);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(58);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(47);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(63);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(35);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(91);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(93);
        Utf8UrlEncoder.RFC3986_GENDELIM_CHARS.set(64);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(33);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(36);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(38);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(39);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(40);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(41);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(42);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(43);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(44);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(59);
        Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS.set(61);
        Utf8UrlEncoder.RFC3986_RESERVED_CHARS.or(Utf8UrlEncoder.RFC3986_GENDELIM_CHARS);
        Utf8UrlEncoder.RFC3986_RESERVED_CHARS.or(Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS);
        Utf8UrlEncoder.RFC3986_PCHARS.or(Utf8UrlEncoder.RFC3986_UNRESERVED_CHARS);
        Utf8UrlEncoder.RFC3986_PCHARS.or(Utf8UrlEncoder.RFC3986_SUBDELIM_CHARS);
        Utf8UrlEncoder.RFC3986_PCHARS.set(58);
        Utf8UrlEncoder.RFC3986_PCHARS.set(64);
        Utf8UrlEncoder.BUILT_PATH_UNTOUCHED_CHARS.or(Utf8UrlEncoder.RFC3986_PCHARS);
        Utf8UrlEncoder.BUILT_PATH_UNTOUCHED_CHARS.set(37);
        Utf8UrlEncoder.BUILT_PATH_UNTOUCHED_CHARS.set(47);
        Utf8UrlEncoder.BUILT_QUERY_UNTOUCHED_CHARS.or(Utf8UrlEncoder.RFC3986_PCHARS);
        Utf8UrlEncoder.BUILT_QUERY_UNTOUCHED_CHARS.set(37);
        Utf8UrlEncoder.BUILT_QUERY_UNTOUCHED_CHARS.set(47);
        Utf8UrlEncoder.BUILT_QUERY_UNTOUCHED_CHARS.set(63);
        for (int i = 97; i <= 122; ++i) {
            Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(i);
        }
        for (int i = 65; i <= 90; ++i) {
            Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(i);
        }
        for (int i = 48; i <= 57; ++i) {
            Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(i);
        }
        Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(45);
        Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(46);
        Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(95);
        Utf8UrlEncoder.FORM_URL_ENCODED_SAFE_CHARS.set(42);
    }
}
