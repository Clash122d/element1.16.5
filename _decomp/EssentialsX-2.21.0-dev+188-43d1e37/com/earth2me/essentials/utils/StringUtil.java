// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.utils;

import java.util.List;
import java.util.function.Function;
import java.util.Objects;
import com.google.common.primitives.Chars;
import java.util.UUID;
import java.util.Collection;
import java.util.Locale;
import java.util.regex.Pattern;

public final class StringUtil
{
    private static final Pattern INVALIDFILECHARS;
    private static final Pattern STRICTINVALIDCHARS;
    private static final Pattern INVALIDCHARS;
    
    private StringUtil() {
    }
    
    public static String sanitizeFileName(final String name) {
        return StringUtil.INVALIDFILECHARS.matcher(name.toLowerCase(Locale.ENGLISH)).replaceAll("_");
    }
    
    public static String safeString(final String string) {
        if (string == null) {
            return null;
        }
        return StringUtil.STRICTINVALIDCHARS.matcher(string.toLowerCase(Locale.ENGLISH)).replaceAll("_");
    }
    
    public static String sanitizeString(final String string) {
        return StringUtil.INVALIDCHARS.matcher(string).replaceAll("");
    }
    
    public static String joinList(final Object... list) {
        return joinList(", ", list);
    }
    
    public static String joinList(final String seperator, final Object... list) {
        final StringBuilder buf = new StringBuilder();
        for (final Object each : list) {
            if (buf.length() > 0) {
                buf.append(seperator);
            }
            if (each instanceof Collection) {
                buf.append(joinList(seperator, ((Collection)each).toArray()));
            }
            else {
                try {
                    buf.append(each.toString());
                }
                catch (final Exception e) {
                    buf.append(each.toString());
                }
            }
        }
        return buf.toString();
    }
    
    public static String joinListSkip(final String seperator, final String skip, final Object... list) {
        final StringBuilder buf = new StringBuilder();
        for (final Object each : list) {
            if (!each.toString().equalsIgnoreCase(skip)) {
                if (buf.length() > 0) {
                    buf.append(seperator);
                }
                if (each instanceof Collection) {
                    buf.append(joinListSkip(seperator, skip, ((Collection)each).toArray()));
                }
                else {
                    try {
                        buf.append(each.toString());
                    }
                    catch (final Exception e) {
                        buf.append(each.toString());
                    }
                }
            }
        }
        return buf.toString();
    }
    
    public static UUID toUUID(final String input) {
        try {
            return UUID.fromString(input);
        }
        catch (final IllegalArgumentException ex) {
            return null;
        }
    }
    
    public static String abbreviate(final String input, final int length) {
        if (input == null) {
            return null;
        }
        if (length < 4) {
            throw new IllegalArgumentException("Invalid length " + length);
        }
        if (input.length() <= length) {
            return input;
        }
        return input.substring(0, length - 3) + "...";
    }
    
    public static String stripToNull(final String input) {
        if (input == null) {
            return null;
        }
        final String result = strip(input);
        return result.isEmpty() ? null : result;
    }
    
    public static String strip(final String input) {
        return strip(input, Character::isWhitespace);
    }
    
    public static String strip(final String input, final String stripChars) {
        if (stripChars == null) {
            return strip(input);
        }
        final List list;
        final List<Character> toStrip = list = Chars.asList(stripChars.toCharArray());
        Objects.requireNonNull(list);
        return strip(input, (Function<Character, Boolean>)list::contains);
    }
    
    public static String strip(final String input, final Function<Character, Boolean> shouldStrip) {
        if (input == null) {
            return null;
        }
        int startIndex;
        int endIndex;
        for (startIndex = 0, endIndex = input.length(); startIndex < endIndex; ++startIndex) {
            if (!shouldStrip.apply(input.charAt(startIndex))) {
                break;
            }
        }
        while (endIndex > startIndex && shouldStrip.apply(input.charAt(endIndex - 1))) {
            --endIndex;
        }
        return input.substring(startIndex, endIndex);
    }
    
    static {
        INVALIDFILECHARS = Pattern.compile("[^a-z0-9-]");
        STRICTINVALIDCHARS = Pattern.compile("[^a-z0-9]");
        INVALIDCHARS = Pattern.compile("[^\t\n\r -~\u0085 -\ud7ff\ue000-\ufffc]");
    }
}
