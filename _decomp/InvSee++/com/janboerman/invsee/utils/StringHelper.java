// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.StringJoiner;

public class StringHelper
{
    private StringHelper() {
    }
    
    public static boolean startsWithIgnoreCase(final String string, final String prefix) {
        return string.regionMatches(true, 0, prefix, 0, prefix.length());
    }
    
    public static String joinArray(final String delimiter, final int fromIndex, final String[] source) {
        assert fromIndex >= 0 : "fromIndex must be non-negative, got: " + fromIndex;
        final StringJoiner stringJoiner = new StringJoiner(delimiter);
        for (int i = fromIndex; i < source.length; ++i) {
            stringJoiner.add(source[i]);
        }
        return stringJoiner.toString();
    }
}
