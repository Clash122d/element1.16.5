// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.utils;

import java.util.function.Function;
import java.util.Arrays;
import java.util.regex.Pattern;

public final class StringUtils
{
    public static final String BLANK_LINE = "\n\n";
    public static final Pattern NEW_LINE;
    public static final Pattern INDENTATION;
    public static final Pattern LIST_INDEX;
    public static final char ESCAPE_CHAR = '\\';
    private static String SEPARATOR;
    private static String ESCAPE_SEPARATOR;
    
    public static String[] splitNewLines(final String s, final int limit) {
        return StringUtils.NEW_LINE.split(s, limit);
    }
    
    public static String[] lines(final String content, final boolean stripTrailingNewLines) {
        return splitNewLines(content, stripTrailingNewLines ? 0 : -1);
    }
    
    public static String[] lines(final String content) {
        return lines(content, true);
    }
    
    public static String indentation(final int n) {
        return padding(n, ' ');
    }
    
    public static String padding(final int n, final char pad) {
        if (n <= 0) {
            return "";
        }
        final char[] padding = new char[n];
        for (int i = 0; i < n; ++i) {
            padding[i] = pad;
        }
        return new String(padding);
    }
    
    public static String stripIndentation(final String s) {
        if (s == null) {
            return null;
        }
        return StringUtils.INDENTATION.matcher(s).replaceAll("");
    }
    
    public static String stripPrefix(final String s, final String prefix) {
        return stripPrefix(s, prefix, null);
    }
    
    public static String stripPrefix(final String s, final String prefix, final String defaultPrefix) {
        if (s == null) {
            return null;
        }
        int skip = 0;
        if (prefix != null && s.startsWith(prefix)) {
            skip = prefix.length();
        }
        else if (defaultPrefix != null && s.startsWith(defaultPrefix)) {
            skip = defaultPrefix.length();
        }
        return s.substring(skip);
    }
    
    public static String afterNewLine(final String s) {
        if (s == null) {
            return null;
        }
        final int nl = s.indexOf(10);
        return (nl >= 0) ? s.substring(nl + 1) : "";
    }
    
    public static String[] splitTrailingNewLines(final String s) {
        if (s == null) {
            return null;
        }
        final String[] parts = new String[2];
        int i;
        for (i = s.length() - 1; i >= 0 && s.charAt(i) == '\n'; --i) {}
        parts[0] = ((i >= 0) ? s.substring(0, i + 1) : "");
        parts[1] = s.substring(i + 1);
        return parts;
    }
    
    public static int lastSeparatorIndex(final String path, final char sep, int fromIndex) {
        if (fromIndex < 0) {
            fromIndex = 0;
        }
        boolean escape = false;
        final int len = path.length();
        int idx = -1;
        for (int i = fromIndex; i < len; ++i) {
            final char c = path.charAt(i);
            if (c == '\\') {
                escape = !escape;
            }
            else {
                if (c == sep && !escape) {
                    idx = i;
                }
                escape = false;
            }
        }
        return idx;
    }
    
    public static int lastSeparatorIndex(final String path, final char sep) {
        return lastSeparatorIndex(path, sep, 0);
    }
    
    public static int firstSeparatorIndex(final String path, final char sep, int fromIndex) {
        if (fromIndex < 0) {
            fromIndex = 0;
        }
        boolean escape = false;
        for (int len = path.length(), i = fromIndex; i < len; ++i) {
            final char c = path.charAt(i);
            if (c == '\\') {
                escape = !escape;
            }
            else {
                if (c == sep && !escape) {
                    return i;
                }
                escape = false;
            }
        }
        return -1;
    }
    
    public static int firstSeparatorIndex(final String path, final char sep) {
        return firstSeparatorIndex(path, sep, 0);
    }
    
    public static boolean allLinesArePrefixed(final String comment, final String prefix) {
        return Arrays.stream(lines(comment, false)).allMatch(line -> line.trim().startsWith(prefix));
    }
    
    public static boolean allLinesArePrefixedOrBlank(final String comment, final String prefix) {
        return Arrays.stream(lines(comment)).map((Function<? super String, ?>)String::trim).allMatch(line -> line.isEmpty() || line.startsWith(prefix));
    }
    
    public static String quoteNewLines(final String s) {
        return StringUtils.NEW_LINE.matcher(s).replaceAll("\\\\n");
    }
    
    public static String stripCarriage(final String s) {
        return (s != null) ? s.replace("\r", "") : null;
    }
    
    public static String wrap(final String value) {
        return (value == null) ? "" : ('\'' + value + '\'');
    }
    
    public static void setSeparator(final char separator) {
        StringUtils.SEPARATOR = String.valueOf(separator);
        StringUtils.ESCAPE_SEPARATOR = '\\' + StringUtils.SEPARATOR;
    }
    
    public static String escape(final String s) {
        return (s != null) ? s.replace(StringUtils.SEPARATOR, StringUtils.ESCAPE_SEPARATOR) : null;
    }
    
    static {
        NEW_LINE = Pattern.compile("\\R");
        INDENTATION = Pattern.compile("^[^\\S\n]+", 8);
        LIST_INDEX = Pattern.compile("^(.*)\\[(-?\\d+)]$", 32);
        StringUtils.SEPARATOR = ".";
        StringUtils.ESCAPE_SEPARATOR = '\\' + StringUtils.SEPARATOR;
    }
}
