// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.util.HashMap;
import java.io.ByteArrayOutputStream;
import java.util.Map;

final class PDFDocEncoding
{
    private static final char REPLACEMENT_CHARACTER = '\ufffd';
    private static final int[] CODE_TO_UNI;
    private static final Map<Character, Integer> UNI_TO_CODE;
    
    private PDFDocEncoding() {
    }
    
    private static void set(final int code, final char unicode) {
        PDFDocEncoding.CODE_TO_UNI[code] = unicode;
        PDFDocEncoding.UNI_TO_CODE.put(unicode, code);
    }
    
    public static String toString(final byte[] bytes) {
        final StringBuilder sb = new StringBuilder();
        for (final byte b : bytes) {
            if ((b & 0xFF) >= PDFDocEncoding.CODE_TO_UNI.length) {
                sb.append('?');
            }
            else {
                sb.append((char)PDFDocEncoding.CODE_TO_UNI[b & 0xFF]);
            }
        }
        return sb.toString();
    }
    
    public static byte[] getBytes(final String text) {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        for (final char c : text.toCharArray()) {
            final Integer code = PDFDocEncoding.UNI_TO_CODE.get(c);
            if (code == null) {
                out.write(0);
            }
            else {
                out.write(code);
            }
        }
        return out.toByteArray();
    }
    
    public static boolean containsChar(final char character) {
        return PDFDocEncoding.UNI_TO_CODE.containsKey(character);
    }
    
    static {
        CODE_TO_UNI = new int[256];
        UNI_TO_CODE = new HashMap<Character, Integer>(256);
        for (int i = 0; i < 256; ++i) {
            if (i <= 23 || i >= 32) {
                if (i <= 126 || i >= 161) {
                    if (i != 173) {
                        set(i, (char)i);
                    }
                }
            }
        }
        set(24, '\u02d8');
        set(25, '\u02c7');
        set(26, '\u02c6');
        set(27, '\u02d9');
        set(28, '\u02dd');
        set(29, '\u02db');
        set(30, '\u02da');
        set(31, '\u02dc');
        set(127, '\ufffd');
        set(128, '\u2022');
        set(129, '\u2020');
        set(130, '\u2021');
        set(131, '\u2026');
        set(132, '\u2014');
        set(133, '\u2013');
        set(134, '\u0192');
        set(135, '\u2044');
        set(136, '\u2039');
        set(137, '\u203a');
        set(138, '\u2212');
        set(139, '\u2030');
        set(140, '\u201e');
        set(141, '\u201c');
        set(142, '\u201d');
        set(143, '\u2018');
        set(144, '\u2019');
        set(145, '\u201a');
        set(146, '\u2122');
        set(147, '\ufb01');
        set(148, '\ufb02');
        set(149, '\u0141');
        set(150, '\u0152');
        set(151, '\u0160');
        set(152, '\u0178');
        set(153, '\u017d');
        set(154, '\u0131');
        set(155, '\u0142');
        set(156, '\u0153');
        set(157, '\u0161');
        set(158, '\u017e');
        set(159, '\ufffd');
        set(160, '\u20ac');
    }
}
