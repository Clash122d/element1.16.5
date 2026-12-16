// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.util;

import java.util.StringJoiner;

public class StringUtils
{
    private StringUtils() {
    }
    
    public static String combine(final String[] strings, final String delimiter, int startIndex) {
        final StringJoiner stringJoiner = new StringJoiner(delimiter);
        while (startIndex < strings.length) {
            stringJoiner.add(strings[startIndex]);
            ++startIndex;
        }
        return stringJoiner.toString();
    }
    
    public static String combine(final String[] strings, final String delimiter) {
        return combine(strings, delimiter, 0);
    }
    
    public static String combine(final String[] strings) {
        return combine(strings, " ");
    }
}
