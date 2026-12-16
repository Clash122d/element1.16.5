// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.tags;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import com.sk89q.jchronic.Options;
import com.sk89q.jchronic.utils.Token;
import java.util.List;
import java.util.regex.Pattern;

public class TimeZone extends Tag<Object>
{
    private static final Pattern TIMEZONE_PATTERN;
    public static final Object TZ;
    
    static {
        TIMEZONE_PATTERN = Pattern.compile("[pmce][ds]t");
        TZ = new Object();
    }
    
    public TimeZone() {
        super(null);
    }
    
    public static List<Token> scan(final List<Token> tokens, final Options options) {
        for (final Token token : tokens) {
            final TimeZone t = scanForAll(token, options);
            if (t != null) {
                token.tag(t);
            }
        }
        return tokens;
    }
    
    public static TimeZone scanForAll(final Token token, final Options options) {
        final Map<Pattern, Object> scanner = new HashMap<Pattern, Object>();
        scanner.put(TimeZone.TIMEZONE_PATTERN, null);
        for (final Pattern scannerItem : scanner.keySet()) {
            if (scannerItem.matcher(token.getWord()).matches()) {
                return new TimeZone();
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return "timezone";
    }
}
