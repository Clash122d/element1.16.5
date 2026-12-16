// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

public class CharSequenceUtil
{
    public static boolean equals(final CharSequence charSequence1, final CharSequence charSequence2) {
        final int len = charSequence1.length();
        if (len != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (charSequence1.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equalsToLowercase(final CharSequence charSequence, final CharSequence name) {
        final int len = charSequence.length();
        return len == name.length() && !compare(charSequence, name, len);
    }
    
    public static boolean startsWithLowercase(final CharSequence charSequence, final CharSequence chars) {
        final int length = chars.length();
        return charSequence.length() >= length && !compare(charSequence, chars, length);
    }
    
    private static boolean compare(final CharSequence charSequence, final CharSequence chars, final int length) {
        for (int i = 0; i < length; ++i) {
            char c = charSequence.charAt(i);
            c = CharUtil.toLowerAscii(c);
            if (c != chars.charAt(i)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean equalsIgnoreCase(final CharSequence charSequence1, final CharSequence charSequence2) {
        final int len = charSequence1.length();
        if (len != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            char c1 = charSequence1.charAt(i);
            c1 = CharUtil.toLowerAscii(c1);
            char c2 = charSequence2.charAt(i);
            c2 = CharUtil.toLowerAscii(c2);
            if (c1 != c2) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean equalsOne(final char c, final CharSequence match) {
        for (int i = 0; i < match.length(); ++i) {
            final char aMatch = match.charAt(i);
            if (c == aMatch) {
                return true;
            }
        }
        return false;
    }
    
    public static int findFirstEqual(final CharSequence source, final int index, final CharSequence match) {
        for (int i = index; i < source.length(); ++i) {
            if (equalsOne(source.charAt(i), match)) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findFirstEqual(final char[] source, final int index, final char match) {
        for (int i = index; i < source.length; ++i) {
            if (source[i] == match) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findFirstDiff(final CharSequence source, final int index, final CharSequence match) {
        for (int i = index; i < source.length(); ++i) {
            if (!equalsOne(source.charAt(i), match)) {
                return i;
            }
        }
        return -1;
    }
    
    public static int findFirstDiff(final char[] source, final int index, final char match) {
        for (int i = index; i < source.length; ++i) {
            if (source[i] != match) {
                return i;
            }
        }
        return -1;
    }
}
