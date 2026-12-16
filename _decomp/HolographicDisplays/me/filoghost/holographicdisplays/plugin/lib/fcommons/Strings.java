// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Strings
{
    public static boolean isEmpty(@Nullable final String string) {
        return string == null || string.isEmpty();
    }
    
    public static String truncate(@Nullable final String string, final int maxLength) {
        if (string != null && string.length() > maxLength) {
            return string.substring(0, maxLength);
        }
        return string;
    }
    
    public static String[] trim(@NotNull final String... strings) {
        final String[] output = new String[strings.length];
        for (int i = 0; i < strings.length; ++i) {
            output[i] = strings[i].trim();
        }
        return output;
    }
    
    public static String[] split(@NotNull final String string, @NotNull final String delimiter) {
        return split(string, delimiter, 0);
    }
    
    public static String[] split(@NotNull final String string, @NotNull final String delimiter, final int limit) {
        Preconditions.notNull(string, "string");
        Preconditions.notEmpty(delimiter, "delimiter");
        Preconditions.checkArgument(limit >= 0, "limit cannot be negative");
        if (string.isEmpty() || limit == 1) {
            return new String[] { string };
        }
        final int firstIndex = string.indexOf(delimiter);
        if (firstIndex == -1) {
            return new String[] { string };
        }
        List<String> parts = null;
        int fromIndex;
        int matchIndex;
        for (fromIndex = 0; (matchIndex = string.indexOf(delimiter, fromIndex)) != -1; fromIndex = matchIndex + delimiter.length()) {
            if (parts == null) {
                parts = new ArrayList<String>();
            }
            if (limit > 0 && parts.size() >= limit - 1) {
                break;
            }
            parts.add(string.substring(fromIndex, matchIndex));
        }
        if (parts == null || parts.isEmpty()) {
            return new String[] { string };
        }
        parts.add(string.substring(fromIndex));
        return parts.toArray(new String[0]);
    }
    
    public static String[] splitAndTrim(@NotNull final String string, @NotNull final String delimiter) {
        return splitAndTrim(string, delimiter, 0);
    }
    
    public static String[] splitAndTrim(@NotNull final String string, @NotNull final String delimiter, final int limit) {
        final String[] parts = split(string, delimiter, limit);
        for (int i = 0; i < parts.length; ++i) {
            parts[i] = parts[i].trim();
        }
        return parts;
    }
    
    public static String joinFrom(@NotNull final String separator, final String[] elements, final int fromIndex) {
        return joinRange(separator, elements, fromIndex, elements.length);
    }
    
    public static String joinRange(@NotNull final String separator, final String[] elements, final int fromIndex, final int toIndex) {
        Preconditions.notNull(separator, "separator");
        Preconditions.notNull(elements, "elements");
        Preconditions.checkArgument(fromIndex <= toIndex, "fromIndex (" + fromIndex + ") cannot be greater than toIndex (" + toIndex + ")");
        if (fromIndex < 0) {
            throw new ArrayIndexOutOfBoundsException("fromIndex (" + fromIndex + ") cannot be negative");
        }
        if (toIndex > elements.length) {
            throw new ArrayIndexOutOfBoundsException("toIndex (" + toIndex + ") cannot be greater than array length (" + elements.length + ")");
        }
        final StringBuilder output = new StringBuilder();
        for (int i = fromIndex; i < toIndex; ++i) {
            if (output.length() != 0) {
                output.append(separator);
            }
            output.append(elements[i]);
        }
        return output.toString();
    }
    
    public static String stripChars(@Nullable final String string, final char... charsToRemove) {
        if (isEmpty(string) || charsToRemove.length == 0) {
            return string;
        }
        final StringBuilder output = new StringBuilder(string.length());
        for (int i = 0; i < string.length(); ++i) {
            final char c = string.charAt(i);
            if (!arrayContains(charsToRemove, c)) {
                output.append(c);
            }
        }
        return output.toString();
    }
    
    private static boolean arrayContains(final char[] array, final char valueToFind) {
        for (final char c : array) {
            if (c == valueToFind) {
                return true;
            }
        }
        return false;
    }
    
    public static String capitalizeFully(@Nullable String string) {
        if (isEmpty(string)) {
            return string;
        }
        string = string.toLowerCase();
        final int length = string.length();
        final StringBuilder output = new StringBuilder(length);
        boolean capitalizeNext = true;
        for (int i = 0; i < length; ++i) {
            final char c = string.charAt(i);
            if (Character.isWhitespace(c)) {
                output.append(c);
                capitalizeNext = true;
            }
            else if (capitalizeNext) {
                output.append(Character.toTitleCase(c));
                capitalizeNext = false;
            }
            else {
                output.append(c);
            }
        }
        return output.toString();
    }
    
    public static String capitalizeFirst(@Nullable final String string) {
        if (isEmpty(string)) {
            return string;
        }
        return Character.toTitleCase(string.charAt(0)) + string.substring(1);
    }
    
    public static boolean isWhitespace(@Nullable final String string) {
        if (isEmpty(string)) {
            return true;
        }
        for (int i = 0; i < string.length(); ++i) {
            if (!Character.isWhitespace(string.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean hasSentenceEnding(@Nullable final String string) {
        if (isEmpty(string)) {
            return false;
        }
        final char lastChar = string.charAt(string.length() - 1);
        return lastChar == '.' || lastChar == '?' || lastChar == '!';
    }
    
    public static boolean containsIgnoreCase(@NotNull final String[] array, @NotNull final String target) {
        for (final String element : array) {
            if (target.equalsIgnoreCase(element)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean containsIgnoreCase(@NotNull final Collection<String> collection, @NotNull final String target) {
        for (final String element : collection) {
            if (target.equalsIgnoreCase(element)) {
                return true;
            }
        }
        return false;
    }
}
