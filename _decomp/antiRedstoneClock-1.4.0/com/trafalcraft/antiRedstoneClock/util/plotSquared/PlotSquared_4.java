// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.plotSquared;

import org.bukkit.plugin.Plugin;
import com.trafalcraft.antiRedstoneClock.Main;
import com.github.intellectualsites.plotsquared.plot.flag.Flags;
import com.github.intellectualsites.plotsquared.plot.object.Plot;
import org.bukkit.Location;
import com.github.intellectualsites.plotsquared.plot.flag.BooleanFlag;
import com.github.intellectualsites.plotsquared.plot.flag.Flag;
import com.github.intellectualsites.plotsquared.api.PlotAPI;

class PlotSquared_4 implements IPlotSquared
{
    private static final PlotAPI plotAPI;
    
    @Override
    public void init() {
        final BooleanFlag antiRedstoneClock = new AntiRedstoneClockFlag("anti-redstone-clock");
        PlotSquared_4.plotAPI.addFlag((Flag)antiRedstoneClock);
    }
    
    @Override
    public boolean isAllowedPlot(final Location loc) {
        final com.github.intellectualsites.plotsquared.plot.object.Location location = new com.github.intellectualsites.plotsquared.plot.object.Location(loc.getWorld().getName(), (int)loc.getX(), (int)loc.getY(), (int)loc.getZ());
        final Plot plot = Plot.getPlot(location);
        if (plot != null) {
            final Flag<?> redstoneClock = (Flag<?>)Flags.getFlag("anti-redstone-clock");
            final BooleanFlag booleanFlag = (BooleanFlag)redstoneClock;
            return booleanFlag.isFalse(plot);
        }
        return false;
    }
    
    @Override
    public String getVersion() {
        final Plugin plotSquaredPlugin = Main.getInstance().getServer().getPluginManager().getPlugin("PlotSquared");
        return plotSquaredPlugin.getDescription().getVersion();
    }
    
    static {
        plotAPI = new PlotAPI();
    }
    
    public static class AntiRedstoneClockFlag extends BooleanFlag
    {
        public AntiRedstoneClockFlag(final String name) {
            super(name);
        }
    }
}
