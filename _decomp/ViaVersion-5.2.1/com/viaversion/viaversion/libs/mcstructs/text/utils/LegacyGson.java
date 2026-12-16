// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.utils;

import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import com.viaversion.viaversion.libs.gson.stream.MalformedJsonException;

public class LegacyGson
{
    private static final String MODERN_ALLOWED_ESCAPES = "utbnrf\n'\"\\/";
    private static final String LENIENT_EXCEPTION = "Use JsonReader.setLenient(true) to accept malformed JSON";
    
    public static String fixInvalidEscapes(final String json) {
        final StringBuilder fixedJson = new StringBuilder();
        boolean quote = false;
        char quoteChar = '\0';
        boolean escape = false;
        for (final char c : json.toCharArray()) {
            if (!escape) {
                if (c == '\"' || c == '\'') {
                    if (!quote) {
                        quote = true;
                        quoteChar = c;
                    }
                    else if (quoteChar == c) {
                        quote = false;
                    }
                }
                else if (quote && c == '\\') {
                    escape = true;
                }
            }
            else {
                if ("utbnrf\n'\"\\/".indexOf(c) == -1) {
                    fixedJson.setLength();
                }
                escape = false;
            }
            fixedJson.append(c);
        }
        return fixedJson.toString();
    }
    
    public static void checkStartingType(final String json, final boolean lenient) {
        if (lenient) {
            return;
        }
        final char c = nextNonWhitespace(json);
        if (c == ']' || c == ';' || c == ',' || c == '[' || c == '{') {
            return;
        }
        throw new JsonSyntaxException(new MalformedJsonException("Use JsonReader.setLenient(true) to accept malformed JSON"));
    }
    
    private static char nextNonWhitespace(final String s) {
        final char[] chars = s.toCharArray();
        int i = 0;
        while (i < chars.length) {
            final char c = chars[i++];
            if (c != '\n' && c != ' ' && c != '\r') {
                if (c == '\t') {
                    continue;
                }
                if (c == '/' || c == '#') {
                    throw new JsonSyntaxException(new MalformedJsonException("Use JsonReader.setLenient(true) to accept malformed JSON"));
                }
                return c;
            }
        }
        return '{';
    }
}
