// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import java.lang.reflect.Method;
import org.bukkit.Bukkit;

public class Environment
{
    private static final boolean paper;
    private static final int majorMinecraftVersion;
    
    public static boolean classExists(final String fullyQualifiedName) {
        try {
            Class.forName(fullyQualifiedName);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    public static boolean paper() {
        return Environment.paper;
    }
    
    public static int majorMinecraftVersion() {
        return Environment.majorMinecraftVersion;
    }
    
    static {
        paper = (classExists("com.destroystokyo.paper.PaperConfig") || classExists("io.papermc.paper.configuration.Configuration"));
        final String serverPackageName = Bukkit.getServer().getClass().getPackage().getName();
        final String serverApiVersion = serverPackageName.substring(serverPackageName.lastIndexOf(46) + 1);
        int majorVer = -1;
        try {
            majorVer = Integer.parseInt(serverApiVersion.split("_")[1]);
        }
        catch (final NumberFormatException | ArrayIndexOutOfBoundsException e) {
            try {
                final Class<?> sharedConstants = Class.forName("net.minecraft.SharedConstants");
                final Method getCurrentVersion = sharedConstants.getDeclaredMethod("getCurrentVersion", (Class<?>[])new Class[0]);
                final Object currentVersion = getCurrentVersion.invoke(null, new Object[0]);
                final Method getName = currentVersion.getClass().getDeclaredMethod("getName", (Class<?>[])new Class[0]);
                final String versionName = (String)getName.invoke(currentVersion, new Object[0]);
                majorVer = Integer.parseInt(versionName.split("\\.")[1]);
            }
            catch (final ReflectiveOperationException ex) {
                throw new RuntimeException(ex);
            }
        }
        majorMinecraftVersion = majorVer;
    }
}
