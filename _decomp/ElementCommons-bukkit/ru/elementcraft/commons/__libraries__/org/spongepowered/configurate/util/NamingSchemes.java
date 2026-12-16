// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum NamingSchemes implements NamingScheme
{
    PASSTHROUGH {
        @Override
        public String coerce(final String input) {
            return input;
        }
    }, 
    CAMEL_CASE {
        @Override
        public String coerce(final String input) {
            final Matcher match = NamingSchemes.DASH_UNDERSCORE.matcher(input);
            if (!match.find()) {
                return input;
            }
            final StringBuffer ret = new StringBuffer(input.length());
            do {
                match.appendReplacement(ret, "");
                ret.appendCodePoint(input.codePointAt(match.start()));
                ret.appendCodePoint(Character.toUpperCase(input.codePointBefore(match.end())));
            } while (match.find());
            match.appendTail(ret);
            return ret.toString();
        }
    }, 
    SNAKE_CASE {
        @Override
        public String coerce(final String input) {
            return enforceLowerCaseSeparatorChar(input, '_', '-');
        }
    }, 
    LOWER_CASE_DASHED {
        @Override
        public String coerce(final String input) {
            return enforceLowerCaseSeparatorChar(input, '-', '_');
        }
    };
    
    private static final Pattern DASH_UNDERSCORE;
    private static final char UNDERSCORE = '_';
    private static final char DASH = '-';
    
    private static String enforceLowerCaseSeparatorChar(final String input, final char preferredDelimiter, final char convertDelimiter) {
        final StringBuilder build = new StringBuilder(input);
        for (int i = 0; i < build.length(); ++i) {
            final int ch = build.codePointAt();
            if (ch == convertDelimiter) {
                if (i != 0 && i != build.length() - 1) {
                    build.setCharAt();
                }
            }
            else if (Character.isUpperCase(ch)) {
                build.insert(i++, preferredDelimiter);
                final int lower = Character.toLowerCase(ch);
                if (Character.isBmpCodePoint(lower)) {
                    build.setCharAt();
                }
                else {
                    build.setCharAt();
                    build.setCharAt();
                }
            }
        }
        return build.toString();
    }
    
    static {
        DASH_UNDERSCORE = Pattern.compile(".[-_].");
    }
}
