// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.worldGuard;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.trafalcraft.antiRedstoneClock.Main;

public class VersionWG
{
    private static VersionWG instance;
    private IWorldGuard worldGuard;
    
    private VersionWG() {
    }
    
    public static synchronized VersionWG getInstance() {
        if (VersionWG.instance == null) {
            (VersionWG.instance = new VersionWG()).init();
        }
        return VersionWG.instance;
    }
    
    private void init() {
        if (Main.getInstance().getConfig().getBoolean("worldGuardSupport")) {
            final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("WorldGuard");
            if (plugin == null) {
                Bukkit.getLogger().warning("WorldGuard hasn't been found!");
                return;
            }
            final String wgVersion = plugin.getDescription().getVersion().split("\\.")[0];
            try {
                final ClassLoader classLoader = Main.class.getClassLoader();
                classLoader.loadClass("com.trafalcraft.antiRedstoneClock.util.worldGuard.WorldGuard_" + wgVersion);
                final Class<?> aClass = Class.forName("com.trafalcraft.antiRedstoneClock.util.worldGuard.WorldGuard_" + wgVersion);
                this.worldGuard = (IWorldGuard)aClass.getDeclaredConstructors()[0].newInstance(new Object[0]);
            }
            catch (final Exception e) {
                Main.getInstance().getLogger().warning("WorldGuard " + wgVersion + " is not supported");
            }
        }
    }
    
    public IWorldGuard getWG() {
        return this.worldGuard;
    }
    
    static {
        VersionWG.instance = null;
    }
}
