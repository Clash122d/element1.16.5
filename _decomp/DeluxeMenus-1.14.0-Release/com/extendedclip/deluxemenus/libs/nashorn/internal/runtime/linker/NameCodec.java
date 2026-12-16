// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.linker;

public final class NameCodec
{
    private static final char ESCAPE_C = '\\';
    private static final char NULL_ESCAPE_C = '=';
    private static final String NULL_ESCAPE = "\\=";
    public static final String EMPTY_NAME;
    private static final String DANGEROUS_CHARS = "\\/.;:$[]<>";
    private static final String REPLACEMENT_CHARS = "-|,?!%{}^_";
    private static final int DANGEROUS_CHAR_FIRST_INDEX = 1;
    private static final long[] SPECIAL_BITMAP;
    
    private NameCodec() {
    }
    
    public static String encode(final String name) {
        final String bn = mangle(name);
        assert !(!looksMangled(bn)) : bn;
        assert name.equals(decode(bn)) : name;
        return bn;
    }
    
    public static String decode(final String name) {
        String sn = name;
        if (!sn.isEmpty() && looksMangled(name)) {
            sn = demangle(name);
            assert name.equals(mangle(sn)) : name + " => " + sn + " => " + mangle(sn);
        }
        return sn;
    }
    
    private static boolean looksMangled(final String s) {
        return s.charAt(0) == '\\';
    }
    
    private static String mangle(final String s) {
        if (s.length() == 0) {
            return "\\=";
        }
        StringBuilder sb = null;
        for (int i = 0, slen = s.length(); i < slen; ++i) {
            final char c = s.charAt(i);
            boolean needEscape = false;
            if (c == '\\') {
                if (i + 1 < slen) {
                    final char c2 = s.charAt(i + 1);
                    if ((i == 0 && c2 == '=') || c2 != originalOfReplacement(c2)) {
                        needEscape = true;
                    }
                }
            }
            else {
                needEscape = isDangerous(c);
            }
            if (!needEscape) {
                if (sb != null) {
                    sb.append(c);
                }
            }
            else {
                if (sb == null) {
                    sb = new StringBuilder(s.length() + 10);
                    if (s.charAt(0) != '\\' && i > 0) {
                        sb.append("\\=");
                    }
                    sb.append(s, 0, i);
                }
                sb.append('\\');
                sb.append(replacementOf(c));
            }
        }
        if (sb != null) {
            return sb.toString();
        }
        return s;
    }
    
    private static String demangle(final String s) {
        StringBuilder sb = null;
        int stringStart = 0;
        if (s.startsWith("\\=")) {
            stringStart = 2;
        }
        for (int i = stringStart, slen = s.length(); i < slen; ++i) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < slen) {
                final char rc = s.charAt(i + 1);
                final char oc = originalOfReplacement(rc);
                if (oc != rc) {
                    if (sb == null) {
                        sb = new StringBuilder(s.length());
                        sb.append(s, stringStart, i);
                    }
                    ++i;
                    c = oc;
                }
            }
            if (sb != null) {
                sb.append(c);
            }
        }
        if (sb != null) {
            return sb.toString();
        }
        return s.substring(stringStart);
    }
    
    private static boolean isSpecial(final char c) {
        return c >>> 6 < NameCodec.SPECIAL_BITMAP.length && (NameCodec.SPECIAL_BITMAP[c >>> 6] >> c & 0x1L) != 0x0L;
    }
    
    private static char replacementOf(final char c) {
        if (!isSpecial(c)) {
            return c;
        }
        final int i = "\\/.;:$[]<>".indexOf(c);
        if (i < 0) {
            return c;
        }
        return "-|,?!%{}^_".charAt(i);
    }
    
    private static char originalOfReplacement(final char c) {
        if (!isSpecial(c)) {
            return c;
        }
        final int i = "-|,?!%{}^_".indexOf(c);
        if (i < 0) {
            return c;
        }
        return "\\/.;:$[]<>".charAt(i);
    }
    
    private static boolean isDangerous(final char c) {
        return isSpecial(c) && "\\/.;:$[]<>".indexOf(c) >= 1;
    }
    
    static {
        EMPTY_NAME = new String(new char[] { '\\', '=' });
        SPECIAL_BITMAP = new long[2];
        final String SPECIAL = "\\/.;:$[]<>-|,?!%{}^_";
        for (final char c : "\\/.;:$[]<>-|,?!%{}^_".toCharArray()) {
            final long[] special_BITMAP = NameCodec.SPECIAL_BITMAP;
            final int n = c >>> 6;
            special_BITMAP[n] |= 1L << c;
        }
    }
}
