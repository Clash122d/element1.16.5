// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

public class HtmlEncoder
{
    private static final int LEN = 161;
    private static final int LEN_XML = 64;
    private static final char[][] TEXT;
    private static final char[][] ATTR_SQ;
    private static final char[][] ATTR_DQ;
    private static final char[][] TEXT_XML;
    private static final char[] AMP;
    private static final char[] QUOT;
    private static final char[] APOS;
    private static final char[] LT;
    private static final char[] GT;
    private static final char[] NBSP;
    
    public static String attributeDoubleQuoted(final CharSequence value) {
        return encode(value, HtmlEncoder.ATTR_DQ, 161);
    }
    
    public static String attributeSingleQuoted(final CharSequence value) {
        return encode(value, HtmlEncoder.ATTR_SQ, 161);
    }
    
    public static String text(final CharSequence text) {
        return encode(text, HtmlEncoder.TEXT, 161);
    }
    
    public static String xml(final CharSequence text) {
        return encode(text, HtmlEncoder.TEXT_XML, 64);
    }
    
    private static String encode(final CharSequence text, final char[][] buff, final int bufflen) {
        final int len;
        if (text == null || (len = text.length()) == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder(len + (len >> 2));
        for (int i = 0; i < len; ++i) {
            final char c = text.charAt(i);
            if (c < bufflen) {
                buffer.append(buff[c]);
            }
            else {
                buffer.append(c);
            }
        }
        return buffer.toString();
    }
    
    static {
        TEXT = new char[161][];
        ATTR_SQ = new char[161][];
        ATTR_DQ = new char[161][];
        TEXT_XML = new char[64][];
        AMP = "&amp;".toCharArray();
        QUOT = "&quot;".toCharArray();
        APOS = "&#39;".toCharArray();
        LT = "&lt;".toCharArray();
        GT = "&gt;".toCharArray();
        NBSP = "&nbsp;".toCharArray();
        for (int i = 0; i < 64; ++i) {
            final char[][] text_XML = HtmlEncoder.TEXT_XML;
            final int n = i;
            final char[][] text = HtmlEncoder.TEXT;
            final int n2 = i;
            final char[][] attr_SQ = HtmlEncoder.ATTR_SQ;
            final int n3 = i;
            final char[][] attr_DQ = HtmlEncoder.ATTR_DQ;
            final int n4 = i;
            final char[] array = { (char)i };
            attr_SQ[n3] = (attr_DQ[n4] = array);
            text_XML[n] = (text[n2] = array);
        }
        for (int i = 64; i < 161; ++i) {
            final char[][] text2 = HtmlEncoder.TEXT;
            final int n5 = i;
            final char[][] attr_SQ2 = HtmlEncoder.ATTR_SQ;
            final int n6 = i;
            final char[][] attr_DQ2 = HtmlEncoder.ATTR_DQ;
            final int n7 = i;
            final char[] array2 = { (char)i };
            attr_DQ2[n7] = array2;
            text2[n5] = (attr_SQ2[n6] = array2);
        }
        HtmlEncoder.TEXT[38] = HtmlEncoder.AMP;
        HtmlEncoder.TEXT[60] = HtmlEncoder.LT;
        HtmlEncoder.TEXT[62] = HtmlEncoder.GT;
        HtmlEncoder.TEXT[160] = HtmlEncoder.NBSP;
        HtmlEncoder.ATTR_SQ[38] = HtmlEncoder.AMP;
        HtmlEncoder.ATTR_SQ[39] = HtmlEncoder.APOS;
        HtmlEncoder.ATTR_SQ[160] = HtmlEncoder.NBSP;
        HtmlEncoder.ATTR_DQ[38] = HtmlEncoder.AMP;
        HtmlEncoder.ATTR_DQ[34] = HtmlEncoder.QUOT;
        HtmlEncoder.ATTR_DQ[160] = HtmlEncoder.NBSP;
        HtmlEncoder.TEXT_XML[38] = HtmlEncoder.AMP;
        HtmlEncoder.TEXT_XML[34] = HtmlEncoder.QUOT;
        HtmlEncoder.TEXT_XML[39] = HtmlEncoder.APOS;
        HtmlEncoder.TEXT_XML[60] = HtmlEncoder.LT;
        HtmlEncoder.TEXT_XML[62] = HtmlEncoder.GT;
    }
}
