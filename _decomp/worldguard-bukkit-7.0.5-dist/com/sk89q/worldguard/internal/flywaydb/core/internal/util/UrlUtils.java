// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URL;

public class UrlUtils
{
    private UrlUtils() {
    }
    
    public static String toFilePath(final URL url) {
        String filePath;
        try {
            filePath = URLDecoder.decode(url.getPath(), "UTF-8");
        }
        catch (final UnsupportedEncodingException e) {
            throw new IllegalStateException("Can never happen", e);
        }
        if (filePath.endsWith("/")) {
            filePath = filePath.substring(0, filePath.length() - 1);
        }
        return filePath;
    }
}
