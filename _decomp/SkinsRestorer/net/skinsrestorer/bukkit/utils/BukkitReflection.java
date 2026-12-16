// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.utils;

import org.bukkit.Bukkit;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.api.semver.SemanticVersion;

public class BukkitReflection
{
    public static final String CRAFTBUKKIT_PACKAGE;
    public static final SemanticVersion SERVER_VERSION;
    
    public static Class<?> getBukkitClass(final String clazz) throws ClassNotFoundException {
        return Class.forName((Object)BukkitReflection.CRAFTBUKKIT_PACKAGE + "." + (Object)clazz);
    }
    
    public static Class<?> getNMSClass(final String clazz, final String fullClassName) throws ClassNotFoundException {
        if (fullClassName != null) {
            try {
                return Class.forName(fullClassName);
            }
            catch (final ClassNotFoundException ex) {}
        }
        return Class.forName("net.minecraft.server." + (Object)getLegacyVersionString() + "." + (Object)clazz);
    }
    
    private static String getCraftBukkitString() {
        if (SRPlugin.isUnitTest()) {
            return "org.bukkit.craftbukkit";
        }
        return Bukkit.getServer().getClass().getPackage().getName();
    }
    
    private static SemanticVersion getServerVersion() {
        final String fullVersion = Bukkit.getServer().getBukkitVersion();
        final String versionString = fullVersion.substring(0, fullVersion.indexOf(45));
        return SemanticVersion.fromString(versionString);
    }
    
    private static String getLegacyVersionString() {
        return BukkitReflection.CRAFTBUKKIT_PACKAGE.substring(BukkitReflection.CRAFTBUKKIT_PACKAGE.lastIndexOf(46) + 1);
    }
    
    static {
        CRAFTBUKKIT_PACKAGE = getCraftBukkitString();
        SERVER_VERSION = getServerVersion();
    }
}
