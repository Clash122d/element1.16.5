// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;

public abstract class VersionUtils
{
    private VersionUtils() {
    }
    
    public static int getMCVersion() {
        final String version = Bukkit.getVersion();
        final Matcher matcher = Pattern.compile("MC: \\d\\.(\\d+)").matcher(version);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        throw new IllegalArgumentException("Failed to parse server version from: " + version);
    }
}
