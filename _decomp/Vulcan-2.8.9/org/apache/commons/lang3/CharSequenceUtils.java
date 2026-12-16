// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

public class CharSequenceUtils
{
    private static final int NOT_FOUND = -1;
    static final int TO_STRING_LIMIT = 16;
    
    public static CharSequence subSequence(final CharSequence charSequence, final int n) {
        return (charSequence == null) ? null : charSequence.subSequence(n, charSequence.length());
    }
    
    static int indexOf(final CharSequence charSequence, final int n, int fromIndex) {
        if (charSequence instanceof String) {
            return ((String)charSequence).indexOf(n, fromIndex);
        }
        final int length = charSequence.length();
        if (fromIndex < 0) {
            fromIndex = 0;
        }
        if (n < 65536) {
            for (int i = fromIndex; i < length; ++i) {
                if (charSequence.charAt(i) == n) {
                    return i;
                }
            }
            return -1;
        }
        if (n <= 1114111) {
            final char[] chars = Character.toChars(n);
            for (int j = fromIndex; j < length - 1; ++j) {
                final char char1 = charSequence.charAt(j);
                final char char2 = charSequence.charAt(j + 1);
                if (char1 == chars[0] && char2 == chars[1]) {
                    return j;
                }
            }
        }
        return -1;
    }
    
    static int indexOf(final CharSequence charSequence, final CharSequence charSequence2, final int n) {
        if (charSequence instanceof String) {
            return ((String)charSequence).indexOf(charSequence2.toString(), n);
        }
        if (charSequence instanceof StringBuilder) {
            return ((StringBuilder)charSequence).indexOf(charSequence2.toString(), n);
        }
        if (charSequence instanceof StringBuffer) {
            return ((StringBuffer)charSequence).indexOf(charSequence2.toString(), n);
        }
        return charSequence.toString().indexOf(charSequence2.toString(), n);
    }
    
    static int lastIndexOf(final CharSequence charSequence, final int n, int fromIndex) {
        if (charSequence instanceof String) {
            return ((String)charSequence).lastIndexOf(n, fromIndex);
        }
        final int length = charSequence.length();
        if (fromIndex < 0) {
            return -1;
        }
        if (fromIndex >= length) {
            fromIndex = length - 1;
        }
        if (n < 65536) {
            for (int i = fromIndex; i >= 0; --i) {
                if (charSequence.charAt(i) == n) {
                    return i;
                }
            }
            return -1;
        }
        if (n <= 1114111) {
            final char[] chars = Character.toChars(n);
            if (fromIndex == length - 1) {
                return -1;
            }
            for (int j = fromIndex; j >= 0; --j) {
                final char char1 = charSequence.charAt(j);
                final char char2 = charSequence.charAt(j + 1);
                if (chars[0] == char1 && chars[1] == char2) {
                    return j;
                }
            }
        }
        return -1;
    }
    
    static int lastIndexOf(final CharSequence charSequence, final CharSequence charSequence2, int n) {
        if (charSequence2 == null || charSequence == null) {
            return -1;
        }
        if (charSequence2 instanceof String) {
            if (charSequence instanceof String) {
                return ((String)charSequence).lastIndexOf((String)charSequence2, n);
            }
            if (charSequence instanceof StringBuilder) {
                return ((StringBuilder)charSequence).lastIndexOf((String)charSequence2, n);
            }
            if (charSequence instanceof StringBuffer) {
                return ((StringBuffer)charSequence).lastIndexOf((String)charSequence2, n);
            }
        }
        final int length = charSequence.length();
        final int length2 = charSequence2.length();
        if (n > length) {
            n = length;
        }
        if (n < 0 || length2 < 0 || length2 > length) {
            return -1;
        }
        if (length2 == 0) {
            return n;
        }
        if (length2 <= 16) {
            if (charSequence instanceof String) {
                return ((String)charSequence).lastIndexOf(charSequence2.toString(), n);
            }
            if (charSequence instanceof StringBuilder) {
                return ((StringBuilder)charSequence).lastIndexOf(charSequence2.toString(), n);
            }
            if (charSequence instanceof StringBuffer) {
                return ((StringBuffer)charSequence).lastIndexOf(charSequence2.toString(), n);
            }
        }
        if (n + length2 > length) {
            n = length - length2;
        }
        final char char1 = charSequence2.charAt(0);
        int n2 = n;
        while (true) {
            if (charSequence.charAt(n2) != char1) {
                if (--n2 < 0) {
                    return -1;
                }
                continue;
            }
            else {
                if (checkLaterThan1(charSequence, charSequence2, length2, n2)) {
                    return n2;
                }
                if (--n2 < 0) {
                    return -1;
                }
                continue;
            }
        }
    }
    
    private static boolean checkLaterThan1(final CharSequence charSequence, final CharSequence charSequence2, final int n, final int n2) {
        for (int i = 1, n3 = n - 1; i <= n3; ++i, --n3) {
            if (charSequence.charAt(n2 + i) != charSequence2.charAt(i) || charSequence.charAt(n2 + n3) != charSequence2.charAt(n3)) {
                return false;
            }
        }
        return true;
    }
    
    public static char[] toCharArray(final CharSequence charSequence) {
        final int length = StringUtils.length(charSequence);
        if (length == 0) {
            return ArrayUtils.EMPTY_CHAR_ARRAY;
        }
        if (charSequence instanceof String) {
            return ((String)charSequence).toCharArray();
        }
        final char[] array = new char[length];
        for (int i = 0; i < length; ++i) {
            array[i] = charSequence.charAt(i);
        }
        return array;
    }
    
    static boolean regionMatches(final CharSequence charSequence, final boolean ignoreCase, final int toffset, final CharSequence charSequence2, final int ooffset, final int len) {
        if (charSequence instanceof String && charSequence2 instanceof String) {
            return ((String)charSequence).regionMatches(ignoreCase, toffset, (String)charSequence2, ooffset, len);
        }
        int n = toffset;
        int n2 = ooffset;
        int n3 = len;
        final int n4 = charSequence.length() - toffset;
        final int n5 = charSequence2.length() - ooffset;
        if (toffset < 0 || ooffset < 0 || len < 0) {
            return false;
        }
        if (n4 < len || n5 < len) {
            return false;
        }
        while (n3-- > 0) {
            final char char1 = charSequence.charAt(n++);
            final char char2 = charSequence2.charAt(n2++);
            if (char1 == char2) {
                continue;
            }
            if (!ignoreCase) {
                return false;
            }
            final char upperCase = Character.toUpperCase(char1);
            final char upperCase2 = Character.toUpperCase(char2);
            if (upperCase != upperCase2 && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }
}
