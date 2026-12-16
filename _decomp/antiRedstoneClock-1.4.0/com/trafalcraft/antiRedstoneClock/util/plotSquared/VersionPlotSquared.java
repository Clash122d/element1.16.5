// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.plotSquared;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import com.trafalcraft.antiRedstoneClock.Main;

public class VersionPlotSquared
{
    private static VersionPlotSquared instance;
    private IPlotSquared plotSquared;
    
    private VersionPlotSquared() {
    }
    
    public static synchronized VersionPlotSquared getInstance() {
        if (VersionPlotSquared.instance == null) {
            (VersionPlotSquared.instance = new VersionPlotSquared()).init();
        }
        return VersionPlotSquared.instance;
    }
    
    private void init() {
        if (Main.getInstance().getConfig().getBoolean("plotSquaredSupport")) {
            final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("PlotSquared");
            if (plugin == null) {
                Main.getInstance().getLogger().warning("PlotSquared hasn't been found!");
                return;
            }
            final String plotSquaredVersion = plugin.getDescription().getVersion().split("\\.")[0];
            try {
                final ClassLoader classLoader = Main.class.getClassLoader();
                classLoader.loadClass("com.trafalcraft.antiRedstoneClock.util.plotSquared.PlotSquared_" + plotSquaredVersion);
                final Class<?> aClass = Class.forName("com.trafalcraft.antiRedstoneClock.util.plotSquared.PlotSquared_" + plotSquaredVersion);
                this.plotSquared = (IPlotSquared)aClass.getDeclaredConstructors()[0].newInstance(new Object[0]);
            }
            catch (final Exception e) {
                Main.getInstance().getLogger().warning("PlotSquared " + plotSquaredVersion + " is not supported");
            }
        }
    }
    
    public IPlotSquared getPlotSquared() {
        return this.plotSquared;
    }
    
    static {
        VersionPlotSquared.instance = null;
    }
}
