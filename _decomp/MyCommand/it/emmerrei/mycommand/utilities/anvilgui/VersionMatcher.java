// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities.anvilgui;

import org.bukkit.Bukkit;

public class VersionMatcher
{
    public VersionWrapper match() {
        final String serverVersion = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3].substring(1);
        try {
            return (VersionWrapper)Class.forName(String.valueOf(this.getClass().getPackage().getName()) + ".versions.Wrapper" + serverVersion).newInstance();
        }
        catch (final IllegalAccessException | InstantiationException exception) {
            throw new IllegalStateException("Failed to instantiate version wrapper for version " + serverVersion, exception);
        }
        catch (final ClassNotFoundException exception2) {
            throw new IllegalStateException("AnvilGUI does not support server version \"" + serverVersion + "\"", exception2);
        }
    }
}
