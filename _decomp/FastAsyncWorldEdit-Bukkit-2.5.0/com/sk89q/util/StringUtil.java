// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.util;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Iterator;
import java.util.Collection;

public final class StringUtil
{
    private StringUtil() {
    }
    
    public static String trimLength(final String str, final int len) {
        if (str.length() > len) {
            return str.substring(0, len);
        }
        return str;
    }
    
    public static String joinString(final String[] str, final String delimiter, final int initialIndex) {
        if (str.length == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder(str[initialIndex]);
        for (int i = initialIndex + 1; i < str.length; ++i) {
            buffer.append(delimiter).append(str[i]);
        }
        return buffer.toString();
    }
    
    public static String joinQuotedString(final String[] str, final String delimiter, final int initialIndex, final String quote) {
        if (str.length == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder();
        buffer.append(quote);
        buffer.append(str[initialIndex]);
        buffer.append(quote);
        for (int i = initialIndex + 1; i < str.length; ++i) {
            buffer.append(delimiter).append(quote).append(str[i]).append(quote);
        }
        return buffer.toString();
    }
    
    public static String joinString(final String[] str, final String delimiter) {
        return joinString(str, delimiter, 0);
    }
    
    public static String joinString(final Object[] str, final String delimiter, final int initialIndex) {
        if (str.length == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder(str[initialIndex].toString());
        for (int i = initialIndex + 1; i < str.length; ++i) {
            buffer.append(delimiter).append(str[i]);
        }
        return buffer.toString();
    }
    
    public static String joinString(final int[] str, final String delimiter, final int initialIndex) {
        if (str.length == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder(Integer.toString(str[initialIndex]));
        for (int i = initialIndex + 1; i < str.length; ++i) {
            buffer.append(delimiter).append(str[i]);
        }
        return buffer.toString();
    }
    
    public static String joinString(final Collection<?> str, final String delimiter, final int initialIndex) {
        if (str.isEmpty()) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder();
        int i = 0;
        for (final Object o : str) {
            if (i >= initialIndex) {
                if (i > 0) {
                    buffer.append(delimiter);
                }
                buffer.append(o);
            }
            ++i;
        }
        return buffer.toString();
    }
    
    public static int getLevenshteinDistance(final String s, final String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        final int n = s.length();
        final int m = t.length();
        if (n == 0) {
            return m;
        }
        if (m == 0) {
            return n;
        }
        int[] p = new int[n + 1];
        int[] d = new int[n + 1];
        for (int i = 0; i <= n; ++i) {
            p[i] = i;
        }
        for (int j = 1; j <= m; ++j) {
            final char tj = t.charAt(j - 1);
            d[0] = j;
            for (int i = 1; i <= n; ++i) {
                final int cost = (s.charAt(i - 1) != tj) ? 1 : 0;
                d[i] = Math.min(Math.min(d[i - 1] + 1, p[i] + 1), p[i - 1] + cost);
            }
            final int[] _d = p;
            p = d;
            d = _d;
        }
        return p[n];
    }
    
    public static <T extends Enum<?>> T lookup(final Map<String, T> lookup, final String name, final boolean fuzzy) {
        final String testName = name.replaceAll("[ _]", "").toLowerCase(Locale.ROOT);
        T type = lookup.get(testName);
        if (type != null) {
            return type;
        }
        if (!fuzzy) {
            return null;
        }
        int minDist = -1;
        for (final Map.Entry<String, T> entry : lookup.entrySet()) {
            final String key = entry.getKey();
            if (key.charAt(0) != testName.charAt(0)) {
                continue;
            }
            final int dist = getLevenshteinDistance(key, testName);
            if ((dist >= minDist && minDist != -1) || dist >= 2) {
                continue;
            }
            minDist = dist;
            type = entry.getValue();
        }
        return type;
    }
    
    public static List<String> parseListInQuotes(final String[] input, final char delimiter, final char quoteOpen, final char quoteClose) {
        return parseListInQuotes(input, delimiter, quoteOpen, quoteClose, false);
    }
    
    public static List<String> parseListInQuotes(final String[] input, final char delimiter, final char quoteOpen, final char quoteClose, final boolean appendLeftover) {
        final List<String> parsableBlocks = new ArrayList<String>();
        StringBuilder buffer = new StringBuilder();
        for (final String split : input) {
            if (split.indexOf(quoteOpen) != -1 && split.indexOf(quoteClose) == -1) {
                buffer.append(split).append(delimiter);
            }
            else if (split.indexOf(quoteClose) != -1 && split.indexOf(quoteOpen) == -1) {
                buffer.append(split);
                parsableBlocks.add(buffer.toString());
                buffer = new StringBuilder();
            }
            else if (buffer.length() == 0) {
                parsableBlocks.add(split);
            }
            else {
                buffer.append(split).append(delimiter);
            }
        }
        if (appendLeftover && buffer.length() != 0) {
            parsableBlocks.add(buffer.delete(buffer.length() - 1, buffer.length()).toString());
        }
        return parsableBlocks;
    }
    
    public static List<String> split(final String input, final char delimiter, final char open, final char close) {
        if (input.indexOf(open) == -1 && input.indexOf(close) == -1) {
            return Arrays.asList(input.split(String.valueOf(delimiter), -1));
        }
        int level = 0;
        int begin = 0;
        final List<String> split = new ArrayList<String>();
        for (int i = 0; i < input.length(); ++i) {
            final char c = input.charAt(i);
            if (c == delimiter && level == 0) {
                split.add(input.substring(begin, i));
                begin = i + 1;
            }
            else if (c == open) {
                ++level;
            }
            else if (c == close) {
                --level;
            }
        }
        if (begin <= input.length()) {
            split.add(input.substring(begin));
        }
        return split;
    }
}
