// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.util;

import java.io.IOException;
import java.io.Closeable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Map;

public final class Util
{
    private Util() {
    }
    
    public static boolean equals(final Object a, final Object b) {
        return a == b || (a != null && a.equals(b));
    }
    
    public static boolean isNullOrEmpty(final String string) {
        return string == null || string.length() == 0;
    }
    
    private static Map<String, String> parseCsv(final String inputString, final String typeName) {
        if (isNullOrEmpty(inputString)) {
            return Collections.emptyMap();
        }
        final String[] entries = inputString.split(",");
        final Map<String, String> map = new LinkedHashMap<String, String>();
        for (final String entry : entries) {
            final String[] split = entry.split(":");
            if (split.length != 2) {
                throw new IllegalArgumentException("Invalid " + typeName + " entry: " + entry);
            }
            map.put(split[0], split[1]);
        }
        return map;
    }
    
    public static Map<String, String> parseTags(final String tagsString) {
        return parseCsv(tagsString, "tags");
    }
    
    public static Map<String, String> parseExtra(final String extrasString) {
        return parseCsv(extrasString, "extras");
    }
    
    @Deprecated
    public static Set<String> parseExtraTags(final String extraTagsString) {
        return parseMdcTags(extraTagsString);
    }
    
    public static Set<String> parseMdcTags(final String mdcTagsString) {
        if (isNullOrEmpty(mdcTagsString)) {
            return Collections.emptySet();
        }
        return new HashSet<String>(Arrays.asList(mdcTagsString.split(",")));
    }
    
    public static Integer parseInteger(final String value, final Integer defaultValue) {
        if (isNullOrEmpty(value)) {
            return defaultValue;
        }
        return Integer.parseInt(value);
    }
    
    public static Long parseLong(final String value, final Long defaultValue) {
        if (isNullOrEmpty(value)) {
            return defaultValue;
        }
        return Long.parseLong(value);
    }
    
    public static Double parseDouble(final String value, final Double defaultValue) {
        if (isNullOrEmpty(value)) {
            return defaultValue;
        }
        return Double.parseDouble(value);
    }
    
    public static String trimString(final String string, final int maxMessageLength) {
        if (string == null) {
            return null;
        }
        if (string.length() > maxMessageLength) {
            return string.substring(0, maxMessageLength - 3) + "...";
        }
        return string;
    }
    
    public static boolean safelyRemoveShutdownHook(final Thread shutDownHook) {
        try {
            return Runtime.getRuntime().removeShutdownHook(shutDownHook);
        }
        catch (final IllegalStateException e) {
            if (e.getMessage().equals("Shutdown in progress")) {
                return false;
            }
            throw e;
        }
    }
    
    public static void closeQuietly(final Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            }
            catch (final IOException | RuntimeException ex) {}
        }
    }
}
