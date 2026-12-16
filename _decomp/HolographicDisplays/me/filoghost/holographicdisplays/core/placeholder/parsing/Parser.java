// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.placeholder.parsing;

import java.util.List;
import java.util.ArrayList;
import me.filoghost.holographicdisplays.core.placeholder.PlaceholderOccurrence;
import org.jetbrains.annotations.NotNull;

class Parser
{
    private static final char PLACEHOLDER_START_CHAR = '{';
    private static final char PLACEHOLDER_END_CHAR = '}';
    private static final char ESCAPE_CHAR = '\\';
    
    @NotNull
    static StringWithPlaceholders parse(@NotNull final String string, final boolean keepEscapes) {
        List<Part> parts = null;
        int placeholderStartIndex = -1;
        int lastAppendIndex = 0;
        for (int currentIndex = 0; currentIndex < string.length(); ++currentIndex) {
            final char currentChar = string.charAt(currentIndex);
            if (currentChar == '\\' && currentIndex < string.length() - 1) {
                final char nextChar = string.charAt(currentIndex + 1);
                if (isSpecialCharacter(nextChar)) {
                    ++currentIndex;
                    continue;
                }
            }
            if (placeholderStartIndex >= 0) {
                if (currentChar == '}') {
                    final int endIndex = currentIndex + 1;
                    final String unparsedString = substring(string, placeholderStartIndex, endIndex, keepEscapes);
                    final String contentString = unparsedString.substring(1, unparsedString.length() - 1);
                    final PlaceholderOccurrence content = PlaceholderOccurrence.parse(contentString);
                    if (parts == null) {
                        parts = new ArrayList<Part>();
                    }
                    if (placeholderStartIndex != lastAppendIndex) {
                        parts.add(new StringPart(substring(string, lastAppendIndex, placeholderStartIndex, keepEscapes)));
                    }
                    parts.add(new PlaceholderPart(content, unparsedString));
                    lastAppendIndex = endIndex;
                    placeholderStartIndex = -1;
                }
                else if (currentChar == '{') {
                    placeholderStartIndex = currentIndex;
                }
            }
            else if (currentChar == '{') {
                placeholderStartIndex = currentIndex;
            }
        }
        if (lastAppendIndex != string.length() && parts != null) {
            parts.add(new StringPart(substring(string, lastAppendIndex, string.length(), keepEscapes)));
        }
        return new StringWithPlaceholders(keepEscapes ? string : removeEscapes(string), parts);
    }
    
    private static String substring(final String string, final int startIndex, final int endIndex, final boolean keepEscapes) {
        final String substring = string.substring(startIndex, endIndex);
        if (keepEscapes) {
            return substring;
        }
        return removeEscapes(substring);
    }
    
    private static String removeEscapes(final String string) {
        StringBuilder output = null;
        for (int currentIndex = 0; currentIndex < string.length(); ++currentIndex) {
            final char currentChar = string.charAt(currentIndex);
            if (currentChar == '\\' && currentIndex < string.length() - 1) {
                final char nextChar = string.charAt(currentIndex + 1);
                if (isSpecialCharacter(nextChar)) {
                    if (output == null) {
                        output = new StringBuilder(string.length());
                        output.append(string, 0, currentIndex);
                    }
                    output.append(nextChar);
                    ++currentIndex;
                    continue;
                }
            }
            if (output != null) {
                output.append(currentChar);
            }
        }
        if (output != null) {
            return output.toString();
        }
        return string;
    }
    
    public static String addEscapes(final String string) {
        final StringBuilder output = new StringBuilder(string.length() + 16);
        for (int i = 0; i < string.length(); ++i) {
            final char currentChar = string.charAt(i);
            if (isSpecialCharacter(currentChar)) {
                output.append('\\');
            }
            output.append(currentChar);
        }
        return output.toString();
    }
    
    private static boolean isSpecialCharacter(final char currentChar) {
        return currentChar == '\\' || currentChar == '{' || currentChar == '}';
    }
}
