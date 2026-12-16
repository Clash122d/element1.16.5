// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import org.bukkit.ChatColor;
import org.jetbrains.annotations.Nullable;

public final class Colors
{
    public static final char ALT_COLOR_CHAR = '&';
    private static final CharArray ALT_COLOR_CODES;
    private static final CharArray ALT_HEX_CODES;
    private static final int ALT_HEX_COLOR_LENGTH = 6;
    private static final CharArray STANDARD_COLOR_CODES;
    private static final CharArray STANDARD_HEX_CODES;
    private static final int STANDARD_HEX_COLOR_LENGTH = 12;
    
    public static String colorize(@Nullable final String string) {
        if (Strings.isEmpty(string) || string.indexOf(38) < 0) {
            return string;
        }
        final StringBuilder result = new StringBuilder(string.length());
        int i = 0;
        while (i < string.length()) {
            final char currentChar = string.charAt(i);
            if (currentChar == '&' && i + 1 < string.length()) {
                final char nextChar = string.charAt(i + 1);
                if (nextChar == '#' && FeatureSupport.HEX_CHAT_COLORS && isAltHexColor(string, i + 2)) {
                    result.append('§');
                    result.append('x');
                    translateAltHexColor(string, i + 2, result);
                    i += 8;
                    continue;
                }
                if (Colors.ALT_COLOR_CODES.contains(nextChar)) {
                    result.append('§');
                    result.append(Character.toLowerCase(nextChar));
                    i += 2;
                    continue;
                }
            }
            result.append(currentChar);
            ++i;
        }
        return result.toString();
    }
    
    private static boolean isAltHexColor(final String string, final int beginIndex) {
        if (string.length() - beginIndex < 6) {
            return false;
        }
        for (int i = 0; i < 6; ++i) {
            final char hexCode = string.charAt(beginIndex + i);
            if (!Colors.ALT_HEX_CODES.contains(hexCode)) {
                return false;
            }
        }
        return true;
    }
    
    private static void translateAltHexColor(final String string, final int beginIndex, final StringBuilder output) {
        for (int i = 0; i < 6; ++i) {
            final char hexCode = string.charAt(beginIndex + i);
            output.append('§');
            output.append(Character.toLowerCase(hexCode));
        }
    }
    
    public static String uncolorize(@Nullable final String string) {
        if (Strings.isEmpty(string) || string.indexOf(167) < 0) {
            return string;
        }
        final StringBuilder result = new StringBuilder(string.length());
        int i = 0;
        while (i < string.length()) {
            final char currentChar = string.charAt(i);
            if (currentChar == '§' && i + 1 < string.length()) {
                final char nextChar = string.charAt(i + 1);
                if (nextChar == 'x' && FeatureSupport.HEX_CHAT_COLORS && isStandardHexColor(string, i + 2)) {
                    result.append('&');
                    result.append('#');
                    untranslateStandardHexColor(string, i + 2, result);
                    i += 14;
                    continue;
                }
                if (Colors.STANDARD_COLOR_CODES.contains(nextChar)) {
                    result.append('&');
                    result.append(nextChar);
                    i += 2;
                    continue;
                }
            }
            result.append(currentChar);
            ++i;
        }
        return result.toString();
    }
    
    private static boolean isStandardHexColor(final String string, final int startIndex) {
        if (string.length() - startIndex < 12) {
            return false;
        }
        for (int i = 0; i < 12; i += 2) {
            final char colorChar = string.charAt(startIndex + i);
            final char hexCode = string.charAt(startIndex + i + 1);
            if (colorChar != '§' || !Colors.STANDARD_HEX_CODES.contains(hexCode)) {
                return false;
            }
        }
        return true;
    }
    
    private static void untranslateStandardHexColor(final String string, final int beginIndex, final StringBuilder output) {
        for (int i = 0; i < 12; i += 2) {
            output.append(string.charAt(beginIndex + i + 1));
        }
    }
    
