// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util;

import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.Properties;

public final class PropertiesUtils
{
    private PropertiesUtils() {
    }
    
    public static Properties loadPropertiesFromString(final String propertiesData) throws IOException {
        final Properties properties = new Properties();
        final BufferedReader in = new BufferedReader(new StringReader(propertiesData));
        while (true) {
            String line = in.readLine();
            if (line == null) {
                break;
            }
            line = StringUtils.trimLeadingWhitespace(line);
            if (line.length() <= 0) {
                continue;
            }
            final char firstChar = line.charAt(0);
            if (firstChar == '#' || firstChar == '!') {
                continue;
            }
            while (endsWithContinuationMarker(line)) {
                final String nextLine = in.readLine();
                line = line.substring(0, line.length() - 1);
                if (nextLine != null) {
                    line += StringUtils.trimLeadingWhitespace(nextLine);
                }
            }
            int separatorIndex = line.indexOf("=");
            if (separatorIndex == -1) {
                separatorIndex = line.indexOf(":");
            }
            String key = (separatorIndex != -1) ? line.substring(0, separatorIndex) : line;
            String value = (separatorIndex != -1) ? line.substring(separatorIndex + 1) : "";
            key = StringUtils.trimTrailingWhitespace(key);
            value = StringUtils.trimLeadingWhitespace(value);
            properties.put(unescape(key), unescape(value));
        }
        return properties;
    }
    
    private static boolean endsWithContinuationMarker(final String line) {
        boolean evenSlashCount = true;
        for (int index = line.length() - 1; index >= 0 && line.charAt(index) == '\\'; --index) {
            evenSlashCount = !evenSlashCount;
        }
        return !evenSlashCount;
    }
    
    private static String unescape(final String str) {
        final StringBuilder outBuffer = new StringBuilder(str.length());
        int index = 0;
        while (index < str.length()) {
            char c = str.charAt(index++);
            if (c == '\\') {
                c = str.charAt(index++);
                if (c == 't') {
                    c = '\t';
                }
                else if (c == 'r') {
                    c = '\r';
                }
                else if (c == 'n') {
                    c = '\n';
                }
                else if (c == 'f') {
                    c = '\f';
                }
            }
            outBuffer.append(c);
        }
        return outBuffer.toString();
    }
    
    public static int getIntProperty(final Properties properties, final String key, final int defaultValue) {
        final String value = properties.getProperty(key);
        if (StringUtils.hasText(value)) {
            try {
                return Integer.parseInt(value);
            }
            catch (final NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }
}
