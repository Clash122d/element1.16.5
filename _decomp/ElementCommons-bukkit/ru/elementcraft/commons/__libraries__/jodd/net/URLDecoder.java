// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class URLDecoder
{
    public static String decode(final String url) {
        return decode(url, StandardCharsets.UTF_8, false);
    }
    
    public static String decode(final String source, final Charset encoding) {
        return decode(source, encoding, false);
    }
    
    public static String decodeQuery(final String source) {
        return decode(source, StandardCharsets.UTF_8, true);
    }
    
    public static String decodeQuery(final String source, final Charset encoding) {
        return decode(source, encoding, true);
    }
    
    private static String decode(final String source, final Charset encoding, final boolean decodePlus) {
        final int length = source.length();
        final ByteArrayOutputStream bos = new ByteArrayOutputStream(length);
        boolean changed = false;
        for (int i = 0; i < length; ++i) {
            int ch = source.charAt(i);
            switch (ch) {
                case 37: {
                    if (i + 2 >= length) {
                        throw new IllegalArgumentException("Invalid sequence: " + source.substring(i));
                    }
                    final char hex1 = source.charAt(i + 1);
                    final char hex2 = source.charAt(i + 2);
                    final int u = Character.digit(hex1, 16);
                    final int l = Character.digit(hex2, 16);
                    if (u == -1 || l == -1) {
                        throw new IllegalArgumentException("Invalid sequence: " + source.substring(i));
                    }
                    bos.write((char)((u << 4) + l));
                    i += 2;
                    changed = true;
                    continue;
                }
                case 43: {
                    if (decodePlus) {
                        ch = 32;
                        changed = true;
                        break;
                    }
                    break;
                }
            }
            bos.write(ch);
        }
        return changed ? new String(bos.toByteArray(), encoding) : source;
    }
}
