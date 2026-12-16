// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.util;

import java.util.function.Supplier;
import java.util.regex.Pattern;

public class InvalidCharacters
{
    private static final Pattern pattern;
    
    public static String getInvalidCharacters(final String input) {
        final StringBuilder invalidCharacters = new StringBuilder();
        for (final char c : input.toCharArray()) {
            if (!InvalidCharacters.pattern.matcher(String.valueOf(c)).matches()) {
                invalidCharacters.append(c);
            }
        }
        return invalidCharacters.toString();
    }
    
    public static void validate(final String input, final String message) {
        validate(input, () -> message);
    }
    
    public static void validate(final String input) {
        validate(input, () -> String.format("Invalid name. Must be [a-zA-Z0-9._-]: '%s'", input));
    }
    
    public static void validate(final String input, final Supplier<String> message) {
        if (!InvalidCharacters.pattern.matcher(input).matches()) {
            throw new IllegalArgumentException(message.get());
        }
    }
    
    static {
        pattern = Pattern.compile("^[a-zA-Z0-9-_]+$");
    }
}
