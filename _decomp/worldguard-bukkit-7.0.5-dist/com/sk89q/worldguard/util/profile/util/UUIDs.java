// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profile.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class UUIDs
{
    private static final Pattern DASHLESS_PATTERN;
    
    private UUIDs() {
    }
    
    public static String addDashes(String uuid) {
        uuid = uuid.replace("-", "");
        final Matcher matcher = UUIDs.DASHLESS_PATTERN.matcher(uuid);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid UUID format");
        }
        return matcher.replaceAll("$1-$2-$3-$4-$5");
    }
    
    static {
        DASHLESS_PATTERN = Pattern.compile("^([A-Fa-f0-9]{8})([A-Fa-f0-9]{4})([A-Fa-f0-9]{4})([A-Fa-f0-9]{4})([A-Fa-f0-9]{12})$");
    }
}