    public static String trimTransparentWhitespace(@Nullable final String string) {
        if (Strings.isEmpty(string)) {
            return string;
        }
        int firstVisibleChar = -1;
        int lastVisibleChar = -1;
        final int length = string.length();
        boolean whitespaceVisible = false;
        for (int i = 0; i < length; ++i) {
            final char currentChar = string.charAt(i);
            if (currentChar != ' ' || whitespaceVisible) {
                if (currentChar == '§') {
                    if (i < length - 1) {
                        final ChatColor chatColor = ChatColor.getByChar(string.charAt(i + 1));
                        if (chatColor != null) {
                            if (chatColor == ChatColor.STRIKETHROUGH || chatColor == ChatColor.UNDERLINE) {
                                whitespaceVisible = true;
                            }
                            else if (chatColor == ChatColor.RESET || chatColor.isColor()) {
                                whitespaceVisible = false;
                            }
                        }
                        ++i;
                    }
                }
                else {
                    if (firstVisibleChar == -1) {
                        firstVisibleChar = i;
                    }
                    lastVisibleChar = i + 1;
                }
            }
        }
        if (firstVisibleChar == -1) {
            return string.replace(" ", "");
        }
        String result = string.substring(firstVisibleChar, lastVisibleChar);
        if (firstVisibleChar > 0) {
            final String leftPart = string.substring(0, firstVisibleChar).replace(" ", "");
            if (!leftPart.isEmpty()) {
                result = leftPart + result;
            }
        }
        if (lastVisibleChar < string.length()) {
            final String rightPart = string.substring(lastVisibleChar).replace(" ", "");
            if (!rightPart.isEmpty()) {
                result += rightPart;
            }
        }
        return result;
    }
    
    public static String optimize(@Nullable final String string) {
        if (Strings.isEmpty(string) || string.indexOf(167) < 0) {
            return string;
        }
        final int length = string.length();
        final StringBuilder result = new StringBuilder(length);
        final StringBuilder previousColors = new StringBuilder();
        final StringBuilder newColors = new StringBuilder();
        int i = 0;
        while (i < length) {
            final char currentChar = string.charAt(i);
            if (currentChar == '§' && i < length - 1) {
                newColors.append(currentChar);
                newColors.append(string.charAt(i + 1));
                i += 2;
            }
            else {
                if (newColors.length() > 0) {
                    if (!contentEquals(newColors, previousColors)) {
                        result.append((CharSequence)newColors);
                    }
                    previousColors.setLength();
                    previousColors.append((CharSequence)newColors);
                    newColors.setLength();
                }
                result.append(currentChar);
                ++i;
            }
        }
        if (newColors.length() > 0) {
            result.append((CharSequence)newColors);
        }
        return result.toString();
    }
    
    private static boolean contentEquals(final StringBuilder stringBuilder1, final StringBuilder stringBuilder2) {
        if (stringBuilder1.length() != stringBuilder2.length()) {
            return false;
        }
        for (int i = 0; i < stringBuilder1.length(); ++i) {
            if (stringBuilder1.charAt() != stringBuilder2.charAt()) {
                return false;
            }
        }
        return true;
    }
    
    static {
        ALT_COLOR_CODES = new CharArray("0123456789AaBbCcDdEeFfKkLlMmNnOoRr");
        ALT_HEX_CODES = new CharArray("0123456789AaBbCcDdEeFf");
        STANDARD_COLOR_CODES = new CharArray("0123456789abcdefklmnor");
        STANDARD_HEX_CODES = new CharArray("0123456789abcdef");
    }
    
    private static class CharArray
    {
        private final char[] chars;
        
        CharArray(final String chars) {
            this.chars = chars.toCharArray();
        }
        
        boolean contains(final char c) {
            for (final char element : this.chars) {
                if (c == element) {
                    return true;
                }
            }
            return false;
        }
    }
}
