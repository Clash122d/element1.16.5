// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util;

public final class CharSequenceHelper
{
    private CharSequenceHelper() {
    }
    
    public static CharSequence subSequence(final CharSequence sequence, final int start, final int end) {
        if (start == 0 && end == sequence.length()) {
            return sequence;
        }
        if (sequence instanceof SubSequence) {
            return sequence.subSequence(start, end);
        }
        return new SubSequence(sequence, start, end);
    }
    
    public static boolean isEmpty(final CharSequence string) {
        return string == null || string.length() == 0;
    }
    
    public static int lastIndexOf(final CharSequence charSequence, final char c) {
        return lastIndexOf(charSequence, c, 0, charSequence.length() - 1);
    }
    
    public static int lastIndexOf(final CharSequence charSequence, final char c, final int fromIndex, final int endIndex) {
        if (charSequence instanceof String) {
            final int idx = ((String)charSequence).lastIndexOf(c, endIndex);
            if (idx < fromIndex) {
                return -1;
            }
            return idx;
        }
        else {
            if (charSequence instanceof SubSequence) {
                final int idx = ((SubSequence)charSequence).lastIndexOf(c, fromIndex, endIndex);
                return idx;
            }
            return lastIndexOf(charSequence.toString(), c, fromIndex, endIndex);
        }
    }
    
    public static int indexOf(final CharSequence charSequence, final char c) {
        return indexOf(charSequence, c, 0);
    }
    
    public static int indexOf(final CharSequence charSequence, final char c, final int fromIndex) {
        return indexOf(charSequence, c, fromIndex, charSequence.length() - 1);
    }
    
    public static int indexOf(final CharSequence charSequence, final char c, final int fromIndex, final int endIndex) {
        if (charSequence instanceof String) {
            final int idx = ((String)charSequence).indexOf(c, fromIndex);
            if (idx > endIndex) {
                return -1;
            }
            return idx;
        }
        else {
            if (charSequence instanceof SubSequence) {
                final int idx = ((SubSequence)charSequence).indexOf(c, fromIndex, endIndex);
                return idx;
            }
            return indexOf(charSequence.toString(), c, fromIndex, endIndex);
        }
    }
    
    public static int indexOf(final CharSequence charSequence, final String target, final int fromIndex) {
        return indexOf(charSequence, target, fromIndex, charSequence.length() - 1);
    }
    
    public static int indexOf(final CharSequence charSequence, final String target, final int fromIndex, final int endIndex) {
        if (charSequence instanceof String) {
            final int idx = ((String)charSequence).indexOf(target, fromIndex);
            if (idx > endIndex) {
                return -1;
            }
            return idx;
        }
        else {
            if (charSequence instanceof SubSequence) {
                final int idx = ((SubSequence)charSequence).indexOf(target, fromIndex, endIndex);
                return idx;
            }
            return indexOf(charSequence.toString(), target, fromIndex, endIndex);
        }
    }
    
    public static boolean regionMatchesIgnoreCase(final CharSequence lhs, final int lhsStart, final CharSequence rhs, final int rhsStart, final int length) {
        if (lhsStart + length <= lhs.length() && rhsStart + length <= rhs.length()) {
            for (int i = 0; i < length; ++i) {
                final char c1 = lhs.charAt(lhsStart + i);
                final char c2 = rhs.charAt(rhsStart + i);
                if (c1 != c2 && Character.toLowerCase(c1) != Character.toLowerCase(c2)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
